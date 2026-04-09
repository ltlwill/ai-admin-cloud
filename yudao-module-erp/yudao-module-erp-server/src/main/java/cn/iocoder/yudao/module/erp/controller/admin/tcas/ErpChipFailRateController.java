package cn.iocoder.yudao.module.erp.controller.admin.tcas;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.erp.controller.admin.tcas.vo.ChipFailRecordResVO;
import cn.iocoder.yudao.module.erp.controller.admin.tcas.vo.ChipRateReqVO;
import cn.iocoder.yudao.module.erp.convert.chip.ChipConvert;
import cn.iocoder.yudao.module.erp.dal.dataobject.tcas.ErpChipFailRecordDO;
import cn.iocoder.yudao.module.erp.service.tcas.ChipFailRateService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;


@Tag(name = "Erp报表 -芯片死亡率报表")
@RestController
@RequestMapping("/erp/chip-fail-rate")
@Validated
public class ErpChipFailRateController {

    @Resource
    private ChipFailRateService chipFailRateService;


    @GetMapping("execute")
    @Operation(summary = "芯片死亡记录")
    public void chipFailRecord(@RequestParam("startTime") String startTime,@RequestParam("endTime") String endTime){
        chipFailRateService.chipFailRecord(startTime,endTime);
    }


    @PostMapping("/failReport")
    @Operation(summary = "PC1与PC3芯片死亡率报表")
    public CommonResult<PageResult<ErpChipFailRecordDO>> chipFailRate(@RequestBody ChipRateReqVO chipRateReqVO){
        PageResult<ErpChipFailRecordDO> erpChipFailRecordDOPageResult = chipFailRateService.selectRecordPage(chipRateReqVO);
        return CommonResult.success(erpChipFailRecordDOPageResult);
    }


    @GetMapping("/export")
    @Operation(summary = "导出pc1与pc3的死亡率报表")
    public void export(@Validated ChipRateReqVO chipRateReqVO,HttpServletResponse response) throws IOException {

        chipRateReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ErpChipFailRecordDO> erpChipFailRecordDOS = chipFailRateService.chipFailRate(chipRateReqVO);
        erpChipFailRecordDOS = erpChipFailRecordDOS.stream().filter(item->item.getPc1DeviceCount() != 0 && item.getPc3DeviceCount() != 0).toList();
        ExcelUtils.write(response, "用户数据.xls", "数据", ChipFailRecordResVO.class,
                ChipConvert.INSTANCE.convertList(erpChipFailRecordDOS));
    }



    @GetMapping("interval")
    @Operation(summary = "区间芯片死亡记录执行")
    public CommonResult intervalChipFailRecord(@RequestParam("startTime") String startTime,@RequestParam("endTime") String endTime){
        return chipFailRateService.intervalChipFailRecord(startTime, endTime);
    }


}
