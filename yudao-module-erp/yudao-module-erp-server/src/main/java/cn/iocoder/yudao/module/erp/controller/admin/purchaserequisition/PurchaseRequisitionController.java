package cn.iocoder.yudao.module.erp.controller.admin.purchaserequisition;

import cn.iocoder.yudao.framework.common.pojo.OpenApiConstant;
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

import cn.iocoder.yudao.module.erp.controller.admin.purchaserequisition.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.purchaserequisition.PurchaseRequisitionDO;
import cn.iocoder.yudao.module.erp.service.purchaserequisition.PurchaseRequisitionService;

@Tag(name = "管理后台 - 采购申请单")
@RestController
@RequestMapping(OpenApiConstant.OPEN_API_PREFIX + "/erp/purchase-requisition")
@Validated
public class PurchaseRequisitionController {

    @Resource
    private PurchaseRequisitionService purchaseRequisitionService;

    @PostMapping("/create")
    @Operation(summary = "创建采购申请单")
    //@PreAuthorize("@ss.hasPermission('erp:purchase-requisition:create')")
    public CommonResult<Integer> createPurchaseRequisition(@Valid @RequestBody PurchaseRequisitionSaveReqVO createReqVO) {
        return success(purchaseRequisitionService.createPurchaseRequisition(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新采购申请单")
    @PreAuthorize("@ss.hasPermission('erp:purchase-requisition:update')")
    public CommonResult<Boolean> updatePurchaseRequisition(@Valid @RequestBody PurchaseRequisitionSaveReqVO updateReqVO) {
        purchaseRequisitionService.updatePurchaseRequisition(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除采购申请单")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('erp:purchase-requisition:delete')")
    public CommonResult<Boolean> deletePurchaseRequisition(@RequestParam("id") Integer id) {
        purchaseRequisitionService.deletePurchaseRequisition(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得采购申请单")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('erp:purchase-requisition:query')")
    public CommonResult<PurchaseRequisitionRespVO> getPurchaseRequisition(@RequestParam("id") Integer id) {
        PurchaseRequisitionDO purchaseRequisition = purchaseRequisitionService.getPurchaseRequisition(id);
        return success(BeanUtils.toBean(purchaseRequisition, PurchaseRequisitionRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得采购申请单分页")
    @PreAuthorize("@ss.hasPermission('erp:purchase-requisition:query')")
    public CommonResult<PageResult<PurchaseRequisitionRespVO>> getPurchaseRequisitionPage(@Valid PurchaseRequisitionPageReqVO pageReqVO) {
        PageResult<PurchaseRequisitionDO> pageResult = purchaseRequisitionService.getPurchaseRequisitionPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, PurchaseRequisitionRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出采购申请单 Excel")
    @PreAuthorize("@ss.hasPermission('erp:purchase-requisition:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportPurchaseRequisitionExcel(@Valid PurchaseRequisitionPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<PurchaseRequisitionDO> list = purchaseRequisitionService.getPurchaseRequisitionPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "采购申请单.xls", "数据", PurchaseRequisitionRespVO.class,
                        BeanUtils.toBean(list, PurchaseRequisitionRespVO.class));
    }

}