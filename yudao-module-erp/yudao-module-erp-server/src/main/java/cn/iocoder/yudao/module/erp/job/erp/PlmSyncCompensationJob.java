package cn.iocoder.yudao.module.erp.job.erp;

import cn.iocoder.yudao.framework.quartz.core.handler.JobHandler;
import cn.iocoder.yudao.framework.tenant.core.aop.TenantIgnore;
import cn.iocoder.yudao.module.erp.service.saleopportunity.SaleOpportunityService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

/**
 * PLM系统数据同步补偿 Job
 */
@Slf4j
@Component
public class PlmSyncCompensationJob implements JobHandler {

   @Resource
   private SaleOpportunityService saleOpportunityService;

   @Override
   @TenantIgnore
   public String execute(String param) throws Exception {
       log.error("================== PlmSyncCompensationJob ................. ======================");
       String message = "success";
       try{
           saleOpportunityService.compensationSyncToPlmFailProjects();
       }catch (Exception e) {
           log.error("抢单系统同步PLM系统补偿定时器[PlmSyncCompensationJob][执行异常]", e);
           message = "error: " + e.getMessage();
       }
       return message;
   }
}
