package cn.iocoder.yudao.module.erp.job.erp;

import cn.iocoder.yudao.framework.quartz.core.handler.JobHandler;
import cn.iocoder.yudao.framework.tenant.core.aop.TenantIgnore;
import cn.iocoder.yudao.module.erp.service.productionplanorder.ProductionPlanOrderService;
import cn.iocoder.yudao.module.erp.service.productionplanorderschedule.ProductionPlanOrderScheduleService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
 /**
  * @description: 已生产定时器 每天晚上11:00执行 更新生产计划单状态
  * @param:
  * @return:
  * @author xiehuigang
  * @date: 2025/10/14 19:34
  */
@Slf4j
@Component
public class ProductioningJob implements JobHandler {

    @Resource
     ProductionPlanOrderScheduleService productionPlanOrderScheduleService;

    @Resource
     ProductionPlanOrderService productionPlanOrderService;

    @Override
    @TenantIgnore
    public String execute(String param) throws Exception {
        log.error("================== ProductioningJob ................. ======================");
        String message = "success";
        try{
//            productionPlanOrderScheduleService.updateProducePlanOrderSchedule();
            productionPlanOrderService.updateBatchScheduledOrderStatus();
        }catch (Exception e) {
            log.error("[ProductioningJob][执行异常]", e);
            message = "error: " + e.getMessage();
        }
        return message;
    }
}
