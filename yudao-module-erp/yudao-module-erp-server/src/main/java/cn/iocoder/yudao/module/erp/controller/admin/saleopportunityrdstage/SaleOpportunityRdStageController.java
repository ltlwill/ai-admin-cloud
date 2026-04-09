package cn.iocoder.yudao.module.erp.controller.admin.saleopportunityrdstage;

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

import cn.iocoder.yudao.module.erp.controller.admin.saleopportunityrdstage.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.saleopportunityrdstage.SaleOpportunityRdStageDO;
import cn.iocoder.yudao.module.erp.service.saleopportunityrdstage.SaleOpportunityRdStageService;

@Tag(name = "管理后台 - 销售机会项目研发阶段信息")
@RestController
@RequestMapping("/erp/sale-opportunity-rd-stage")
@Validated
public class SaleOpportunityRdStageController {

    @Resource
    private SaleOpportunityRdStageService saleOpportunityRdStageService;

    @PostMapping("/create")
    @Operation(summary = "创建销售机会项目研发阶段信息")
    @PreAuthorize("@ss.hasPermission('erp:sale-opportunity-rd-stage:create')")
    public CommonResult<Long> createSaleOpportunityRdStage(@Valid @RequestBody SaleOpportunityRdStageSaveReqVO createReqVO) {
        return success(saleOpportunityRdStageService.createSaleOpportunityRdStage(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新销售机会项目研发阶段信息")
    @PreAuthorize("@ss.hasPermission('erp:sale-opportunity-rd-stage:update')")
    public CommonResult<Boolean> updateSaleOpportunityRdStage(@Valid @RequestBody SaleOpportunityRdStageSaveReqVO updateReqVO) {
        saleOpportunityRdStageService.updateSaleOpportunityRdStage(updateReqVO);
        return success(true);
    }

    @PutMapping("/update-optical-rd-status")
    @Operation(summary = "更新销售机会项目研发阶段状态信息(光学)")
//    @PreAuthorize("@ss.hasPermission('erp:sale-opportunity-rd-stage:update')")
    public CommonResult<SaleOpportunityRdStageDO> updateSaleOpportunityOpticalRdStageStatus(@Valid Long opportunityId,Integer rdStage
            , Integer rdStatus,String rdDesc,String developerId) {
        SaleOpportunityRdStageDO sorDao = saleOpportunityRdStageService.updateSaleOpportunityOpticalRdStageStatus(opportunityId,rdStage
                ,rdStatus,rdDesc,developerId);
        return success(sorDao);
    }
    @PutMapping("/update-mechanical-rd-status")
    @Operation(summary = "更新销售机会项目研发阶段状态信息(机械)")
//    @PreAuthorize("@ss.hasPermission('erp:sale-opportunity-rd-stage:update')")
    public CommonResult<SaleOpportunityRdStageDO> updateSaleOpportunityMechanicalRdStageStatus(@Valid Long opportunityId,Integer rdStage
            , Integer rdStatus,String rdDesc,String developerId) {
        SaleOpportunityRdStageDO sorDao = saleOpportunityRdStageService.updateSaleOpportunityMechanicalRdStageStatus(opportunityId
                ,rdStage,rdStatus,rdDesc,developerId);
        return success(sorDao);
    }

    @PutMapping("/update-optical-approve-status")
    @Operation(summary = "更新销售机会项目研发阶段状态信息(光学)")
//    @PreAuthorize("@ss.hasPermission('erp:sale-opportunity-rd-stage:update')")
    public CommonResult<SaleOpportunityRdStageRespVO> updateSaleOpportunityOpticalRdApproveStatus(@Valid Long opportunityId,Integer rdStage
            ,Integer approveStatus,String approveComment,String developerId) {
        SaleOpportunityRdStageDO sorDao = saleOpportunityRdStageService.updateSaleOpportunityOpticalRdApproveStatus(opportunityId,
                rdStage,approveStatus,approveComment,developerId);
        return success(BeanUtils.toBean(sorDao,SaleOpportunityRdStageRespVO.class));
    }

    @PutMapping("/update-mechanical-approve-status")
    @Operation(summary = "更新销售机会项目研发阶段状态信息(光学)")
//    @PreAuthorize("@ss.hasPermission('erp:sale-opportunity-rd-stage:update')")
    public CommonResult<SaleOpportunityRdStageRespVO> updateSaleOpportunityMechanicalRdApproveStatus(@Valid Long opportunityId,Integer rdStage
            ,Integer approveStatus,String approveComment,String developerId) {
        SaleOpportunityRdStageDO sorDao = saleOpportunityRdStageService.updateSaleOpportunityMechanicalRdApproveStatus(opportunityId,
                rdStage,approveStatus,approveComment,developerId);
        return success(BeanUtils.toBean(sorDao,SaleOpportunityRdStageRespVO.class));
    }


    @DeleteMapping("/delete")
    @Operation(summary = "删除销售机会项目研发阶段信息")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('erp:sale-opportunity-rd-stage:delete')")
    public CommonResult<Boolean> deleteSaleOpportunityRdStage(@RequestParam("id") Long id) {
        saleOpportunityRdStageService.deleteSaleOpportunityRdStage(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得销售机会项目研发阶段信息")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('erp:sale-opportunity-rd-stage:query')")
    public CommonResult<SaleOpportunityRdStageRespVO> getSaleOpportunityRdStage(@RequestParam("id") Long id) {
        SaleOpportunityRdStageDO saleOpportunityRdStage = saleOpportunityRdStageService.getSaleOpportunityRdStage(id);
        return success(BeanUtils.toBean(saleOpportunityRdStage, SaleOpportunityRdStageRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得销售机会项目研发阶段信息分页")
    @PreAuthorize("@ss.hasPermission('erp:sale-opportunity-rd-stage:query')")
    public CommonResult<PageResult<SaleOpportunityRdStageRespVO>> getSaleOpportunityRdStagePage(@Valid SaleOpportunityRdStagePageReqVO pageReqVO) {
        PageResult<SaleOpportunityRdStageDO> pageResult = saleOpportunityRdStageService.getSaleOpportunityRdStagePage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, SaleOpportunityRdStageRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出销售机会项目研发阶段信息 Excel")
    @PreAuthorize("@ss.hasPermission('erp:sale-opportunity-rd-stage:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportSaleOpportunityRdStageExcel(@Valid SaleOpportunityRdStagePageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<SaleOpportunityRdStageDO> list = saleOpportunityRdStageService.getSaleOpportunityRdStagePage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "销售机会项目研发阶段信息.xls", "数据", SaleOpportunityRdStageRespVO.class,
                        BeanUtils.toBean(list, SaleOpportunityRdStageRespVO.class));
    }

}