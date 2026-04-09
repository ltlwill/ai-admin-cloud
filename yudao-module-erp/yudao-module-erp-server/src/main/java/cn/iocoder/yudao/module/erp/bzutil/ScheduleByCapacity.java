package cn.iocoder.yudao.module.erp.bzutil;

import cn.iocoder.yudao.module.erp.controller.admin.productionplanorder.vo.ProductionPlanOrderPruductVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.producecapacitydetail.ProduceCapacityDetailDO;
import cn.iocoder.yudao.module.erp.dal.dataobject.produceline.ProduceLineDO;
import cn.iocoder.yudao.module.erp.dal.dataobject.productionplanorderschedule.ProductionPlanOrderScheduleDO;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * 生产排产算法（基于产能顺排）
 * 从当前日期明天开始，按剩余待交付数量排产，只考虑产线产能，不考虑齐套和交期。
 * 每条生产线均可生产任意产品，但必须指定产线。
 */
public class ScheduleByCapacity extends ScheduleBase {

    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE;
    private static final int MAX_DAYS = 365;

    /**
     * 主入口
     */
    public static ScheduleResult scheduleProductionWithStats(
            List<ProductionPlanOrderPruductVO> saleOrderMaterialVOs,
            List<ProduceCapacityDetailDO> produceCapacityDetailDOList,
            List<ProduceLineDO> produceLines) {

        List<ProductionPlanOrderScheduleDO> newScheduleOrders = new ArrayList<>();
        Set<Long> scheduledPlanOrderIds = new HashSet<>();

        if (saleOrderMaterialVOs == null || saleOrderMaterialVOs.isEmpty()) {
            return new ScheduleResult(newScheduleOrders, new ArrayList<>(), new ArrayList<>());
        }

        /* ---------- 1. 构建产能映射 lineId → date → capacity ---------- */
        Map<Long, Map<String, BigDecimal>> lineToDateCapacity = new HashMap<>();
        for (ProduceCapacityDetailDO detail : produceCapacityDetailDOList) {
            if (detail.getStatus() == 0) {
                lineToDateCapacity
                        .computeIfAbsent(detail.getProduceLineId(), k -> new HashMap<>())
                        .put(detail.getFullDate(), detail.getProduceCapacity());
            }
        }

        /* ---------- 2. 构建已用产能映射 lineId → date → used ---------- */
        Map<Long, Map<String, BigDecimal>> lineToDateUsed = new HashMap<>();

        /* ---------- 3. 生产线缓存（启用状态） ---------- */
        Map<Long, ProduceLineDO> lineMap = produceLines.stream()
                .filter(l -> l.getStatus() == 0)
                .collect(Collectors.toMap(ProduceLineDO::getId, l -> l));

        if (lineMap.isEmpty()) {
            return new ScheduleResult(newScheduleOrders, new ArrayList<>(), new ArrayList<>(saleOrderMaterialVOs));
        }

        /* ---------- 4. 逐订单排产（从明天开始，顺排基于产能） ---------- */
        LocalDate startDate = LocalDate.now().plusDays(1); // 从明天开始
        for (ProductionPlanOrderPruductVO orderVO : saleOrderMaterialVOs) {
            Long planOrderId = orderVO.getId();
            if (planOrderId == null) continue;

            // 必须指定产线 ID 且该产线存在于可用产线中
            Long specifiedLineId = orderVO.getProduceLineId();
            if (specifiedLineId == null || !lineMap.containsKey(specifiedLineId)) {
                continue; // 无指定产线或产线不可用，不排产
            }

            ProduceLineDO line = lineMap.get(specifiedLineId);

            Integer chipChannels = Optional.ofNullable(orderVO.getChipChannels()).orElse(0);
            Integer remainingQtyInt = orderVO.getRequestedDeliveryQty();
            if (remainingQtyInt == null || remainingQtyInt <= 0 || chipChannels <= 0) {
                continue; // 无剩余数量或无效芯片路数，不排产
            }

            int remainingChips = remainingQtyInt * chipChannels;
            int dayOffset = 0;
            boolean hasScheduled = false;

            while (remainingChips > 0 && dayOffset < MAX_DAYS) {
                LocalDate scheduleDate = startDate.plusDays(dayOffset);
                String fullDate = scheduleDate.format(DATE_FORMATTER);

                BigDecimal remainingCapacity = getRemainingCapacity(
                        specifiedLineId, fullDate, lineToDateCapacity, lineToDateUsed, lineMap);

                if (remainingCapacity.compareTo(BigDecimal.ZERO) <= 0) {
                    dayOffset++;
                    continue;
                }

                int scheduleChips = Math.min(remainingChips, remainingCapacity.intValue());
                int scheduleQty = scheduleChips / chipChannels; // 整数除法，确保完整产品

                if (scheduleQty > 0) {
                    addScheduleDO(newScheduleOrders, orderVO, scheduleDate, scheduleQty, BigDecimal.ZERO,
                            line.getShopFloorId(), specifiedLineId, line.getProductionCycle());

                    Map<String, BigDecimal> dateUsedMap = lineToDateUsed.computeIfAbsent(specifiedLineId, k -> new HashMap<>());
                    dateUsedMap.merge(fullDate, BigDecimal.valueOf(scheduleChips), BigDecimal::add);

                    remainingChips -= scheduleChips;
                    hasScheduled = true;
                }

                dayOffset++; // 无论是否分配完整，都移到下一天（避免小碎片卡住）
            }

            if (hasScheduled) {
                scheduledPlanOrderIds.add(planOrderId);
            }
        }

        /* ---------- 5. 标记已排产订单 orderStatus = 1 ---------- */
        List<ProductionPlanOrderPruductVO> scheduledOrders = new ArrayList<>();
        List<ProductionPlanOrderPruductVO> unscheduledOrders = new ArrayList<>();

        for (ProductionPlanOrderPruductVO orderVO : saleOrderMaterialVOs) {
            if (scheduledPlanOrderIds.contains(orderVO.getId())) {
                orderVO.setOrderStatus(1);
                scheduledOrders.add(orderVO);
            } else {
                unscheduledOrders.add(orderVO);
            }
        }

        return new ScheduleResult(newScheduleOrders, scheduledOrders, unscheduledOrders);
    }

    /**
     * 计算剩余产能（含默认产能逻辑）
     */
    private static BigDecimal getRemainingCapacity(
            Long produceLineId, String fullDate,
            Map<Long, Map<String, BigDecimal>> lineToDateCapacity,
            Map<Long, Map<String, BigDecimal>> lineToDateUsed,
            Map<Long, ProduceLineDO> lineMap) {

        BigDecimal total = lineToDateCapacity.getOrDefault(produceLineId, Collections.emptyMap())
                .getOrDefault(fullDate, BigDecimal.ZERO);

        if (total.compareTo(BigDecimal.ZERO) <= 0) {
            ProduceLineDO line = lineMap.get(produceLineId);
            if (line != null && line.getMaxCapacityQty() != null && line.getMaxCapacityQty().compareTo(BigDecimal.ZERO) > 0) {
                total = line.getMaxCapacityQty();
            } else {
                total = BigDecimal.ZERO;
            }
        }

        BigDecimal used = lineToDateUsed.computeIfAbsent(produceLineId, k -> new HashMap<>())
                .getOrDefault(fullDate, BigDecimal.ZERO);

        return total.subtract(used);
    }

    /**
     * 生成排产记录（kittedQty=0）
     */
    private static void addScheduleDO(
            List<ProductionPlanOrderScheduleDO> scheduleList,
            ProductionPlanOrderPruductVO orderVO,
            LocalDate scheduleDate,
            int scheduledQty,
            BigDecimal kittedQty,  // 统一为0
            Long workshopId,
            Long produceLineId,
            BigDecimal productionCycle) {  // 生产周期

        long cycleDays = productionCycle != null ? productionCycle.longValue() : 5L;  // 如果 null，使用默认 5 天

        ProductionPlanOrderScheduleDO scheduleDO = ProductionPlanOrderScheduleDO.builder()
                .planOrderId(orderVO.getId())
                .productionPlanNo(orderVO.getProductionPlanNo())
                .orderNo(orderVO.getOrderNo())
                .materialCode(orderVO.getMaterialCode())
                .materialName(orderVO.getMaterialName())
                .specModel(orderVO.getSpecModel())
                .scheduledQty(BigDecimal.valueOf(scheduledQty))
                .kittedQty(kittedQty)  // 0
                .onlineTime(scheduleDate.format(DATE_FORMATTER))
                .outputTime(scheduleDate.plusDays(cycleDays).format(DATE_FORMATTER))  // 使用 productionCycle
                .workshopId(workshopId)
                .produceLineId(produceLineId)
                .status(0)
                .build();
        scheduleList.add(scheduleDO);
    }
}