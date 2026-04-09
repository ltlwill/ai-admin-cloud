package cn.iocoder.yudao.module.erp.controller.admin.rmamanagerdetail;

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

import cn.iocoder.yudao.module.erp.controller.admin.rmamanagerdetail.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.rmamanagerdetail.RmaManagerDetailDO;
import cn.iocoder.yudao.module.erp.service.rmamanagerdetail.RmaManagerDetailService;

@Tag(name = "管理后台 - RMA退货管理明细")
@RestController
@RequestMapping("/erp/rma-manager-detail")
@Validated
public class RmaManagerDetailController {

    @Resource
    private RmaManagerDetailService rmaManagerDetailService;

    @PostMapping("/create")
    @Operation(summary = "创建RMA退货管理明细")
    @PreAuthorize("@ss.hasPermission('erp:rma-manager-detail:create')")
    public CommonResult<Integer> createRmaManagerDetail(@Valid @RequestBody RmaManagerDetailSaveReqVO createReqVO) {
        return success(rmaManagerDetailService.createRmaManagerDetail(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新RMA退货管理明细")
    @PreAuthorize("@ss.hasPermission('erp:rma-manager-detail:update')")
    public CommonResult<Boolean> updateRmaManagerDetail(@Valid @RequestBody RmaManagerDetailSaveReqVO updateReqVO) {
        rmaManagerDetailService.updateRmaManagerDetail(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除RMA退货管理明细")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('erp:rma-manager-detail:delete')")
    public CommonResult<Boolean> deleteRmaManagerDetail(@RequestParam("id") Integer id) {
        rmaManagerDetailService.deleteRmaManagerDetail(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得RMA退货管理明细")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('erp:rma-manager-detail:query')")
    public CommonResult<RmaManagerDetailRespVO> getRmaManagerDetail(@RequestParam("id") Integer id) {
        RmaManagerDetailDO rmaManagerDetail = rmaManagerDetailService.getRmaManagerDetail(id);
        return success(BeanUtils.toBean(rmaManagerDetail, RmaManagerDetailRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得RMA退货管理明细分页")
    @PreAuthorize("@ss.hasPermission('erp:rma-manager-detail:query')")
    public CommonResult<PageResult<RmaManagerDetailRespVO>> getRmaManagerDetailPage(@Valid RmaManagerDetailPageReqVO pageReqVO) {
        PageResult<RmaManagerDetailDO> pageResult = rmaManagerDetailService.getRmaManagerDetailPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, RmaManagerDetailRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出RMA退货管理明细 Excel")
    @PreAuthorize("@ss.hasPermission('erp:rma-manager-detail:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportRmaManagerDetailExcel(@Valid RmaManagerDetailPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<RmaManagerDetailDO> list = rmaManagerDetailService.getRmaManagerDetailPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "RMA退货管理明细.xls", "数据", RmaManagerDetailRespVO.class,
                        BeanUtils.toBean(list, RmaManagerDetailRespVO.class));
    }

}