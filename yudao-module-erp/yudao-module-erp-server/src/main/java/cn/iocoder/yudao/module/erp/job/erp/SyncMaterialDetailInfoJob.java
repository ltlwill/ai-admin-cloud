package cn.iocoder.yudao.module.erp.job.erp;
import cn.iocoder.yudao.framework.quartz.core.handler.JobHandler;
import cn.iocoder.yudao.module.erp.service.rmamaterialdetail.RmaMaterialDetailService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class SyncMaterialDetailInfoJob implements JobHandler {

    @Resource
    private RmaMaterialDetailService rmaMaterialDetailService;

    @Override
    public String execute(String param) throws Exception {
        log.info("SyncMaterialDetailInfoJob execute 开始执行");
        boolean success = true;
        try {
            rmaMaterialDetailService.syncDetailsProduceAndWarehouseInfo();
        } catch (Exception e) {
            log.error("SyncMaterialDetailInfoJob execute 执行异常", e);
            success = false;
        }finally {
            log.info("SyncMaterialDetailInfoJob execute 执行结束");
        }
        return success ? "成功" : "失败";
    }
}
