package cn.iocoder.yudao.module.erp.controller.admin.ageingtime;

import org.springframework.web.bind.annotation.*;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.security.access.prepost.PreAuthorize;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Operation;

import jakarta.validation.*;
import jakarta.servlet.http.*;
import java.util.*;
import java.io.IOException;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import static cn.iocoder.yudao.framework.apilog.core.enums.OperateTypeEnum.*;

import cn.iocoder.yudao.module.erp.controller.admin.ageingtime.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.ageingtime.AgeingTimeDO;
import cn.iocoder.yudao.module.erp.service.ageingtime.AgeingTimeService;

@Tag(name = "管理后台 - ERP 芯片老化时间")
@RestController
@RequestMapping("/erp/ageing-time")
@Validated
public class AgeingTimeController {

    @Resource
    private AgeingTimeService ageingTimeService;

    @PostMapping("/create")
    @Operation(summary = "创建ERP 芯片老化时间")
    @PreAuthorize("@ss.hasPermission('erp:ageing-time:create')")
    public CommonResult<Long> createAgeingTime(@Valid @RequestBody AgeingTimeSaveReqVO createReqVO) {
        return success(ageingTimeService.createAgeingTime(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新ERP 芯片老化时间")
    @PreAuthorize("@ss.hasPermission('erp:ageing-time:update')")
    public CommonResult<Boolean> updateAgeingTime(@Valid @RequestBody AgeingTimeSaveReqVO updateReqVO) {
        ageingTimeService.updateAgeingTime(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除ERP 芯片老化时间")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('erp:ageing-time:delete')")
    public CommonResult<Boolean> deleteAgeingTime(@RequestParam("id") Long id) {
        ageingTimeService.deleteAgeingTime(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得ERP 芯片老化时间")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('erp:ageing-time:query')")
    public CommonResult<AgeingTimeRespVO> getAgeingTime(@RequestParam("id") Long id) {
        AgeingTimeDO ageingTime = ageingTimeService.getAgeingTime(id);
        return success(BeanUtils.toBean(ageingTime, AgeingTimeRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得ERP 芯片老化时间分页")
    @PreAuthorize("@ss.hasPermission('erp:ageing-time:query')")
    public CommonResult<PageResult<AgeingTimeRespVO>> getAgeingTimePage(@Valid AgeingTimePageReqVO pageReqVO) {
        PageResult<AgeingTimeDO> pageResult = ageingTimeService.getAgeingTimePage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, AgeingTimeRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出ERP 芯片老化时间 Excel")
    @PreAuthorize("@ss.hasPermission('erp:ageing-time:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportAgeingTimeExcel(@Valid AgeingTimePageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<AgeingTimeDO> list = ageingTimeService.getAgeingTimePage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "ERP 芯片老化时间.xls", "数据", AgeingTimeRespVO.class,
                        BeanUtils.toBean(list, AgeingTimeRespVO.class));
    }

}