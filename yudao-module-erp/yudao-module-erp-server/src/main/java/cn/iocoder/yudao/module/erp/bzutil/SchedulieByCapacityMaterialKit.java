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
 * 生产排产算法（基于齐套时间和产能，顺排从齐套第二天开始）
 * 排产数量 = kittedQty
 * 上线时间从齐套第二天开始，连续排产
 * 不考虑交期
 */
public class SchedulieByCapacityMaterialKit extends ScheduleBase {

    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE;
    private static final int MAX_DAYS = 365;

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

        /* 1. 构建产能映射 lineId - date - capacity */
        Map<Long, Map<String, BigDecimal>> lineToDateCapacity = new HashMap<>();
        for (ProduceCapacityDetailDO detail : produceCapacityDetailDOList) {
            if (detail.getStatus() == 0) {
                lineToDateCapacity
                        .computeIfAbsent(detail.getProduceLineId(), k -> new HashMap<>())
                        .put(detail.getFullDate(), detail.getProduceCapacity());
            }
        }

        /* 2. 构建已用产能映射 lineId - date - used */
        Map<Long, Map<String, BigDecimal>> lineToDateUsed = new HashMap<>();

        /* 3. 生产线缓存（启用状态） */
        Map<Long, ProduceLineDO> lineMap = produceLines.stream()
                .filter(l -> l.getStatus() == 0)
                .collect(Collectors.toMap(ProduceLineDO::getId, l -> l));

        if (lineMap.isEmpty()) {
            return new ScheduleResult(newScheduleOrders, new ArrayList<>(), new ArrayList<>(saleOrderMaterialVOs));
        }

        /* 4. 构建 code - id 映射 */
        Map<String, Long> lineCodeToId = produceLines.stream()
                .collect(Collectors.toMap(ProduceLineDO::getCode, ProduceLineDO::getId, (oldValue, newValue) -> oldValue));

        /* 5. 构建 kit map: planOrderId -> kitDO (if multiple, sum qty, min time) */
        Map<Long, ProductionPlanOrderKitDO> kitMap = new HashMap<>();
        for (ProductionPlanOrderKitDO kit : productionPlanOrderKitDOList) {
            if (kit.getKittedQty() != null && kit.getKittedQty().compareTo(BigDecimal.ZERO) > 0 && kit.getKittedTime() != null && kit.getStatus() == 0) {
                kitMap.compute(kit.getPlanOrderId(), (id, existing) -> {
                    if (existing == null) {
                        return kit;
                    } else {
                        existing.setKittedQty(existing.getKittedQty().add(kit.getKittedQty()));
                        if (kit.getKittedTime().compareTo(existing.getKittedTime()) < 0) {
                            existing.setKittedTime(kit.getKittedTime());
                        }
                        return existing;
                    }
                });
            }
        }

        /* 6. 按 materialCode 分组 */
        Map<String, List<ProductionPlanOrderPruductVO>> materialGroups = saleOrderMaterialVOs.stream()
                .collect(Collectors.groupingBy(ProductionPlanOrderPruductVO::getMaterialCode));

        LocalDate tomorrow = LocalDate.now().plusDays(1);

        for (Map.Entry<String, List<ProductionPlanOrderPruductVO>> entry : materialGroups.entrySet()) {
            List<ProductionPlanOrderPruductVO> group = entry.getValue();

            // 过滤有有效 kit 的订单
            List<ProductionPlanOrderPruductVO> validGroup = group.stream()
                    .filter(vo -> kitMap.containsKey(vo.getId()))
                    .collect(Collectors.toList());

            if (validGroup.isEmpty()) continue;

            // 排序组内订单，按 kitTime 升序
            validGroup.sort(Comparator.comparing(vo -> kitMap.get(vo.getId()).getKittedTime()));

            // 假设组内所有 chipChannels, produceLineId 相同，取第一个
            ProductionPlanOrderPruductVO firstVO = validGroup.get(0);
            Integer chipChannels = Optional.ofNullable(firstVO.getChipChannels()).orElse(0);
            Long specifiedLineId = firstVO.getProduceLineId();
            if (specifiedLineId == null || !lineMap.containsKey(specifiedLineId) || chipChannels <= 0) {
                continue;
            }

            ProduceLineDO firstLine = lineMap.get(specifiedLineId);
            String specifiedCode = firstLine.getCode();

            // 确定产线顺序
            List<Long> lineSequence = new ArrayList<>();
            if ("B4-4F1#".equals(specifiedCode)) {
                if (lineCodeToId.containsKey("B4-4F1#")) lineSequence.add(lineCodeToId.get("B4-4F1#"));
                if (lineCodeToId.containsKey("B4-4F2#")) lineSequence.add(lineCodeToId.get("B4-4F2#"));
                // 可以添加更多
            } else {
                lineSequence.add(specifiedLineId);
            }

            if (lineSequence.isEmpty()) continue;

            BigDecimal cycle = firstLine.getProductionCycle();
            long cycleDays = (cycle != null && cycle.compareTo(BigDecimal.ZERO) > 0) ? cycle.longValue() : 5L;

            // 取组内最早 kittedTime
            Optional<String> minKittedStrOpt = validGroup.stream()
                    .map(vo -> kitMap.get(vo.getId()).getKittedTime())
                    .filter(Objects::nonNull)
                    .min(String::compareTo);
            if (minKittedStrOpt.isEmpty()) continue;
            String minKittedStr = minKittedStrOpt.get();

            LocalDate kittedDate;
            try {
                kittedDate = LocalDate.parse(minKittedStr, DATE_FORMATTER);
            } catch (Exception e) {
                continue;
            }

            LocalDate startDate = kittedDate.plusDays(1);
            if (startDate.isBefore(tomorrow)) {
                startDate = tomorrow;
            }

            // 计算总 kittedQty (as int for simplicity, assume no fraction)
            BigDecimal totalKittedBD = validGroup.stream()
                    .map(vo -> kitMap.get(vo.getId()).getKittedQty())
                    .reduce(BigDecimal.ZERO, BigDecimal::add);
            int totalQty = totalKittedBD.intValueExact(); // throw if fraction

            if (totalQty <= 0) continue;

            int totalChips = totalQty * chipChannels;

            // per order kitted list (BigDecimal, but use int for qty)
            List<Integer> orderKitted = validGroup.stream()
                    .map(vo -> kitMap.get(vo.getId()).getKittedQty().intValueExact())
                    .collect(Collectors.toList());

            boolean isSmall = totalQty < 200;

            boolean allocated = false;

            if (isSmall) {
                // 小订单，找单一日期排完，从 startDate 开始
                LocalDate currentDate = startDate;
                int dayCount = 0;
                while (dayCount < MAX_DAYS) {
                    String fullDate = currentDate.format(DATE_FORMATTER);

                    BigDecimal dayCapacity = BigDecimal.ZERO;
                    for (Long lineId : lineSequence) {
                        dayCapacity = dayCapacity.add(getRemainingCapacity(lineId, fullDate, lineToDateCapacity, lineToDateUsed, lineMap));
                    }

                    if (dayCapacity.compareTo(BigDecimal.valueOf(totalChips)) >= 0) {
                        // 分配
                        int remChipsDay = totalChips;
                        for (Long lineId : lineSequence) {
                            BigDecimal remCap = getRemainingCapacity(lineId, fullDate, lineToDateCapacity, lineToDateUsed, lineMap);
                            int allocChips = Math.min(remChipsDay, remCap.intValue());
                            if (allocChips > 0) {
                                int allocQty = allocChips / chipChannels;
                                distributeAndAddSchedules(newScheduleOrders, validGroup, orderKitted, currentDate, allocQty, lineMap.get(lineId).getShopFloorId(), lineId, cycle);
                                lineToDateUsed.computeIfAbsent(lineId, k -> new HashMap<>()).merge(fullDate, BigDecimal.valueOf(allocChips), BigDecimal::add);
                                remChipsDay -= allocChips;
                                if (remChipsDay <= 0) break;
                            }
                        }
                        allocated = true;
                        break;
                    }
                    currentDate = currentDate.plusDays(1);
                    dayCount++;
                }
            } else {
                // 大订单，连续排产从 startDate 开始
                int remainingChips = totalChips;
                LocalDate currentDate = startDate;
                boolean hasCapacity = true;
                int dayCount = 0;
                while (remainingChips > 0 && hasCapacity && dayCount < MAX_DAYS) {
                    String fullDate = currentDate.format(DATE_FORMATTER);

                    int dayAllocChips = 0;
                    for (Long lineId : lineSequence) {
                        BigDecimal remCap = getRemainingCapacity(lineId, fullDate, lineToDateCapacity, lineToDateUsed, lineMap);
                        int allocChips = Math.min(remainingChips, remCap.intValue());
                        if (allocChips > 0) {
                            int allocQty = allocChips / chipChannels;
                            distributeAndAddSchedules(newScheduleOrders, validGroup, orderKitted, currentDate, allocQty, lineMap.get(lineId).getShopFloorId(), lineId, cycle);
                            lineToDateUsed.computeIfAbsent(lineId, k -> new HashMap<>()).merge(fullDate, BigDecimal.valueOf(allocChips), BigDecimal::add);
                            remainingChips -= allocChips;
                            dayAllocChips += allocChips;
                            if (remainingChips <= 0) break;
                        }
                    }
                    if (dayAllocChips == 0) {
                        hasCapacity = false; // 无产能，停止
                    }
                    currentDate = currentDate.plusDays(1);
                    dayCount++;
                }
                if (totalChips - remainingChips > 0) {
                    allocated = true;
                }
            }

            if (allocated) {
                for (ProductionPlanOrderPruductVO vo : validGroup) {
                    scheduledPlanOrderIds.add(vo.getId());
                }
            }
        }

        /* 7. 标记已排产订单 orderStatus = 1 */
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
     * 分配数量到订单并添加排产记录 (use int for simplicity)
     */
    private static void distributeAndAddSchedules(
            List<ProductionPlanOrderScheduleDO> scheduleList,
            List<ProductionPlanOrderPruductVO> group,
            List<Integer> orderKitted,
            LocalDate scheduleDate,
            int allocQty,
            Long workshopId,
            Long produceLineId,
            BigDecimal productionCycle) {

        int groupIndex = 0;
        while (allocQty > 0 && groupIndex < group.size()) {
            int orderRem = orderKitted.get(groupIndex);
            if (orderRem <= 0) {
                groupIndex++;
                continue;
            }
            int assignQty = Math.min(allocQty, orderRem);
            ProductionPlanOrderPruductVO orderVO = group.get(groupIndex);
            addScheduleDO(scheduleList, orderVO, scheduleDate, assignQty, BigDecimal.valueOf(assignQty), workshopId, produceLineId, productionCycle);
            orderKitted.set(groupIndex, orderRem - assignQty);
            allocQty -= assignQty;
        }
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
     * 生成排产记录
     */
    private static void addScheduleDO(
            List<ProductionPlanOrderScheduleDO> scheduleList,
            ProductionPlanOrderPruductVO orderVO,
            LocalDate scheduleDate,
            int scheduledQty,
            BigDecimal kittedQty,
            Long workshopId,
            Long produceLineId,
            BigDecimal productionCycle) {

        long cycleDays = productionCycle != null ? productionCycle.longValue() : 5L;

        ProductionPlanOrderScheduleDO scheduleDO = ProductionPlanOrderScheduleDO.builder()
                .planOrderId(orderVO.getId())
                .productionPlanNo(orderVO.getProductionPlanNo())
                .orderNo(orderVO.getOrderNo())
                .materialCode(orderVO.getMaterialCode())
                .materialName(orderVO.getMaterialName())
                .specModel(orderVO.getSpecModel())
                .scheduledQty(BigDecimal.valueOf(scheduledQty))
                .kittedQty(kittedQty)
                .onlineTime(scheduleDate.format(DATE_FORMATTER))
                .outputTime(scheduleDate.plusDays(cycleDays).format(DATE_FORMATTER))
                .workshopId(workshopId)
                .produceLineId(produceLineId)
                .status(0)
                .build();
        scheduleList.add(scheduleDO);
    }
}