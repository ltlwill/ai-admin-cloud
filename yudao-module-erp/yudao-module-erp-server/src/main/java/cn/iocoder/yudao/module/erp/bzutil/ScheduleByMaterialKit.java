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
 * 仅仅按物料齐套时间排产，不按产能和要货时间排产
 * 排产时间为齐套时间的第二天
 * 排产数量为齐套数量
 */
public class ScheduleByMaterialKit extends ScheduleBase {

    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE;

    /**
     * 主入口
     */
    public static ScheduleResult scheduleProductionWithStats(
            List<ProductionPlanOrderPruductVO> saleOrderMaterialVOs,
            List<ProductionPlanOrderKitDO> productionPlanOrderKitDOList,
            List<ProduceLineDO> produceLines) {

        List<ProductionPlanOrderScheduleDO> newScheduleOrders = new ArrayList<>();
        Set<Long> scheduledPlanOrderIds = new HashSet<>();

        if (saleOrderMaterialVOs == null || saleOrderMaterialVOs.isEmpty()) {
            return new ScheduleResult(newScheduleOrders, new ArrayList<>(), new ArrayList<>());
        }

        // 构建 planOrderId -> KitDO 映射（如果多个，求和 kittedQty，取最早 kittedTime）
        Map<Long, ProductionPlanOrderKitDO> kitMap = new HashMap<>();
        for (ProductionPlanOrderKitDO kit : productionPlanOrderKitDOList) {
            if (kit.getKittedQty() != null && kit.getKittedQty().compareTo(BigDecimal.ZERO) > 0 && kit.getKittedTime() != null) {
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

        // 构建启用产线映射
        Map<Long, ProduceLineDO> lineMap = produceLines.stream()
                .filter(line -> line.getStatus() != null && line.getStatus() == 0)
                .collect(Collectors.toMap(ProduceLineDO::getId, line -> line));

        for (ProductionPlanOrderPruductVO orderVO : saleOrderMaterialVOs) {
            Long planOrderId = orderVO.getId();
            if (planOrderId == null) {
                continue;
            }

            Long produceLineId = orderVO.getProduceLineId();
            if (produceLineId == null || !lineMap.containsKey(produceLineId)) {
                continue; // 无有效产线
            }

            ProductionPlanOrderKitDO kit = kitMap.get(planOrderId);
            if (kit == null || kit.getKittedQty().compareTo(BigDecimal.ZERO) <= 0 || kit.getKittedTime() == null) {
                continue; // 无齐套
            }

            LocalDate kittedDate;
            try {
                kittedDate = LocalDate.parse(kit.getKittedTime(), DATE_FORMATTER);
            } catch (Exception e) {
                continue; // 无效日期
            }

            LocalDate scheduleDate = kittedDate.plusDays(1);

            BigDecimal kittedQty = kit.getKittedQty();
            int scheduledQty = kittedQty.intValue(); // 假设整数

            if (scheduledQty <= 0) {
                continue;
            }

            ProduceLineDO line = lineMap.get(produceLineId);
            BigDecimal productionCycle = line.getProductionCycle();

            addScheduleDO(newScheduleOrders, orderVO, scheduleDate, scheduledQty, kittedQty, line.getShopFloorId(), produceLineId, productionCycle);

            scheduledPlanOrderIds.add(planOrderId);
        }

        // 分离已排产和未排产订单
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

        long cycleDays = (productionCycle != null && productionCycle.compareTo(BigDecimal.ZERO) > 0) ? productionCycle.longValue() : 5L;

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