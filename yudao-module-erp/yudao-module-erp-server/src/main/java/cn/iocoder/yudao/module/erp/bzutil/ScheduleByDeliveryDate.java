package cn.iocoder.yudao.module.erp.bzutil;

import cn.iocoder.yudao.module.erp.controller.admin.productionplanorder.vo.ProductionPlanOrderPruductVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.produceline.ProduceLineDO;
import cn.iocoder.yudao.module.erp.dal.dataobject.productionplanorderschedule.ProductionPlanOrderScheduleDO;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 按交期倒排的生产排产算法（新需求版）
 * 排产数量 = remainingQty
 * 上线时间 = requestedDeliveryDate - 产线生产周期
 * 完全不考虑齐套、不考虑产能
 */
public class ScheduleByDeliveryDate extends ScheduleBase {

    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE;

    /**
     * 主入口
     * @param saleOrderMaterialVOs   待排产订单列表（必须包含 remainingQty、requestedDeliveryDate、produceLineId）
     * @param produceLines           所有产线信息（用于取生产周期和车间）
     * @return ScheduleResult 包含排产记录、已排产订单、未排产订单
     */
    public static ScheduleResult scheduleProductionWithStats(
            List<ProductionPlanOrderPruductVO> saleOrderMaterialVOs,
            List<ProduceLineDO> produceLines) {

        List<ProductionPlanOrderScheduleDO> scheduleOrders = new ArrayList<>();
        List<ProductionPlanOrderPruductVO> scheduledOrders = new ArrayList<>();
        List<ProductionPlanOrderPruductVO> unscheduledOrders = new ArrayList<>();

        if (saleOrderMaterialVOs == null || saleOrderMaterialVOs.isEmpty()) {
            return new ScheduleResult(scheduleOrders, scheduledOrders, unscheduledOrders);
        }

        // 构建 产线ID → ProduceLineDO 快速索引（只保留启用状态）
        Map<Long, ProduceLineDO> lineMap = new HashMap<>();
        for (ProduceLineDO line : produceLines) {
            if (line.getStatus() != null && line.getStatus() == 0) { // 0-启用
                lineMap.put(line.getId(), line);
            }
        }

        for (ProductionPlanOrderPruductVO orderVO : saleOrderMaterialVOs) {
            Long planOrderId = orderVO.getId();
            if (planOrderId == null) {
                unscheduledOrders.add(orderVO);
                continue;
            }

            // 1. 必须指定产线且产线启用
            Long produceLineId = orderVO.getProduceLineId();
            ProduceLineDO line = (produceLineId != null) ? lineMap.get(produceLineId) : null;
            if (line == null) {
                unscheduledOrders.add(orderVO);
                continue;
            }

            // 2. 必须有剩余待交付数量
            Integer remainingQty = orderVO.getRequestedDeliveryQty();
            if (remainingQty == null || remainingQty <= 0) {
                unscheduledOrders.add(orderVO);
                continue;
            }

            // 3. 必须有客户期望交货日期
            String requestedDeliveryDateStr = orderVO.getRequestedDeliveryDate();
            if (requestedDeliveryDateStr == null || requestedDeliveryDateStr.isBlank()) {
                unscheduledOrders.add(orderVO);
                continue;
            }

            LocalDate deliveryDate;
            try {
                deliveryDate = LocalDate.parse(requestedDeliveryDateStr.trim(), DATE_FORMATTER);
            } catch (Exception e) {
                unscheduledOrders.add(orderVO);
                continue;
            }

            // 4. 计算上线日期 = 交期 - 生产周期
            BigDecimal cycle = line.getProductionCycle();
            long cycleDays = (cycle != null && cycle.compareTo(BigDecimal.ZERO) > 0)
                    ? cycle.longValue()
                    : 5L; // 防止空值，默认 5 天

            LocalDate onlineDate = deliveryDate.minusDays(cycleDays);

            // 5. 生成排产记录（一次排完剩余数量）
            ProductionPlanOrderScheduleDO scheduleDO = ProductionPlanOrderScheduleDO.builder()
                    .planOrderId(planOrderId)
                    .productionPlanNo(orderVO.getProductionPlanNo())
                    .orderNo(orderVO.getOrderNo())
                    .materialCode(orderVO.getMaterialCode())
                    .materialName(orderVO.getMaterialName())
                    .specModel(orderVO.getSpecModel())
                    .scheduledQty(BigDecimal.valueOf(remainingQty))
                    .kittedQty(BigDecimal.ZERO)                 // 本算法不基于齐套，统一为 0
                    .onlineTime(onlineDate.format(DATE_FORMATTER))
                    .outputTime(deliveryDate.format(DATE_FORMATTER)) // 产出时间就是期望交期
                    .workshopId(line.getShopFloorId())
                    .produceLineId(produceLineId)
                    .status(0)                                   // 启用
                    .sealedStatus(0)                             // 未封存
                    .build();

            scheduleOrders.add(scheduleDO);

            // 标记订单为已排产
            orderVO.setOrderStatus(1);
            scheduledOrders.add(orderVO);
        }

        // 未排产的订单（上面已经被过滤掉的）
        for (ProductionPlanOrderPruductVO orderVO : saleOrderMaterialVOs) {
            if (orderVO.getOrderStatus() == null || orderVO.getOrderStatus() != 1) {
                unscheduledOrders.add(orderVO);
            }
        }

        return new ScheduleResult(scheduleOrders, scheduledOrders, unscheduledOrders);
    }
}