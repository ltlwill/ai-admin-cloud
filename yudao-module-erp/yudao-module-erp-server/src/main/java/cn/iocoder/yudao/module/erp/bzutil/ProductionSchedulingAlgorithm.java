package cn.iocoder.yudao.module.erp.bzutil;

import cn.iocoder.yudao.module.erp.controller.admin.productionplanorder.vo.MaterialOrderStockVO;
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
 * 修改：排产从齐套日期的第二天开始，如果第二天产能不足，顺延到第三天（预判）
 * 修改：只对有齐套的订单排产，无齐套的不排产
 * 修改：outputTime 基于 ProduceLineDO.productionCycle 计算
 * 修改：齐套排产数量可以超过 remainingQty（不再限制）
 * 修改：只排产 ProductionPlanOrderPruductVO 中 produceLineId 不为空的订单，且必须与可用产线匹配
 * 修改：排产数量为 kittedQty 减去 manualStock (订单级，从最早套件扣减)
 * 修改：排产日期为最早齐套时间的第二天
 */
public class ProductionSchedulingAlgorithm extends ScheduleBase {

    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE;
    private static final int MAX_DAYS = 365;


    /**
     * 主入口
     */
    public static ScheduleResult scheduleProductionWithStats(
            List<ProductionPlanOrderPruductVO> saleOrderMaterialVOs,
            List<ProduceCapacityDetailDO> produceCapacityDetailDOList,
            List<ProductionPlanOrderKitDO> productionPlanOrderKitDOList,
            List<MaterialOrderStockVO> materialOrderStockVOs,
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

            // 必须指定产线 ID 且该产线存在于可用产线中
            Long specifiedLineId = orderVO.getProduceLineId();
            if (specifiedLineId == null || !lineMap.containsKey(specifiedLineId)) {
                continue;  // 无指定产线或产线不可用，不排产
            }

            Integer chipChannels = Optional.ofNullable(orderVO.getChipChannels()).orElse(0);
            if (chipChannels <= 0) continue;

            List<ProductionPlanOrderKitDO> kits = planOrderToKits.getOrDefault(planOrderId, Collections.emptyList());
            if (kits.isEmpty()) continue;  // 无齐套，不排产

            kits.sort(Comparator.comparing(ProductionPlanOrderKitDO::getKittedTime));

            // 找到最早齐套时间
            String earliestKittedTime = kits.get(0).getKittedTime();
            LocalDate earliestKittedDate;
            try {
                earliestKittedDate = LocalDate.parse(earliestKittedTime, DATE_FORMATTER);
            } catch (Exception e) {
                continue;  // 无效日期，跳过订单
            }

            int remainingManualStock = Optional.ofNullable(orderVO.getManualStock()).orElse(BigDecimal.ZERO).intValue();

            boolean hasScheduled = false;

            for (ProductionPlanOrderKitDO kit : kits) {
                int kitQty = kit.getKittedQty().intValue();

                // 减去手工库存（从最早的齐套记录开始扣减）
                if (remainingManualStock > 0) {
                    int deduct = Math.min(kitQty, remainingManualStock);
                    kitQty -= deduct;
                    remainingManualStock -= deduct;
                }

                kitQty = Math.max(0, kitQty);
                if (kitQty <= 0) continue;

                int requiredChips = kitQty * chipChannels;

                int remainingChips = requiredChips;
                int dayOffset = 0; // 0: 第二天 (齐套排产), 1: 第三天 (预判)

                while (remainingChips > 0 && dayOffset < 2) {
                    LocalDate scheduleDate = earliestKittedDate.plusDays(dayOffset + 1);  // 从最早齐套时间的第二天开始
                    String fullDate = scheduleDate.format(DATE_FORMATTER);

                    // 只使用指定的产线
                    ProduceLineDO line = lineMap.get(specifiedLineId);
                    if (line == null) break;

                    BigDecimal remainCap = getRemainingCapacity(line.getId(), fullDate, lineToDateCapacity, lineToDateUsed, lineMap);
                    int remainInt = remainCap.intValue();
                    if (remainInt <= 0) {
                        dayOffset++;
                        continue;
                    }

                    int scheduleChips = Math.min(remainingChips, remainInt);
                    int scheduleQty = scheduleChips / chipChannels;
                    if (scheduleQty <= 0) {
                        dayOffset++;
                        continue;
                    }

                    BigDecimal kittedQtyValue = (dayOffset == 0) ? BigDecimal.valueOf(scheduleQty) : BigDecimal.ZERO;

                    addScheduleDO(newScheduleOrders, orderVO, scheduleDate, scheduleQty, kittedQtyValue, line.getShopFloorId(), line.getId(), line.getProductionCycle());

                    Map<String, BigDecimal> dateUsedMap = lineToDateUsed.computeIfAbsent(line.getId(), k -> new HashMap<>());
                    dateUsedMap.merge(fullDate, BigDecimal.valueOf(scheduleQty * chipChannels), BigDecimal::add);

                    remainingChips -= scheduleQty * chipChannels;
                    hasScheduled = true;

                    // 由于只用一条产线，产能用完后直接跳到下一天
                    if (remainingChips > 0) {
                        dayOffset++;
                    }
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
            Long produceLineId,
            BigDecimal productionCycle) {  // 新增参数：生产周期

        long cycleDays = productionCycle != null ? productionCycle.longValue() : 5L;  // 如果 null，使用默认 5 天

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
                .outputTime(scheduleDate.plusDays(cycleDays).format(DATE_FORMATTER))  // 使用 productionCycle
                .workshopId(workshopId)
                .produceLineId(produceLineId)
                .status(0)
                .build();
        scheduleList.add(scheduleDO);
    }
}