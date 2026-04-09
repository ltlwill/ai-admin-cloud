package cn.iocoder.yudao.module.edu.job.test;

import cn.iocoder.yudao.framework.quartz.core.handler.JobHandler;
import cn.iocoder.yudao.framework.tenant.core.aop.TenantIgnore;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class TestJob1 implements JobHandler {
    @Override
    @TenantIgnore
    public String execute(String param) throws Exception {
        log.error("================== Test job ................. ======================");
        return "";
    }
}
