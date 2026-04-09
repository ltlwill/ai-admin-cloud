package cn.iocoder.yudao.module.erp.controller.admin.rmaliabilitydetermination;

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

import cn.iocoder.yudao.module.erp.controller.admin.rmaliabilitydetermination.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.rmaliabilitydetermination.RmaLiabilityDeterminationDO;
import cn.iocoder.yudao.module.erp.service.rmaliabilitydetermination.RmaLiabilityDeterminationService;

@Tag(name = "管理后台 - 责任判定")
@RestController
@RequestMapping("/erp/rma-liability-determination")
@Validated
public class RmaLiabilityDeterminationController {

    @Resource
    private RmaLiabilityDeterminationService rmaLiabilityDeterminationService;

    @PostMapping("/create")
    @Operation(summary = "创建责任判定")
    @PreAuthorize("@ss.hasPermission('erp:rma-liability-determination:create')")
    public CommonResult<Integer> createRmaLiabilityDetermination(@Valid @RequestBody RmaLiabilityDeterminationSaveReqVO createReqVO) {
        return success(rmaLiabilityDeterminationService.createRmaLiabilityDetermination(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新责任判定")
    @PreAuthorize("@ss.hasPermission('erp:rma-liability-determination:update')")
    public CommonResult<Boolean> updateRmaLiabilityDetermination(@Valid @RequestBody RmaLiabilityDeterminationSaveReqVO updateReqVO) {
        rmaLiabilityDeterminationService.updateRmaLiabilityDetermination(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除责任判定")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('erp:rma-liability-determination:delete')")
    public CommonResult<Boolean> deleteRmaLiabilityDetermination(@RequestParam("id") Integer id) {
        rmaLiabilityDeterminationService.deleteRmaLiabilityDetermination(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得责任判定")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('erp:rma-liability-determination:query')")
    public CommonResult<RmaLiabilityDeterminationRespVO> getRmaLiabilityDetermination(@RequestParam("id") Integer id) {
        RmaLiabilityDeterminationDO rmaLiabilityDetermination = rmaLiabilityDeterminationService.getRmaLiabilityDetermination(id);
        return success(BeanUtils.toBean(rmaLiabilityDetermination, RmaLiabilityDeterminationRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得责任判定分页")
    @PreAuthorize("@ss.hasPermission('erp:rma-liability-determination:query')")
    public CommonResult<PageResult<RmaLiabilityDeterminationRespVO>> getRmaLiabilityDeterminationPage(@Valid RmaLiabilityDeterminationPageReqVO pageReqVO) {
        PageResult<RmaLiabilityDeterminationDO> pageResult = rmaLiabilityDeterminationService.getRmaLiabilityDeterminationPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, RmaLiabilityDeterminationRespVO.class));
    }

    @GetMapping("/simple-list")
    @Operation(summary = "获得责任判定列表")
    @PreAuthorize("@ss.hasPermission('erp:rma-liability-determination:query')")
    public CommonResult<List<RmaLiabilityDeterminationRespVO>> getRmaLiabilityDeterminationSimpleList(@Valid RmaLiabilityDeterminationPageReqVO pageReqVO) {
        List<RmaLiabilityDeterminationDO> list = rmaLiabilityDeterminationService.getRmaLiabilityDeterminationSimpleList(pageReqVO);
        return success(BeanUtils.toBean(list, RmaLiabilityDeterminationRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出责任判定 Excel")
    @PreAuthorize("@ss.hasPermission('erp:rma-liability-determination:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportRmaLiabilityDeterminationExcel(@Valid RmaLiabilityDeterminationPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<RmaLiabilityDeterminationDO> list = rmaLiabilityDeterminationService.getRmaLiabilityDeterminationPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "责任判定.xls", "数据", RmaLiabilityDeterminationRespVO.class,
                        BeanUtils.toBean(list, RmaLiabilityDeterminationRespVO.class));
    }


    @GetMapping("/getExecptionList")
    @Operation(summary = "获取所有异常类型")
    public CommonResult<List<String>> getExecptionList() {
        List<String> execptionList = rmaLiabilityDeterminationService.getExecptionList();
        return success(execptionList);
    }


    @GetMapping("/getLiabilityDeterminationList")
    @Operation(summary = "获取满足条件的数据")
    public CommonResult<List<RmaLiabilityDeterminationDO>> getLiabilityDeterminationList(@RequestParam("exceptionReason") String exceptionReason) {
        List<RmaLiabilityDeterminationDO> liabilityDeterminationList = rmaLiabilityDeterminationService.getLiabilityDeterminationList(exceptionReason);
        return success(liabilityDeterminationList);
    }
}