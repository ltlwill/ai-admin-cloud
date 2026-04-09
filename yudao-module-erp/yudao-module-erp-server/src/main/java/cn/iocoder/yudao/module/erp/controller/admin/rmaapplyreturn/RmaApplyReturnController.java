package cn.iocoder.yudao.module.erp.controller.admin.rmaapplyreturn;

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

import cn.iocoder.yudao.module.erp.controller.admin.rmaapplyreturn.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.rmaapplyreturn.RmaApplyReturnDO;
import cn.iocoder.yudao.module.erp.service.rmaapplyreturn.RmaApplyReturnService;

@Tag(name = "管理后台 - RMA客退申请")
@RestController
@RequestMapping("/erp/rma-apply-return")
@Validated
public class RmaApplyReturnController {

    @Resource
    private RmaApplyReturnService rmaApplyReturnService;

    @PostMapping("/create")
    @Operation(summary = "创建RMA客退申请")
    @PreAuthorize("@ss.hasPermission('erp:rma-apply-return:create')")
    public CommonResult<RmaApplyReturnRespVO> createRmaApplyReturn(@Valid @RequestBody RmaApplyReturnSaveReqVO createReqVO) {
        RmaApplyReturnDO returnDO = rmaApplyReturnService.createRmaApplyReturn(createReqVO);
        return success(BeanUtils.toBean(returnDO, RmaApplyReturnRespVO.class));
    }

    @PutMapping("/update")
    @Operation(summary = "更新RMA客退申请")
    @PreAuthorize("@ss.hasPermission('erp:rma-apply-return:update')")
    public CommonResult<RmaApplyReturnRespVO> updateRmaApplyReturn(@Valid @RequestBody RmaApplyReturnSaveReqVO updateReqVO) {
        RmaApplyReturnDO returnDO = rmaApplyReturnService.updateRmaApplyReturn(updateReqVO);
        return success(BeanUtils.toBean(returnDO, RmaApplyReturnRespVO.class));
    }

    @PutMapping("/approval")
    @Operation(summary = "审核RMA客退申请")
    @PreAuthorize("@ss.hasPermission('erp:rma-apply-return:update')")
    public CommonResult<RmaApplyReturnRespVO> approvalRmaApplyReturn(@Valid Long id,Integer verify, String materialType, String verifyComment) {
        RmaApplyReturnDO returnDO = rmaApplyReturnService.approvalRmaApplyReturn(id, verify, materialType, verifyComment);
        return success(BeanUtils.toBean(returnDO, RmaApplyReturnRespVO.class));
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除RMA客退申请")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('erp:rma-apply-return:delete')")
    public CommonResult<Boolean> deleteRmaApplyReturn(@RequestParam("id") Integer id) {
        rmaApplyReturnService.deleteRmaApplyReturn(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得RMA客退申请")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('erp:rma-apply-return:query')")
    public CommonResult<RmaApplyReturnRespVO> getRmaApplyReturn(@RequestParam("id") Integer id) {
        RmaApplyReturnDO rmaApplyReturn = rmaApplyReturnService.getRmaApplyReturn(id);
        return success(BeanUtils.toBean(rmaApplyReturn, RmaApplyReturnRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得RMA客退申请分页")
    @PreAuthorize("@ss.hasPermission('erp:rma-apply-return:query')")
    public CommonResult<PageResult<RmaApplyReturnRespVO>> getRmaApplyReturnPage(@Valid RmaApplyReturnPageReqVO pageReqVO) {
        PageResult<RmaApplyReturnDO> pageResult = rmaApplyReturnService.getRmaApplyReturnPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, RmaApplyReturnRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出RMA客退申请 Excel")
    @PreAuthorize("@ss.hasPermission('erp:rma-apply-return:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportRmaApplyReturnExcel(@Valid RmaApplyReturnPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<RmaApplyReturnDO> list = rmaApplyReturnService.getRmaApplyReturnPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "RMA客退申请.xls", "数据", RmaApplyReturnRespVO.class,
                        BeanUtils.toBean(list, RmaApplyReturnRespVO.class));
    }

    @GetMapping("/getRmaNoList")
    @Operation(summary = "获取所有的rma编号")
    public CommonResult<List<String>> getRmaNoList() {
        return success(rmaApplyReturnService.getRmaNoList());
    }

    @GetMapping("/getDetailCount")
    @Operation(summary = "获取明细数量")
    public CommonResult<Long> getDetailCount(@RequestParam("rmaNo") String rmaNo) {
        return success(rmaApplyReturnService.getRmaDetailCount(rmaNo));
    }



}