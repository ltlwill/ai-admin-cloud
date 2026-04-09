package cn.iocoder.yudao.module.erp.job.erp;
import cn.iocoder.yudao.framework.quartz.core.handler.JobHandler;
import cn.iocoder.yudao.module.erp.service.tcas.ChipFailRateService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class ChipFailRecordJob  implements JobHandler {



    @Resource
    private ChipFailRateService chipFailRateService;


    @Override
    public String execute(String param) throws Exception {
        log.info("ChipFailRecordJob execute 开始执行");
        chipFailRateService.chipFailRecord(null,null);
        log.info("ChipFailRecordJob execute 执行结束");
        return "success";
    }



}
