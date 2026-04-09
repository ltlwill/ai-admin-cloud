package cn.iocoder.yudao.module.erp.controller.admin.saleopportunity;

import cn.iocoder.yudao.module.erp.dal.dataobject.saleopportunityrdstage.SaleOpportunityRdStageDO;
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

import cn.iocoder.yudao.module.erp.controller.admin.saleopportunity.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.saleopportunity.SaleOpportunityDO;
import cn.iocoder.yudao.module.erp.service.saleopportunity.SaleOpportunityService;

@Tag(name = "管理后台 - 销售机会")
@RestController
@RequestMapping("/erp/sale-opportunity")
@Validated
public class SaleOpportunityController {

    @Resource
    private SaleOpportunityService saleOpportunityService;

    @PostMapping("/create")
    @Operation(summary = "创建销售机会")
    @PreAuthorize("@ss.hasPermission('erp:sale-opportunity:create')")
    public CommonResult<Long> createSaleOpportunity(@Valid @RequestBody SaleOpportunitySaveReqVO createReqVO) {
        return success(saleOpportunityService.createSaleOpportunity(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新销售机会")
    @PreAuthorize("@ss.hasPermission('erp:sale-opportunity:update')")
    public CommonResult<Boolean> updateSaleOpportunity(@Valid @RequestBody SaleOpportunitySaveReqVO updateReqVO) {
        saleOpportunityService.updateSaleOpportunity(updateReqVO);
        return success(true);
    }

    @PutMapping("/publish")
    @Operation(summary = "发布项目")
    @PreAuthorize("@ss.hasPermission('erp:sale-opportunity:update')")
    public CommonResult<Boolean> publishSaleOpportunity(@Valid Long id, Integer rdType,String customSpecModel,String shellName,String projectLevel) {
        saleOpportunityService.publishSaleOpportunity(id,rdType,customSpecModel,shellName, projectLevel);
        return success(true);
    }

    @PutMapping("/update-optical-rd-status")
    @Operation(summary = "更新销售机会光学研发状态")
//    @PreAuthorize("@ss.hasPermission('erp:sale-opportunity:update')")
    public CommonResult<Boolean> updateSaleOpportunityOpticalRdStatus(@Valid Long id,Integer opticalRdStatus) {
        saleOpportunityService.updateSaleOpportunityOpticalRdStatus(id,opticalRdStatus);
        return success(true);
    }

    @PutMapping("/update-mechanical-rd-status")
    @Operation(summary = "更新销售机会机械研发状态")
//    @PreAuthorize("@ss.hasPermission('erp:sale-opportunity:update')")
    public CommonResult<Boolean> updateSaleOpportunityMechanicalRdStatus(@Valid Long id,Integer mechanicalRdStatus) {
        saleOpportunityService.updateSaleOpportunityMechanicalRdStatus(id,mechanicalRdStatus);
        return success(true);
    }

    @PutMapping("/grab")
    @Operation(summary = "抢单销售机会项目")
    public CommonResult<SaleOpportunityRdStageDO> grabSaleOpportunity(@Valid Long id, Integer rdType) {
        SaleOpportunityRdStageDO rdStageDO = saleOpportunityService.grabSaleOpportunity(id,rdType);
        return success(rdStageDO);
    }

    @PutMapping("/cancel-grab")
    @Operation(summary = "抢单销售机会项目")
    public CommonResult<SaleOpportunityRdStageDO> cancelGrabSaleOpportunity(@Valid Long rdStageId) {
        SaleOpportunityRdStageDO rdStageDO = saleOpportunityService.cancelGrabSaleOpportunity(rdStageId);
        return success(rdStageDO);
    }

    @PutMapping("/terminate")
    @Operation(summary = "终止销售机会项目")
    public CommonResult<SaleOpportunityRespVO> terminateSaleOpportunity(@Valid Long id, String terminationReason) {
        SaleOpportunityDO saleOpportunityDO = saleOpportunityService.terminateSaleOpportunity(id, terminationReason);
        return success(BeanUtils.toBean(saleOpportunityDO, SaleOpportunityRespVO.class));
    }

    @PutMapping("/cancel-terminate")
    @Operation(summary = "终止销售机会项目")
    public CommonResult<SaleOpportunityRespVO> cancelTerminateSaleOpportunity(@Valid Long id) {
        SaleOpportunityDO saleOpportunityDO = saleOpportunityService.cancelTerminateSaleOpportunity(id);
        return success(BeanUtils.toBean(saleOpportunityDO, SaleOpportunityRespVO.class));
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除销售机会")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('erp:sale-opportunity:delete')")
    public CommonResult<Boolean> deleteSaleOpportunity(@RequestParam("id") Long id) {
        saleOpportunityService.deleteSaleOpportunity(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得销售机会")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('erp:sale-opportunity:query')")
    public CommonResult<SaleOpportunityRespVO> getSaleOpportunity(@RequestParam("id") Long id) {
        SaleOpportunityRespVO respVO = saleOpportunityService.getSaleOpportunityByCustom(id);
        return success(respVO);
    }

    @GetMapping("/page")
    @Operation(summary = "获得销售机会分页")
    @PreAuthorize("@ss.hasPermission('erp:sale-opportunity:query')")
    public CommonResult<PageResult<SaleOpportunityRespVO>> getSaleOpportunityPage(@Valid SaleOpportunityPageReqVO pageReqVO) {
        PageResult<SaleOpportunityDO> pageResult = saleOpportunityService.getSaleOpportunityPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, SaleOpportunityRespVO.class));
    }

    @GetMapping("/page-custom")
    @Operation(summary = "获得销售机会分页")
    @PreAuthorize("@ss.hasPermission('erp:sale-opportunity:query')")
    public CommonResult<PageResult<SaleOpportunityRespVO>> getSaleOpportunityPageByCustom(@Valid SaleOpportunityPageReqVO pageReqVO) {
        PageResult<SaleOpportunityRespVO> pageResult = saleOpportunityService.getSaleOpportunityPageByCustom(pageReqVO);
        return success(pageResult);
    }

    @GetMapping("/statistics")
    @Operation(summary = "获取大屏统计数据")
    @PreAuthorize("@ss.hasPermission('erp:sale-opportunity:query')")
    public CommonResult<List<SaleOpportunityRespVO>> getSaleOpportunityStatisticsData() {
        List<SaleOpportunityDO> list = saleOpportunityService.getSaleOpportunityStatisticsData();
        return success(BeanUtils.toBean(list, SaleOpportunityRespVO.class));
    }

    @GetMapping("/statistics-data")
    @Operation(summary = "获取大屏统计数据")
    @PreAuthorize("@ss.hasPermission('erp:sale-opportunity:query')")
    public CommonResult<List<SaleOpportunityStatisticsDataVO>> getSaleOpportunityStatisticsDataVOList() {
        List<SaleOpportunityStatisticsDataVO> list = saleOpportunityService.getSaleOpportunityStatisticsDataVOList();
        return success(list);
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出销售机会 Excel")
    @PreAuthorize("@ss.hasPermission('erp:sale-opportunity:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportSaleOpportunityExcel(@Valid SaleOpportunityPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
//        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
//        List<SaleOpportunityDO> list = saleOpportunityService.getSaleOpportunityPage(pageReqVO).getList();
        pageReqVO.setPageSize(100000000);
        List<SaleOpportunityRespVO> respVOS = saleOpportunityService.getSaleOpportunityPageByCustom(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "销售机会.xls", "数据", SaleOpportunityExcelRespVO.class
                , BeanUtils.toBean(respVOS, SaleOpportunityExcelRespVO.class));
    }

    @GetMapping ("/sync-to-plm")
    @Operation(summary = "同步到PLM")
    public CommonResult<Boolean> syncToPlm(@RequestParam("id") Long id){
        Boolean res = saleOpportunityService.syncToPlm(id);
        return success(res);
    }

    @GetMapping ("/sync-plm-compensation")
    @Operation(summary = "同步失败补偿")
    public CommonResult<Boolean> syncPlmCompensation(){
        saleOpportunityService.compensationSyncToPlmFailProjects();
        return success(true);
    }

    @GetMapping("/sync-plm-not-process")
    @Operation(summary = "同步一次未处理的数据")
    public CommonResult<Boolean> syncNotProcessProjects(){
        saleOpportunityService.syncNotProcessProjects();
        return success(true);
    }

}