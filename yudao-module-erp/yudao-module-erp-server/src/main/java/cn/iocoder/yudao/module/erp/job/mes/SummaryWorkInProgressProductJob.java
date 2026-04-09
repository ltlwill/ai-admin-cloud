package cn.iocoder.yudao.module.erp.job.mes;

import cn.iocoder.yudao.framework.quartz.core.handler.JobHandler;
import cn.iocoder.yudao.framework.tenant.core.aop.TenantIgnore;
import cn.iocoder.yudao.module.erp.service.mes.WorkInProgressProductService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

/**
 * 汇总在制产品信息
 */
@Slf4j
@Component
public class SummaryWorkInProgressProductJob implements JobHandler {

    @Resource
    private WorkInProgressProductService workInProgressProductService;

    @Override
    @TenantIgnore
    public String execute(String param) throws Exception {
        log.error("================== 开始汇总MES在制产品信息 ======================");
        String message = "success";
        try{
            workInProgressProductService.summaryWorkInProgressProductData();
        }catch (Exception e) {
            log.error("[summaryWorkInProgressProductData][执行异常]", e);
            message = "error: " + e.getMessage();
        }
        return message;
    }
}
