package cn.iocoder.yudao.module.erp.controller.admin.saleopportunitybomrdscore;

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

import cn.iocoder.yudao.module.erp.controller.admin.saleopportunitybomrdscore.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.saleopportunitybomrdscore.SaleOpportunityBomRdScoreDO;
import cn.iocoder.yudao.module.erp.service.saleopportunitybomrdscore.SaleOpportunityBomRdScoreService;

@Tag(name = "管理后台 - 销售机会项目BOM研发积分")
@RestController
@RequestMapping("/erp/sale-opportunity-bom-rd-score")
@Validated
public class SaleOpportunityBomRdScoreController {

    @Resource
    private SaleOpportunityBomRdScoreService saleOpportunityBomRdScoreService;

    @PostMapping("/create")
    @Operation(summary = "创建销售机会项目BOM研发积分")
    @PreAuthorize("@ss.hasPermission('erp:sale-opportunity-bom-rd-score:create')")
    public CommonResult<Long> createSaleOpportunityBomRdScore(@Valid @RequestBody SaleOpportunityBomRdScoreSaveReqVO createReqVO) {
        return success(saleOpportunityBomRdScoreService.createSaleOpportunityBomRdScore(createReqVO));
    }

    @PostMapping("/create-or-update")
    @Operation(summary = "创建销售机会项目BOM研发积分")
//    @PreAuthorize("@ss.hasPermission('erp:sale-opportunity-bom-rd-score:create')")
    public CommonResult<SaleOpportunityBomRdScoreRespVO> createOrUpdateSaleOpportunityBomRdScore(@Valid @RequestBody SaleOpportunityBomRdScoreSaveReqVO createReqVO) {
        SaleOpportunityBomRdScoreDO scoreDO = saleOpportunityBomRdScoreService.createOrUpdateSaleOpportunityBomRdScore(createReqVO);
        return success(BeanUtils.toBean(scoreDO, SaleOpportunityBomRdScoreRespVO.class));
    }

    @PutMapping("/update")
    @Operation(summary = "更新销售机会项目BOM研发积分")
    @PreAuthorize("@ss.hasPermission('erp:sale-opportunity-bom-rd-score:update')")
    public CommonResult<Boolean> updateSaleOpportunityBomRdScore(@Valid @RequestBody SaleOpportunityBomRdScoreSaveReqVO updateReqVO) {
        saleOpportunityBomRdScoreService.updateSaleOpportunityBomRdScore(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除销售机会项目BOM研发积分")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('erp:sale-opportunity-bom-rd-score:delete')")
    public CommonResult<Boolean> deleteSaleOpportunityBomRdScore(@RequestParam("id") Long id) {
        saleOpportunityBomRdScoreService.deleteSaleOpportunityBomRdScore(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得销售机会项目BOM研发积分")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('erp:sale-opportunity-bom-rd-score:query')")
    public CommonResult<SaleOpportunityBomRdScoreRespVO> getSaleOpportunityBomRdScore(@RequestParam("id") Long id) {
        SaleOpportunityBomRdScoreDO saleOpportunityBomRdScore = saleOpportunityBomRdScoreService.getSaleOpportunityBomRdScore(id);
        return success(BeanUtils.toBean(saleOpportunityBomRdScore, SaleOpportunityBomRdScoreRespVO.class));
    }

    @GetMapping("/get-by-custom")
    @Operation(summary = "获得销售机会项目BOM研发积分")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
//    @PreAuthorize("@ss.hasPermission('erp:sale-opportunity-bom-rd-score:query')")
    public CommonResult<SaleOpportunityBomRdScoreRespVO> getSaleOpportunityBomRdScoreByUserIdAndFullMonth(@RequestParam("userId") String userId,@RequestParam("fullMonth") String fullMonth) {
        SaleOpportunityBomRdScoreDO saleOpportunityBomRdScore = saleOpportunityBomRdScoreService.getSaleOpportunityBomRdScoreByUserIdAndFullMonth(userId,fullMonth);
        return success(BeanUtils.toBean(saleOpportunityBomRdScore, SaleOpportunityBomRdScoreRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得销售机会项目BOM研发积分分页")
    @PreAuthorize("@ss.hasPermission('erp:sale-opportunity-bom-rd-score:query')")
    public CommonResult<PageResult<SaleOpportunityBomRdScoreRespVO>> getSaleOpportunityBomRdScorePage(@Valid SaleOpportunityBomRdScorePageReqVO pageReqVO) {
        PageResult<SaleOpportunityBomRdScoreDO> pageResult = saleOpportunityBomRdScoreService.getSaleOpportunityBomRdScorePage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, SaleOpportunityBomRdScoreRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出销售机会项目BOM研发积分 Excel")
    @PreAuthorize("@ss.hasPermission('erp:sale-opportunity-bom-rd-score:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportSaleOpportunityBomRdScoreExcel(@Valid SaleOpportunityBomRdScorePageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<SaleOpportunityBomRdScoreDO> list = saleOpportunityBomRdScoreService.getSaleOpportunityBomRdScorePage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "销售机会项目BOM研发积分.xls", "数据", SaleOpportunityBomRdScoreRespVO.class,
                        BeanUtils.toBean(list, SaleOpportunityBomRdScoreRespVO.class));
    }

}