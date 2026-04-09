package cn.iocoder.yudao.module.erp.bzutil;

import cn.iocoder.yudao.module.erp.controller.admin.productionplanorder.vo.ProductionPlanOrderPruductVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.producecapacitydetail.ProduceCapacityDetailDO;
import cn.iocoder.yudao.module.erp.dal.dataobject.produceline.ProduceLineDO;
import cn.iocoder.yudao.module.erp.dal.dataobject.productionplanorderkit.ProductionPlanOrderKitDO;
import cn.iocoder.yudao.module.erp.dal.dataobject.productionplanorderschedule.ProductionPlanOrderScheduleDO;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 生产排产算法（基于齐套时间和齐套数量排产）
 * 每条生产线均可生产任意产品
 * 新增：返回未排产订单列表，已排产订单 orderStatus = 1
 * 新增：若指定日期产能为空或为0，则使用产线默认 maxCapacityQty
 * 新增：返回全部排产记录，包括齐套排产和预判排产（顺延第二天）
 */
public class ProductionSchedulingAlgorithm2 {

    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE;
    private static final int MAX_DAYS = 365;

    public static class ScheduleResult {
        private final List<ProductionPlanOrderScheduleDO> scheduleOrders;  // 全部排产记录（齐套 + 预判）
        private final List<ProductionPlanOrderPruductVO> scheduledOrders;
        private final List<ProductionPlanOrderPruductVO> unscheduledOrders;

        public ScheduleResult(
                List<ProductionPlanOrderScheduleDO> scheduleOrders,
                List<ProductionPlanOrderPruductVO> scheduledOrders,
                List<ProductionPlanOrderPruductVO> unscheduledOrders) {
            this.scheduleOrders = scheduleOrders;
            this.scheduledOrders = scheduledOrders;
            this.unscheduledOrders = unscheduledOrders;
        }

        public List<ProductionPlanOrderScheduleDO> getScheduleOrders() { return scheduleOrders; }
        public List<ProductionPlanOrderPruductVO> getScheduledOrders() { return scheduledOrders; }
        public List<ProductionPlanOrderPruductVO> getUnscheduledOrders() { return unscheduledOrders; }
    }

    /**
     * 主入口
     */
    public static ScheduleResult scheduleProductionWithStats(
            List<ProductionPlanOrderPruductVO> saleOrderMaterialVOs,
            List<ProduceCapacityDetailDO> produceCapacityDetailDOList,
            List<ProductionPlanOrderKitDO> productionPlanOrderKitDOList,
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

        /* ---------- 4. 构建 planOrderId → List<Kit> 映射 ---------- */
        Map<Long, List<ProductionPlanOrderKitDO>> planOrderToKits = productionPlanOrderKitDOList.stream()
                .filter(kit -> kit.getStatus() == 0 && kit.getKittedQty() != null && kit.getKittedQty().compareTo(BigDecimal.ZERO) > 0)
                .collect(Collectors.groupingBy(ProductionPlanOrderKitDO::getPlanOrderId));

        /* ---------- 5. 逐订单排产（按齐套时间） ---------- */
        for (ProductionPlanOrderPruductVO orderVO : saleOrderMaterialVOs) {
            Long planOrderId = orderVO.getId();
            if (planOrderId == null) continue;

            Integer chipChannels = Optional.ofNullable(orderVO.getChipChannels()).orElse(0);
            if (chipChannels <= 0) continue;

            List<ProductionPlanOrderKitDO> kits = planOrderToKits.getOrDefault(planOrderId, Collections.emptyList());
            if (kits.isEmpty()) continue;

            kits.sort(Comparator.comparing(ProductionPlanOrderKitDO::getKittedTime));

            boolean hasScheduled = false;

            for (ProductionPlanOrderKitDO kit : kits) {
                String kittedDateStr = kit.getKittedTime();
                if (kittedDateStr == null || kittedDateStr.isBlank()) continue;

                LocalDate kittedDate;
                try {
                    kittedDate = LocalDate.parse(kittedDateStr, DATE_FORMATTER);
                } catch (Exception e) {
                    continue;
                }

                int requiredChips = kit.getKittedQty().multiply(BigDecimal.valueOf(chipChannels)).intValue();
                if (requiredChips <= 0) continue;

                int remainingChips = requiredChips;
                int dayOffset = 0; // 0: 当天齐套排产, 1: 第二天预判排产

                while (remainingChips > 0 && dayOffset < 2) {
                    LocalDate scheduleDate = kittedDate.plusDays(dayOffset);
                    String fullDate = scheduleDate.format(DATE_FORMATTER);

                    List<ProduceLineDO> usableLines = new ArrayList<>(lineMap.values());
                    usableLines.sort((l1, l2) -> {
                        BigDecimal c1 = getRemainingCapacity(l1.getId(), fullDate, lineToDateCapacity, lineToDateUsed, lineMap);
                        BigDecimal c2 = getRemainingCapacity(l2.getId(), fullDate, lineToDateCapacity, lineToDateUsed, lineMap);
                        return c2.compareTo(c1);
                    });

                    for (ProduceLineDO line : usableLines) {
                        if (remainingChips <= 0) break;

                        BigDecimal remainCap = getRemainingCapacity(line.getId(), fullDate, lineToDateCapacity, lineToDateUsed, lineMap);
                        int remainInt = remainCap.intValue();
                        if (remainInt <= 0) continue;

                        int scheduleChips = Math.min(remainingChips, remainInt);
                        int scheduleQty = scheduleChips / chipChannels;
                        if (scheduleQty <= 0) continue;

                        // 区分齐套排产和预判排产
                        BigDecimal kittedQtyValue = (dayOffset == 0) ? BigDecimal.valueOf(scheduleQty) : BigDecimal.ZERO;

                        addScheduleDO(newScheduleOrders, orderVO, scheduleDate, scheduleQty, kittedQtyValue, line.getShopFloorId(), line.getId());

                        Map<String, BigDecimal> dateUsedMap = lineToDateUsed.computeIfAbsent(line.getId(), k -> new HashMap<>());
                        dateUsedMap.merge(fullDate, BigDecimal.valueOf(scheduleChips), BigDecimal::add);

                        remainingChips -= scheduleChips;
                        hasScheduled = true;
                    }

                    dayOffset++;
                }
            }

            if (hasScheduled) {
                scheduledPlanOrderIds.add(planOrderId);
            }
        }

        /* ---------- 6. 标记已排产订单 orderStatus = 1 ---------- */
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

        if (total == null || total.compareTo(BigDecimal.ZERO) <= 0) {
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
     * 生成排产记录（设置 kittedQty）
     */
    private static void addScheduleDO(
            List<ProductionPlanOrderScheduleDO> scheduleList,
            ProductionPlanOrderPruductVO orderVO,
            LocalDate scheduleDate,
            int scheduledQty,
            BigDecimal kittedQty,  // 齐套数量（预判为0）
            Long workshopId,
            Long produceLineId) {

        ProductionPlanOrderScheduleDO scheduleDO = ProductionPlanOrderScheduleDO.builder()
                .planOrderId(orderVO.getId())
                .productionPlanNo(orderVO.getProductionPlanNo())
                .orderNo(orderVO.getOrderNo())
                .materialCode(orderVO.getMaterialCode())
                .materialName(orderVO.getMaterialName())
                .specModel(orderVO.getSpecModel())
                .scheduledQty(BigDecimal.valueOf(scheduledQty))
                .kittedQty(kittedQty)  // 区分齐套和预判
                .onlineTime(scheduleDate.format(DATE_FORMATTER))
                .outputTime(scheduleDate.plusDays(5).format(DATE_FORMATTER))
                .workshopId(workshopId)
                .produceLineId(produceLineId)
                .status(0)
                .build();
        scheduleList.add(scheduleDO);
    }
}