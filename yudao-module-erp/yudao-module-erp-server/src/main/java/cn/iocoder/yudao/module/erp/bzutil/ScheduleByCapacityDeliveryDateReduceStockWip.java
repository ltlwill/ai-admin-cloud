package cn.iocoder.yudao.module.erp.bzutil;

import cn.iocoder.yudao.module.erp.controller.admin.productionplanorder.vo.MaterialOrderStockVO;
import cn.iocoder.yudao.module.erp.controller.admin.productionplanorder.vo.ProductionPlanOrderPruductVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.producecapacitydetail.ProduceCapacityDetailDO;
import cn.iocoder.yudao.module.erp.dal.dataobject.produceline.ProduceLineDO;
import cn.iocoder.yudao.module.erp.dal.dataobject.productionplanorderschedule.ProductionPlanOrderScheduleDO;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 生产排产算法 - 按交期和产能顺排（从明天开始）
 * 核心要求：
 * 1. 所有订单尽量排完（允许超期）
 * 2. 按 requestedGoodDate 月份从小到大排序，同月内按日期排序
 * 3. 单日分配数量 < 200 且总剩余 ≥ 200 时，跳过该日（尽量凑批次 ≥200）
 * 4. 优先遵守 minCapacityQty（产品个数上限），然后再受 maxCapacityQty/日历产能（芯片数）限制
 * 5. 同种物料 materialCode 先扣减 库存 stock + 在制 wipQty，只排净需求
 * 6. 产线当天产能限制规则：
 *    - 若 ProduceCapacityDetailDO 有记录，则严格使用 produceCapacity（≤0 则当天不可排）
 *    - 若无记录，则使用 minCapacityQty（件数）转换芯片数后 与 maxCapacityQty 取较小值
 */
public class ScheduleByCapacityDeliveryDateReduceStockWip extends ScheduleBase {

    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE;
    private static final int MIN_BATCH_QTY = 200;

    public static ScheduleResult scheduleProductionWithStats(
            List<ProductionPlanOrderPruductVO> orders,
            List<ProduceCapacityDetailDO> capacityDetails,
            List<MaterialOrderStockVO> materialOrderStockVOs,
            List<ProduceLineDO> produceLines) {

        List<ProductionPlanOrderScheduleDO> newScheduleOrders = new ArrayList<>();
        Set<Long> scheduledPlanOrderIds = new HashSet<>();

        if (orders == null || orders.isEmpty()) {
            return new ScheduleResult(newScheduleOrders, new ArrayList<>(), new ArrayList<>());
        }

        // 产能日历映射（只包含 status=0 的记录）
        Map<Long, Map<String, BigDecimal>> lineToDateCapacity = new HashMap<>();
        for (ProduceCapacityDetailDO detail : capacityDetails) {
            if (detail.getStatus() == 0) {
                lineToDateCapacity.computeIfAbsent(detail.getProduceLineId(), k -> new HashMap<>())
                        .put(detail.getFullDate(), detail.getProduceCapacity());
            }
        }

        Map<Long, Map<String, BigDecimal>> lineToDateUsedChips = new HashMap<>();
        Map<Long, Map<String, Set<String>>> lineToDateShellTypes = new HashMap<>();

        Map<Long, ProduceLineDO> lineMap = produceLines.stream()
                .filter(l -> l.getStatus() == 0)
                .collect(Collectors.toMap(ProduceLineDO::getId, l -> l));

        Map<Long, List<Long>> floorToLines = new HashMap<>();
        for (ProduceLineDO line : lineMap.values()) {
            Long floorId = line.getShopFloorId();
            if (floorId != null) {
                floorToLines.computeIfAbsent(floorId, k -> new ArrayList<>()).add(line.getId());
            }
        }

        if (lineMap.isEmpty()) {
            return new ScheduleResult(newScheduleOrders, new ArrayList<>(), new ArrayList<>(orders));
        }

        Map<String, MaterialOrderStockVO> stockMap = materialOrderStockVOs.stream()
                .collect(Collectors.toMap(
                        MaterialOrderStockVO::getMaterialCode,
                        vo -> vo,
                        (old, neu) -> old
                ));

        TreeMap<YearMonth, Map<String, List<ProductionPlanOrderPruductVO>>> monthMaterialGroups = new TreeMap<>();
        for (ProductionPlanOrderPruductVO vo : orders) {
            String materialCode = vo.getMaterialCode();
            String deliveryStr = vo.getRequestedGoodDate();

            YearMonth ym = YearMonth.of(9999, 12);
            if (deliveryStr != null && !deliveryStr.trim().isEmpty()) {
                try {
                    LocalDate d = LocalDate.parse(deliveryStr, DATE_FORMATTER);
                    ym = YearMonth.from(d);
                } catch (Exception ignored) {
                }
            }

            monthMaterialGroups.computeIfAbsent(ym, k -> new HashMap<>())
                    .computeIfAbsent(materialCode, k -> new ArrayList<>())
                    .add(vo);
        }

        LocalDate tomorrow = LocalDate.now().plusDays(1);

        for (YearMonth yearMonth : monthMaterialGroups.keySet()) {
            Map<String, List<ProductionPlanOrderPruductVO>> materialGroups = monthMaterialGroups.get(yearMonth);

            for (Map.Entry<String, List<ProductionPlanOrderPruductVO>> entry : materialGroups.entrySet()) {
                String materialCode = entry.getKey();
                List<ProductionPlanOrderPruductVO> group = entry.getValue();

                group.sort(Comparator.comparing(
                        vo -> Optional.ofNullable(vo.getRequestedGoodDate()).orElse("9999-12-31")));

                if (group.isEmpty()) continue;

                ProductionPlanOrderPruductVO firstVO = group.get(0);
                Integer chipChannelsObj = firstVO.getChipChannels();
                int chipChannels = (chipChannelsObj != null && chipChannelsObj > 0) ? chipChannelsObj : 0;
                Long specifiedLineId = firstVO.getProduceLineId();
                String shellTypeUnify = firstVO.getShellTypeUnify();

                if (specifiedLineId == null || !lineMap.containsKey(specifiedLineId) ||
                        chipChannels <= 0 || shellTypeUnify == null) {
                    continue;
                }

                Long floorId = lineMap.get(specifiedLineId).getShopFloorId();
                if (floorId == null) continue;

                List<Long> sameFloorLines = floorToLines.getOrDefault(floorId, Collections.emptyList());
                if (sameFloorLines.isEmpty()) continue;

                BigDecimal cycle = lineMap.get(specifiedLineId).getProductionCycle();
                long cycleDays = (cycle != null && cycle.compareTo(BigDecimal.ZERO) > 0) ? cycle.longValue() : 5L;

                LocalDate maxOnlineDate = tomorrow.plusYears(10);

                long grossTotalQty = group.stream()
                        .mapToLong(vo -> Optional.ofNullable(vo.getRequestedDeliveryQty()).orElse(0))
                        .sum();

                if (grossTotalQty <= 0) continue;

                long availableQty = 0;
                MaterialOrderStockVO stockVO = stockMap.get(materialCode);
                if (stockVO != null) {
                    BigDecimal stock = Optional.ofNullable(stockVO.getStock()).orElse(BigDecimal.ZERO);
                    BigDecimal wip = Optional.ofNullable(stockVO.getWipQty()).orElse(BigDecimal.ZERO);
                    availableQty = stock.add(wip).longValue();
                }

                long netTotalQty = Math.max(0, grossTotalQty - availableQty);
                if (netTotalQty <= 0) continue;

                long totalChips = netTotalQty * chipChannels;

                List<Long> remainingQtyList = group.stream()
                        .map(vo -> Optional.ofNullable(vo.getRequestedDeliveryQty())
                                .map(Integer::longValue)
                                .orElse(0L))
                        .collect(Collectors.toList());

                boolean success = floorMultiLineChaseFullSchedule(
                        group, remainingQtyList, sameFloorLines, lineMap, chipChannels,
                        tomorrow, maxOnlineDate, totalChips, newScheduleOrders,
                        lineToDateUsedChips, lineToDateCapacity,
                        cycle, shellTypeUnify, lineToDateShellTypes
                );

                if (success || remainingQtyList.stream().allMatch(q -> q <= 0)) {
                    for (ProductionPlanOrderPruductVO vo : group) {
                        scheduledPlanOrderIds.add(vo.getId());
                    }
                }
            }
        }

        List<ProductionPlanOrderPruductVO> scheduledOrders = new ArrayList<>();
        List<ProductionPlanOrderPruductVO> unscheduledOrders = new ArrayList<>();

        for (ProductionPlanOrderPruductVO orderVO : orders) {
            if (scheduledPlanOrderIds.contains(orderVO.getId())) {
                orderVO.setOrderStatus(1);
                scheduledOrders.add(orderVO);
            } else {
                unscheduledOrders.add(orderVO);
            }
        }

        return new ScheduleResult(newScheduleOrders, scheduledOrders, unscheduledOrders);
    }

    private static boolean floorMultiLineChaseFullSchedule(
            List<ProductionPlanOrderPruductVO> group,
            List<Long> remainingQtyList,
            List<Long> floorLines,
            Map<Long, ProduceLineDO> lineMap,
            int chipChannels,
            LocalDate startDate,
            LocalDate maxOnlineDate,
            long totalChips,
            List<ProductionPlanOrderScheduleDO> schedules,
            Map<Long, Map<String, BigDecimal>> usedChips,
            Map<Long, Map<String, BigDecimal>> capacityMap,
            BigDecimal cycle,
            String shellTypeUnify,
            Map<Long, Map<String, Set<String>>> shellTypesMap) {

        long remainingChips = totalChips;
        LocalDate date = startDate;

        while (remainingChips > 0 && !date.isAfter(maxOnlineDate)) {
            String fullDate = date.format(DATE_FORMATTER);

            Map<Long, BigDecimal> remainCapacityMap = new HashMap<>();
            for (Long lid : floorLines) {
                BigDecimal used = usedChips.computeIfAbsent(lid, k -> new HashMap<>())
                        .getOrDefault(fullDate, BigDecimal.ZERO);
                BigDecimal totalCap = getTotalCapacity(lid, fullDate, chipChannels, capacityMap, lineMap);
                remainCapacityMap.put(lid, totalCap.subtract(used));
            }

            if (remainCapacityMap.values().stream().allMatch(c -> c.compareTo(BigDecimal.ZERO) <= 0)) {
                date = date.plusDays(1);
                continue;
            }

            Long currentLine = remainCapacityMap.entrySet().stream()
                    .filter(e -> e.getValue().compareTo(BigDecimal.ZERO) > 0)
                    .max(Map.Entry.comparingByValue())
                    .map(Map.Entry::getKey)
                    .orElse(null);

            if (currentLine == null) {
                date = date.plusDays(1);
                continue;
            }

            ProduceLineDO line = lineMap.get(currentLine);

            Set<String> usedShells = shellTypesMap.computeIfAbsent(currentLine, k -> new HashMap<>())
                    .computeIfAbsent(fullDate, k -> new HashSet<>());
            boolean isNewShell = !usedShells.contains(shellTypeUnify);
            int maxShellTypes = Optional.ofNullable(line.getDailyShellTypeQty())
                    .map(BigDecimal::intValue).orElse(Integer.MAX_VALUE);

            if (isNewShell && usedShells.size() >= maxShellTypes) {
                date = date.plusDays(1);
                continue;
            }

            BigDecimal remainCap = remainCapacityMap.get(currentLine);
            if (remainCap.compareTo(BigDecimal.ZERO) <= 0) {
                date = date.plusDays(1);
                continue;
            }

            // 优先 minCapacityQty（件数）
            long maxQtyByMinCap = Optional.ofNullable(line.getMinCapacityQty())
                    .filter(q -> q.compareTo(BigDecimal.ZERO) > 0)
                    .map(BigDecimal::longValue)
                    .orElse(Long.MAX_VALUE);

            long requiredChipsForMaxQty = maxQtyByMinCap * (long) chipChannels;
            long actualAllocChips = Math.min(requiredChipsForMaxQty, remainCap.longValue());
            long allocQtyLong = actualAllocChips / chipChannels;

            long totalRemainingQty = remainingChips / chipChannels;
            allocQtyLong = Math.min(allocQtyLong, totalRemainingQty);

            if (allocQtyLong < MIN_BATCH_QTY && totalRemainingQty >= MIN_BATCH_QTY) {
                date = date.plusDays(1);
                continue;
            }

            if (allocQtyLong <= 0) {
                date = date.plusDays(1);
                continue;
            }

            int allocQty = (int) allocQtyLong;
            long allocChips = (long) allocQty * chipChannels;

            distributeAndAddSchedules(schedules, group, remainingQtyList, date, allocQty,
                    BigDecimal.ZERO, line.getShopFloorId(), currentLine, cycle);

            usedChips.computeIfAbsent(currentLine, k -> new HashMap<>())
                    .merge(fullDate, BigDecimal.valueOf(allocChips), BigDecimal::add);

            if (isNewShell) {
                usedShells.add(shellTypeUnify);
            }

            remainingChips -= allocChips;
            date = date.plusDays(1);
        }

        return remainingChips <= 0;
    }

    private static BigDecimal getTotalCapacity(Long lineId, String date, int chipChannels,
                                               Map<Long, Map<String, BigDecimal>> capacityMap,
                                               Map<Long, ProduceLineDO> lineMap) {

        BigDecimal calendarCapacity = capacityMap.getOrDefault(lineId, Collections.emptyMap())
                .get(date);

        // 日历有记录 → 直接使用（即使是0）
        if (calendarCapacity != null) {
            return calendarCapacity.max(BigDecimal.ZERO);
        }

        // 无日历记录 → 使用 minCapacityQty（件数） + maxCapacityQty（芯片数）
        ProduceLineDO line = lineMap.get(lineId);
        if (line == null) {
            return BigDecimal.ZERO;
        }

        // minCapacityQty → 转换为芯片数
        long chipLimitByMin = Long.MAX_VALUE;
        BigDecimal minQty = line.getMinCapacityQty();
        if (minQty != null && minQty.compareTo(BigDecimal.ZERO) > 0) {
            chipLimitByMin = minQty.longValue() * (long) chipChannels;
        }

        // maxCapacityQty
        long chipLimitByMax = Long.MAX_VALUE;
        BigDecimal maxCap = line.getMaxCapacityQty();
        if (maxCap != null && maxCap.compareTo(BigDecimal.ZERO) > 0) {
            chipLimitByMax = maxCap.longValue();
        }

        long finalChipLimit = Math.min(chipLimitByMin, chipLimitByMax);
        return BigDecimal.valueOf(finalChipLimit);
    }

    private static void distributeAndAddSchedules(
            List<ProductionPlanOrderScheduleDO> scheduleList,
            List<ProductionPlanOrderPruductVO> group,
            List<Long> remainingQtyList,
            LocalDate scheduleDate,
            int allocQty,
            BigDecimal kittedQty,
            Long workshopId,
            Long produceLineId,
            BigDecimal productionCycle) {

        int toAlloc = allocQty;
        int idx = 0;
        while (toAlloc > 0 && idx < group.size()) {
            long rem = remainingQtyList.get(idx);
            if (rem <= 0) {
                idx++;
                continue;
            }
            int assign = (int) Math.min(toAlloc, rem);
            ProductionPlanOrderPruductVO vo = group.get(idx);
            addScheduleDO(scheduleList, vo, scheduleDate, assign, kittedQty, workshopId, produceLineId, productionCycle);
            remainingQtyList.set(idx, rem - assign);
            toAlloc -= assign;
            idx++;
        }
    }

    private static void addScheduleDO(
            List<ProductionPlanOrderScheduleDO> list,
            ProductionPlanOrderPruductVO vo,
            LocalDate date,
            int qty,
            BigDecimal kitted,
            Long workshopId,
            Long lineId,
            BigDecimal cycle) {

        long cycleDays = (cycle != null && cycle.compareTo(BigDecimal.ZERO) > 0) ? cycle.longValue() : 5L;

        ProductionPlanOrderScheduleDO doObj = ProductionPlanOrderScheduleDO.builder()
                .planOrderId(vo.getId())
                .productionPlanNo(vo.getProductionPlanNo())
                .orderNo(vo.getOrderNo())
                .materialCode(vo.getMaterialCode())
                .materialName(vo.getMaterialName())
                .specModel(vo.getSpecModel())
                .scheduledQty(BigDecimal.valueOf(qty))
                .kittedQty(kitted)
                .onlineTime(date.format(DATE_FORMATTER))
                .outputTime(date.plusDays(cycleDays).format(DATE_FORMATTER))
                .workshopId(workshopId)
                .produceLineId(lineId)
                .status(0)
                .build();
        list.add(doObj);
    }
}