package cn.iocoder.yudao.module.erp.bzutil;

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
 * 生产排产算法（基于交期和产能，顺排从明天开始）
 *
 * 最新优化需求（针对用户反馈）：
 * 1. 同种物料优先大批量连续排产（使用主生产线）
 * 2. 排完大批量后，剩余所有小批量（包括多个 <200 的订单）尽量全部强制合并到已排产的最后一天同一条线
 * 3. 合并时完全忽略当日产能、minCapacityQty、maxCapacityQty 限制
 * 4. 仅检查交期是否允许（最后一天上线 + 生产周期 ≤ 最早交期）
 * 5. 避免出现零散小数量分散多天的情况（如 12、1、1 等）
 */
public class SchedulieByCapacityDeliveryDate extends ScheduleBase {

    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE;
    private static final int MAX_DAYS = 365;
    private static final int SMALL_THRESHOLD = 200;

    public static ScheduleResult scheduleProductionWithStats(
            List<ProductionPlanOrderPruductVO> saleOrderMaterialVOs,
            List<ProduceCapacityDetailDO> produceCapacityDetailDOList,
            List<ProduceLineDO> produceLines) {

        List<ProductionPlanOrderScheduleDO> newScheduleOrders = new ArrayList<>();
        Set<Long> scheduledPlanOrderIds = new HashSet<>();

        if (saleOrderMaterialVOs == null || saleOrderMaterialVOs.isEmpty()) {
            return new ScheduleResult(newScheduleOrders, new ArrayList<>(), new ArrayList<>());
        }

        // 产能映射
        Map<Long, Map<String, BigDecimal>> lineToDateCapacity = new HashMap<>();
        for (ProduceCapacityDetailDO detail : produceCapacityDetailDOList) {
            if (detail.getStatus() == 0) {
                lineToDateCapacity
                        .computeIfAbsent(detail.getProduceLineId(), k -> new HashMap<>())
                        .put(detail.getFullDate(), detail.getProduceCapacity());
            }
        }

        Map<Long, Map<String, BigDecimal>> lineToDateUsedChips = new HashMap<>();
        Map<Long, Map<String, Integer>> lineToDateUsedQty = new HashMap<>();

        Map<Long, ProduceLineDO> lineMap = produceLines.stream()
                .filter(l -> l.getStatus() == 0)
                .collect(Collectors.toMap(ProduceLineDO::getId, l -> l));

        if (lineMap.isEmpty()) {
            return new ScheduleResult(newScheduleOrders, new ArrayList<>(), new ArrayList<>(saleOrderMaterialVOs));
        }

        Map<String, Long> lineCodeToId = produceLines.stream()
                .collect(Collectors.toMap(ProduceLineDO::getCode, ProduceLineDO::getId, (a, b) -> a));

        // 按月份 + 物料分组
        TreeMap<YearMonth, Map<String, List<ProductionPlanOrderPruductVO>>> monthMaterialGroups = new TreeMap<>();
        for (ProductionPlanOrderPruductVO vo : saleOrderMaterialVOs) {
            String materialCode = vo.getMaterialCode();
            String deliveryStr = vo.getRequestedDeliveryDate();

            YearMonth ym = YearMonth.of(9999, 12);
            if (deliveryStr != null) {
                try {
                    LocalDate d = LocalDate.parse(deliveryStr, DATE_FORMATTER);
                    ym = YearMonth.from(d);
                } catch (Exception ignored) {}
            }

            monthMaterialGroups
                    .computeIfAbsent(ym, k -> new HashMap<>())
                    .computeIfAbsent(materialCode, k -> new ArrayList<>())
                    .add(vo);
        }

        LocalDate tomorrow = LocalDate.now().plusDays(1);

        for (YearMonth yearMonth : monthMaterialGroups.keySet()) {
            Map<String, List<ProductionPlanOrderPruductVO>> materialGroups = monthMaterialGroups.get(yearMonth);

            for (List<ProductionPlanOrderPruductVO> group : materialGroups.values()) {
                group.sort(Comparator.comparing(vo -> Optional.ofNullable(vo.getRequestedDeliveryDate()).orElse("9999-12-31")));

                ProductionPlanOrderPruductVO firstVO = group.get(0);
                Integer chipChannels = Optional.ofNullable(firstVO.getChipChannels()).orElse(0);
                Long specifiedLineId = firstVO.getProduceLineId();
                if (specifiedLineId == null || !lineMap.containsKey(specifiedLineId) || chipChannels <= 0) {
                    continue;
                }

                ProduceLineDO mainLine = lineMap.get(specifiedLineId);
                String code = mainLine.getCode();

                List<Long> lineSequence = new ArrayList<>();
                if ("B4-4F1#".equals(code)) {
                    Optional.ofNullable(lineCodeToId.get("B4-4F1#")).ifPresent(lineSequence::add);
                    Optional.ofNullable(lineCodeToId.get("B4-4F2#")).ifPresent(lineSequence::add);
                } else {
                    lineSequence.add(specifiedLineId);
                }
                if (lineSequence.isEmpty()) continue;

                BigDecimal cycle = mainLine.getProductionCycle();
                long cycleDays = cycle != null && cycle.compareTo(BigDecimal.ZERO) > 0 ? cycle.longValue() : 5L;

                LocalDate earliestDelivery = group.stream()
                        .map(ProductionPlanOrderPruductVO::getRequestedDeliveryDate)
                        .filter(Objects::nonNull)
                        .map(str -> LocalDate.parse(str, DATE_FORMATTER))
                        .min(LocalDate::compareTo)
                        .orElse(tomorrow.plusYears(10));

                LocalDate maxOnlineDate = earliestDelivery.minusDays(cycleDays + 1);
                if (maxOnlineDate.isBefore(tomorrow)) continue;

                long totalQty = group.stream()
                        .mapToLong(vo -> vo.getRequestedDeliveryQty() != null ? vo.getRequestedDeliveryQty().longValue() : 0L)
                        .sum();
                if (totalQty <= 0) continue;

                long totalChips = totalQty * chipChannels;

                List<Long> remainingQtyList = group.stream()
                        .map(vo -> vo.getRequestedDeliveryQty() != null ? vo.getRequestedDeliveryQty().longValue() : 0L)
                        .collect(Collectors.toList());

                Long primaryLine = lineSequence.get(0);

                // 第一步：优先排大批量（>=200），连续排在主线
                long bigBatchQty = 0;
                List<Integer> bigIndexes = new ArrayList<>();
                for (int i = 0; i < remainingQtyList.size(); i++) {
                    long q = remainingQtyList.get(i);
                    if (q >= SMALL_THRESHOLD) {
                        bigBatchQty += q;
                        bigIndexes.add(i);
                    }
                }

                if (bigBatchQty > 0) {
                    long bigBatchChips = bigBatchQty * chipChannels;
                    List<Long> tempRemaining = new ArrayList<>(remainingQtyList);
                    for (int i = 0; i < tempRemaining.size(); i++) {
                        if (!bigIndexes.contains(i)) {
                            tempRemaining.set(i, 0L);
                        }
                    }

                    tryContinuousOnOneLine(group, tempRemaining, primaryLine, lineMap, chipChannels,
                            tomorrow, maxOnlineDate, bigBatchChips, newScheduleOrders,
                            lineToDateUsedChips, lineToDateUsedQty, lineToDateCapacity, cycle);

                    // 回写大批量已排结果
                    for (int i : bigIndexes) {
                        remainingQtyList.set(i, tempRemaining.get(i));
                    }
                }

                // 第二步：排剩余小批量（兜底分散）
                long remainingAfterBig = remainingQtyList.stream().mapToLong(Long::longValue).sum();
                if (remainingAfterBig > 0) {
                    long remainingChips = remainingAfterBig * chipChannels;
                    disperseSchedule(group, remainingQtyList, lineSequence, lineMap, chipChannels,
                            tomorrow, maxOnlineDate, remainingChips, newScheduleOrders,
                            lineToDateUsedChips, lineToDateUsedQty, lineToDateCapacity, cycle, primaryLine);
                }

                // 第三步：强制合并所有剩余小数量到最后一天（忽略一切容量限制）
                long finalRemainingQty = remainingQtyList.stream().mapToLong(Long::longValue).sum();

                if (finalRemainingQty > 0) {
                    Optional<ProductionPlanOrderScheduleDO> lastScheduleOpt = newScheduleOrders.stream()
                            .filter(s -> group.stream().anyMatch(vo -> vo.getId().equals(s.getPlanOrderId())))
                            .max(Comparator.comparing(ProductionPlanOrderScheduleDO::getOnlineTime));

                    if (lastScheduleOpt.isPresent()) {
                        ProductionPlanOrderScheduleDO lastSchedule = lastScheduleOpt.get();
                        LocalDate lastDate = LocalDate.parse(lastSchedule.getOnlineTime(), DATE_FORMATTER);
                        Long lastLineId = lastSchedule.getProduceLineId();

                        LocalDate outputDate = lastDate.plusDays(cycleDays);
                        if (!outputDate.isAfter(earliestDelivery)) {  // 交期允许，强制合并
                            int forceQty = (int) finalRemainingQty;
                            long forceChips = (long) forceQty * chipChannels;

                            distributeAndAddSchedules(newScheduleOrders, group, remainingQtyList, lastDate, forceQty,
                                    BigDecimal.ZERO, lineMap.get(lastLineId).getShopFloorId(), lastLineId, cycle);

                            String dateStr = lastDate.format(DATE_FORMATTER);
                            lineToDateUsedChips.computeIfAbsent(lastLineId, k -> new HashMap<>())
                                    .merge(dateStr, BigDecimal.valueOf(forceChips), BigDecimal::add);
                            lineToDateUsedQty.computeIfAbsent(lastLineId, k -> new HashMap<>())
                                    .merge(dateStr, forceQty, Integer::sum);

                            // 剩余清零
                            remainingQtyList.replaceAll(q -> 0L);
                        }
                    }
                }

                // 标记已排产
                if (remainingQtyList.stream().anyMatch(q -> q == 0L && group.get(remainingQtyList.indexOf(q)).getRequestedDeliveryQty().longValue() > 0)) {
                    group.forEach(vo -> scheduledPlanOrderIds.add(vo.getId()));
                }
            }
        }

        List<ProductionPlanOrderPruductVO> scheduledOrders = new ArrayList<>();
        List<ProductionPlanOrderPruductVO> unscheduledOrders = new ArrayList<>();

        for (ProductionPlanOrderPruductVO vo : saleOrderMaterialVOs) {
            if (scheduledPlanOrderIds.contains(vo.getId())) {
                vo.setOrderStatus(1);
                scheduledOrders.add(vo);
            } else {
                unscheduledOrders.add(vo);
            }
        }

        return new ScheduleResult(newScheduleOrders, scheduledOrders, unscheduledOrders);
    }

    // 以下方法不变（已稳定）

    private static boolean tryContinuousOnOneLine(
            List<ProductionPlanOrderPruductVO> group, List<Long> remainingQtyList,
            Long targetLineId, Map<Long, ProduceLineDO> lineMap, int chipChannels,
            LocalDate tomorrow, LocalDate maxOnlineDate, long totalChips,
            List<ProductionPlanOrderScheduleDO> schedules,
            Map<Long, Map<String, BigDecimal>> usedChips, Map<Long, Map<String, Integer>> usedQty,
            Map<Long, Map<String, BigDecimal>> capacity, BigDecimal cycle) {

        long remainingChips = totalChips;
        LocalDate currentDate = tomorrow;

        while (remainingChips > 0 && !currentDate.isAfter(maxOnlineDate)) {
            String fullDate = currentDate.format(DATE_FORMATTER);

            int used = usedQty.computeIfAbsent(targetLineId, k -> new HashMap<>()).getOrDefault(fullDate, 0);
            int maxToday = Optional.ofNullable(lineMap.get(targetLineId).getMinCapacityQty())
                    .map(BigDecimal::intValue).orElse(Integer.MAX_VALUE);
            int remainQty = maxToday - used;
            if (remainQty <= 0) {
                currentDate = currentDate.plusDays(1);
                continue;
            }

            BigDecimal remCap = getRemainingCapacity(targetLineId, fullDate, capacity, usedChips, lineMap);
            if (remCap.compareTo(BigDecimal.ZERO) <= 0) {
                currentDate = currentDate.plusDays(1);
                continue;
            }

            long allocChips = Math.min(remainingChips, remCap.longValue());
            long allocQtyPrelim = allocChips / chipChannels;
            allocQtyPrelim = Math.min(allocQtyPrelim, remainQty);
            int allocQty = (int) allocQtyPrelim;
            long actualChips = (long) allocQty * chipChannels;

            if (allocQty > 0) {
                distributeAndAddSchedules(schedules, group, remainingQtyList, currentDate, allocQty,
                        BigDecimal.ZERO, lineMap.get(targetLineId).getShopFloorId(), targetLineId, cycle);

                usedChips.computeIfAbsent(targetLineId, k -> new HashMap<>())
                        .merge(fullDate, BigDecimal.valueOf(actualChips), BigDecimal::add);
                usedQty.computeIfAbsent(targetLineId, k -> new HashMap<>())
                        .merge(fullDate, allocQty, Integer::sum);

                remainingChips -= actualChips;
            }

            currentDate = currentDate.plusDays(1);
        }

        return remainingChips <= 0;
    }

    private static boolean disperseSchedule(
            List<ProductionPlanOrderPruductVO> group, List<Long> remainingQtyList,
            List<Long> lineSequence, Map<Long, ProduceLineDO> lineMap, int chipChannels,
            LocalDate tomorrow, LocalDate maxOnlineDate, long totalChips,
            List<ProductionPlanOrderScheduleDO> schedules,
            Map<Long, Map<String, BigDecimal>> usedChips, Map<Long, Map<String, Integer>> usedQty,
            Map<Long, Map<String, BigDecimal>> capacity, BigDecimal cycle, Long preferredLineId) {

        long remainingChips = totalChips;
        LocalDate currentDate = tomorrow;
        Long currentPreferred = preferredLineId;

        while (remainingChips > 0 && !currentDate.isAfter(maxOnlineDate)) {
            String fullDate = currentDate.format(DATE_FORMATTER);
            List<Long> seq = new ArrayList<>(lineSequence);
            if (currentPreferred != null) {
                seq.remove(currentPreferred);
                seq.add(0, currentPreferred);
            }

            for (Long lineId : seq) {
                if (remainingChips <= 0) break;

                int used = usedQty.computeIfAbsent(lineId, k -> new HashMap<>()).getOrDefault(fullDate, 0);
                int maxToday = Optional.ofNullable(lineMap.get(lineId).getMinCapacityQty())
                        .map(BigDecimal::intValue).orElse(Integer.MAX_VALUE);
                int remainQty = maxToday - used;
                if (remainQty <= 0) continue;

                BigDecimal remCap = getRemainingCapacity(lineId, fullDate, capacity, usedChips, lineMap);
                if (remCap.compareTo(BigDecimal.ZERO) <= 0) continue;

                long allocChips = Math.min(remainingChips, remCap.longValue());
                long allocQtyPrelim = allocChips / chipChannels;
                allocQtyPrelim = Math.min(allocQtyPrelim, remainQty);
                int allocQty = (int) allocQtyPrelim;
                long actualChips = (long) allocQty * chipChannels;

                if (allocQty > 0) {
                    distributeAndAddSchedules(schedules, group, remainingQtyList, currentDate, allocQty,
                            BigDecimal.ZERO, lineMap.get(lineId).getShopFloorId(), lineId, cycle);

                    usedChips.computeIfAbsent(lineId, k -> new HashMap<>())
                            .merge(fullDate, BigDecimal.valueOf(actualChips), BigDecimal::add);
                    usedQty.computeIfAbsent(lineId, k -> new HashMap<>())
                            .merge(fullDate, allocQty, Integer::sum);

                    remainingChips -= actualChips;
                    if (currentPreferred == null) currentPreferred = lineId;
                }
            }
            currentDate = currentDate.plusDays(1);
        }

        return totalChips - remainingChips > 0;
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

    private static BigDecimal getRemainingCapacity(Long lineId, String date,
                                                   Map<Long, Map<String, BigDecimal>> capacity,
                                                   Map<Long, Map<String, BigDecimal>> usedChips,
                                                   Map<Long, ProduceLineDO> lineMap) {
        BigDecimal total = capacity.getOrDefault(lineId, Collections.emptyMap()).getOrDefault(date, BigDecimal.ZERO);
        if (total.compareTo(BigDecimal.ZERO) <= 0) {
            ProduceLineDO line = lineMap.get(lineId);
            total = Optional.ofNullable(line).map(ProduceLineDO::getMaxCapacityQty).orElse(BigDecimal.ZERO);
        }
        BigDecimal used = usedChips.computeIfAbsent(lineId, k -> new HashMap<>()).getOrDefault(date, BigDecimal.ZERO);
        return total.subtract(used);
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

        long cycleDays = cycle != null ? cycle.longValue() : 5L;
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