package cn.iocoder.yudao.module.erp.controller.admin.rmaanalysisconfig;

import org.springframework.web.bind.annotation.*;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.security.access.prepost.PreAuthorize;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Operation;

import jakarta.validation.constraints.*;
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

import cn.iocoder.yudao.module.erp.controller.admin.rmaanalysisconfig.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.rmaanalysisconfig.RmaAnalysisConfigDO;
import cn.iocoder.yudao.module.erp.service.rmaanalysisconfig.RmaAnalysisConfigService;

@Tag(name = "管理后台 - RMA产品分析配置")
@RestController
@RequestMapping("/erp/rma-analysis-config")
@Validated
public class RmaAnalysisConfigController {

    @Resource
    private RmaAnalysisConfigService rmaAnalysisConfigService;

    @PostMapping("/create")
    @Operation(summary = "创建RMA产品分析配置")
    @PreAuthorize("@ss.hasPermission('erp:rma-analysis-config:create')")
    public CommonResult<Long> createRmaAnalysisConfig(@Valid @RequestBody RmaAnalysisConfigSaveReqVO createReqVO) {
        return success(rmaAnalysisConfigService.createRmaAnalysisConfig(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新RMA产品分析配置")
    @PreAuthorize("@ss.hasPermission('erp:rma-analysis-config:update')")
    public CommonResult<Boolean> updateRmaAnalysisConfig(@Valid @RequestBody RmaAnalysisConfigSaveReqVO updateReqVO) {
        rmaAnalysisConfigService.updateRmaAnalysisConfig(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除RMA产品分析配置")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('erp:rma-analysis-config:delete')")
    public CommonResult<Boolean> deleteRmaAnalysisConfig(@RequestParam("id") Long id) {
        rmaAnalysisConfigService.deleteRmaAnalysisConfig(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得RMA产品分析配置")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('erp:rma-analysis-config:query')")
    public CommonResult<RmaAnalysisConfigRespVO> getRmaAnalysisConfig(@RequestParam("id") Long id) {
        RmaAnalysisConfigDO rmaAnalysisConfig = rmaAnalysisConfigService.getRmaAnalysisConfig(id);
        return success(BeanUtils.toBean(rmaAnalysisConfig, RmaAnalysisConfigRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得RMA产品分析配置分页")
    @PreAuthorize("@ss.hasPermission('erp:rma-analysis-config:query')")
    public CommonResult<PageResult<RmaAnalysisConfigRespVO>> getRmaAnalysisConfigPage(@Valid RmaAnalysisConfigPageReqVO pageReqVO) {
        PageResult<RmaAnalysisConfigDO> pageResult = rmaAnalysisConfigService.getRmaAnalysisConfigPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, RmaAnalysisConfigRespVO.class));
    }

    @GetMapping("/simple-list")
    @Operation(summary = "获得RMA产品分析配置列表")
    @PreAuthorize("@ss.hasPermission('erp:rma-analysis-config:query')")
    public CommonResult<List<RmaAnalysisConfigRespVO>> getRmaAnalysisConfigSimpleList(@Valid RmaAnalysisConfigPageReqVO pageReqVO) {
        List<RmaAnalysisConfigDO> doList = rmaAnalysisConfigService.getRmaAnalysisConfigSimpleList(pageReqVO);
        return success(BeanUtils.toBean(doList, RmaAnalysisConfigRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出RMA产品分析配置 Excel")
    @PreAuthorize("@ss.hasPermission('erp:rma-analysis-config:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportRmaAnalysisConfigExcel(@Valid RmaAnalysisConfigPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<RmaAnalysisConfigDO> list = rmaAnalysisConfigService.getRmaAnalysisConfigPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "RMA产品分析配置.xls", "数据", RmaAnalysisConfigRespVO.class,
                        BeanUtils.toBean(list, RmaAnalysisConfigRespVO.class));
    }

}