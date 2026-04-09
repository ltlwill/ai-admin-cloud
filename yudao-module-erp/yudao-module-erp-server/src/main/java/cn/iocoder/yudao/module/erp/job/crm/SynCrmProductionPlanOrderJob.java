package cn.iocoder.yudao.module.erp.job.crm;

import cn.iocoder.yudao.framework.quartz.core.handler.JobHandler;
import cn.iocoder.yudao.framework.tenant.core.aop.TenantIgnore;
import cn.iocoder.yudao.module.erp.service.productionplanorder.ProductionPlanOrderService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

/**
 * 同步crm生产计划单
 */
@Slf4j
@Component
public class SynCrmProductionPlanOrderJob implements JobHandler {

    @Resource
    private ProductionPlanOrderService productionPlanOrderService;
     /** 
      * @description: 
      * @param: 2025-08-12
      * @return:  
      * @author xiehuigang
      * @date: 2025/8/12 19:29
      */

    @Override
    @TenantIgnore
    public String execute(String param) throws Exception{
        log.error("================== 开始同步crm生产计划单信息 ======================");
        boolean success = productionPlanOrderService.synCrmProductionPlanOrder( param);
        return success ? "成功" : "失败";
    }
}
