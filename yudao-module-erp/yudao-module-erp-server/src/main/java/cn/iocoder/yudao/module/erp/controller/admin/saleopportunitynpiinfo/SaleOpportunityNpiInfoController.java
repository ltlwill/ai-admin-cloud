package cn.iocoder.yudao.module.erp.controller.admin.saleopportunitynpiinfo;

import cn.iocoder.yudao.module.erp.config.QyWeiXinNoticeProperties;
import cn.iocoder.yudao.module.erp.controller.admin.saleopportunity.vo.SaleOpportunityStatisticsDataVO;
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

import cn.iocoder.yudao.module.erp.controller.admin.saleopportunitynpiinfo.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.saleopportunitynpiinfo.SaleOpportunityNpiInfoDO;
import cn.iocoder.yudao.module.erp.service.saleopportunitynpiinfo.SaleOpportunityNpiInfoService;

@Tag(name = "管理后台 - 销售机会项目NPI研发信息")
@RestController
@RequestMapping("/erp/sale-opportunity-npi-info")
@Validated
public class SaleOpportunityNpiInfoController {

    @Resource
    private SaleOpportunityNpiInfoService saleOpportunityNpiInfoService;

    @PostMapping("/create")
    @Operation(summary = "创建销售机会项目NPI研发信息")
    @PreAuthorize("@ss.hasPermission('erp:sale-opportunity-npi-info:create')")
    public CommonResult<Long> createSaleOpportunityNpiInfo(@Valid @RequestBody SaleOpportunityNpiInfoSaveReqVO createReqVO) {
        return success(saleOpportunityNpiInfoService.createSaleOpportunityNpiInfo(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新销售机会项目NPI研发信息")
    @PreAuthorize("@ss.hasPermission('erp:sale-opportunity-npi-info:update')")
    public CommonResult<Boolean> updateSaleOpportunityNpiInfo(@Valid @RequestBody SaleOpportunityNpiInfoSaveReqVO updateReqVO) {
        saleOpportunityNpiInfoService.updateSaleOpportunityNpiInfo(updateReqVO);
        return success(true);
    }

    @PutMapping("/publish")
    @Operation(summary = "发布销售机会项目NPI研发信息")
//    @PreAuthorize("@ss.hasPermission('erp:sale-opportunity-npi-info:update')")
    public CommonResult<SaleOpportunityNpiInfoRespVO> publishSaleOpportunityNpiInfo(@Valid Long opportunityId
            , String publishDesc, String npiProjectLevel) {
        SaleOpportunityNpiInfoDO npiInfoDO = saleOpportunityNpiInfoService.publishSaleOpportunityNpiInfo(opportunityId, publishDesc, npiProjectLevel);
        return success(BeanUtils.toBean(npiInfoDO, SaleOpportunityNpiInfoRespVO.class));
    }

    @PutMapping("/cancel-publish")
    @Operation(summary = "取消发布销售机会项目NPI研发信息")
//    @PreAuthorize("@ss.hasPermission('erp:sale-opportunity-npi-info:update')")
    public CommonResult<SaleOpportunityNpiInfoRespVO> cancelPublishSaleOpportunityNpiInfo(@Valid Long id) {
        SaleOpportunityNpiInfoDO npiInfoDO = saleOpportunityNpiInfoService.cancelPublishSaleOpportunityNpiInfo(id);
        return success(BeanUtils.toBean(npiInfoDO, SaleOpportunityNpiInfoRespVO.class));
    }

    @PutMapping("/grab")
    @Operation(summary = "抢单销售机会项目NPI研发信息")
//    @PreAuthorize("@ss.hasPermission('erp:sale-opportunity-npi-info:update')")
    public CommonResult<SaleOpportunityNpiInfoRespVO> grabSaleOpportunityNpiInfo(@Valid Long id) {
        SaleOpportunityNpiInfoDO npiInfoDO = saleOpportunityNpiInfoService.grabSaleOpportunityNpiInfo(id);
        return success(BeanUtils.toBean(npiInfoDO, SaleOpportunityNpiInfoRespVO.class));
    }

    @PutMapping("/cancel-grab")
    @Operation(summary = "抢单销售机会项目NPI研发信息")
//    @PreAuthorize("@ss.hasPermission('erp:sale-opportunity-npi-info:update')")
    public CommonResult<SaleOpportunityNpiInfoRespVO> cancelGrabSaleOpportunityNpiInfo(@Valid Long id) {
        SaleOpportunityNpiInfoDO npiInfoDO = saleOpportunityNpiInfoService.cancelGrabSaleOpportunityNpiInfo(id);
        return success(BeanUtils.toBean(npiInfoDO, SaleOpportunityNpiInfoRespVO.class));
    }

    @PutMapping("/start")
    @Operation(summary = "开始销售机会项目NPI研发")
//    @PreAuthorize("@ss.hasPermission('erp:sale-opportunity-npi-info:update')")
    public CommonResult<SaleOpportunityNpiInfoRespVO> startSaleOpportunityNpiRd(@Valid Long id) {
        SaleOpportunityNpiInfoDO npiInfoDO = saleOpportunityNpiInfoService.startSaleOpportunityNpiRd(id);
        return success(BeanUtils.toBean(npiInfoDO, SaleOpportunityNpiInfoRespVO.class));
    }

    @PutMapping("/end")
    @Operation(summary = "结束销售机会项目NPI研发")
//    @PreAuthorize("@ss.hasPermission('erp:sale-opportunity-npi-info:update')")
    public CommonResult<SaleOpportunityNpiInfoRespVO> endSaleOpportunityNpiRd(@Valid Long id, String rdDesc) {
        SaleOpportunityNpiInfoDO npiInfoDO = saleOpportunityNpiInfoService.endSaleOpportunityNpiRd(id, rdDesc);
        return success(BeanUtils.toBean(npiInfoDO, SaleOpportunityNpiInfoRespVO.class));
    }

    @PutMapping("/approve-pub")
    @Operation(summary = "审批销售机会项目NPI下单信息")
//    @PreAuthorize("@ss.hasPermission('erp:sale-opportunity-npi-info:update')")
    public CommonResult<SaleOpportunityNpiInfoRespVO> approveSaleOpportunityNpiPubInfo(@Valid Long id, Long opportunityId
            ,Integer pubApproveStatus, String pubApproveComment) {
        SaleOpportunityNpiInfoDO npiInfoDO = saleOpportunityNpiInfoService.approveSaleOpportunityNpiPubInfo(id, opportunityId
                , pubApproveStatus, pubApproveComment);
        return success(BeanUtils.toBean(npiInfoDO, SaleOpportunityNpiInfoRespVO.class));
    }

    @PutMapping("/approve-rd")
    @Operation(summary = "审批销售机会项目NPI研发信息")
//    @PreAuthorize("@ss.hasPermission('erp:sale-opportunity-npi-info:update')")
    public CommonResult<SaleOpportunityNpiInfoRespVO> approveSaleOpportunityNpiRdInfo(@Valid Long id, Long opportunityId
            ,Integer rdApproveStatus, String rdApproveComment) {
        SaleOpportunityNpiInfoDO npiInfoDO = saleOpportunityNpiInfoService.approveSaleOpportunityNpiRdInfo(id, opportunityId
                , rdApproveStatus, rdApproveComment);
        return success(BeanUtils.toBean(npiInfoDO, SaleOpportunityNpiInfoRespVO.class));
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除销售机会项目NPI研发信息")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('erp:sale-opportunity-npi-info:delete')")
    public CommonResult<Boolean> deleteSaleOpportunityNpiInfo(@RequestParam("id") Long id) {
        saleOpportunityNpiInfoService.deleteSaleOpportunityNpiInfo(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得销售机会项目NPI研发信息")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('erp:sale-opportunity-npi-info:query')")
    public CommonResult<SaleOpportunityNpiInfoRespVO> getSaleOpportunityNpiInfo(@RequestParam("id") Long id) {
        SaleOpportunityNpiInfoDO saleOpportunityNpiInfo = saleOpportunityNpiInfoService.getSaleOpportunityNpiInfo(id);
        return success(BeanUtils.toBean(saleOpportunityNpiInfo, SaleOpportunityNpiInfoRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得销售机会项目NPI研发信息分页")
    @PreAuthorize("@ss.hasPermission('erp:sale-opportunity-npi-info:query')")
    public CommonResult<PageResult<SaleOpportunityNpiInfoRespVO>> getSaleOpportunityNpiInfoPage(@Valid SaleOpportunityNpiInfoPageReqVO pageReqVO) {
        PageResult<SaleOpportunityNpiInfoDO> pageResult = saleOpportunityNpiInfoService.getSaleOpportunityNpiInfoPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, SaleOpportunityNpiInfoRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出销售机会项目NPI研发信息 Excel")
    @PreAuthorize("@ss.hasPermission('erp:sale-opportunity-npi-info:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportSaleOpportunityNpiInfoExcel(@Valid SaleOpportunityNpiInfoPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<SaleOpportunityNpiInfoDO> list = saleOpportunityNpiInfoService.getSaleOpportunityNpiInfoPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "销售机会项目NPI研发信息.xls", "数据", SaleOpportunityNpiInfoRespVO.class,
                        BeanUtils.toBean(list, SaleOpportunityNpiInfoRespVO.class));
    }

    @GetMapping("/statistics")
    @Operation(summary = "获取NPI大屏统计数据")
    public CommonResult<List<SaleOpportunityStatisticsDataVO>> statistics() {
        List<SaleOpportunityStatisticsDataVO> list = saleOpportunityNpiInfoService.statistics();
        return success(list);
    }

}