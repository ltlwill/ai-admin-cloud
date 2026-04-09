package cn.iocoder.yudao.module.erp.bzutil;


import cn.iocoder.yudao.module.erp.controller.admin.productionplanorder.vo.ProductionPlanOrderPruductVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.productionplanorderschedule.ProductionPlanOrderScheduleDO;

import java.util.List;

/**
 * @author xiehuigang
 * @description: TODO
 * @date 2025/12/2 19:50
 */
public class ScheduleBase {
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
}
