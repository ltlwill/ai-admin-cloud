package cn.iocoder.yudao.module.erp.controller.admin.saleopportunitylevel;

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

import cn.iocoder.yudao.module.erp.controller.admin.saleopportunitylevel.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.saleopportunitylevel.SaleOpportunityLevelDO;
import cn.iocoder.yudao.module.erp.service.saleopportunitylevel.SaleOpportunityLevelService;

@Tag(name = "管理后台 - 项目等级")
@RestController
@RequestMapping("/erp/sale-opportunity-level")
@Validated
public class SaleOpportunityLevelController {

    @Resource
    private SaleOpportunityLevelService saleOpportunityLevelService;

    @PutMapping("/update-status")
    @Operation(summary = "更新项目等级状态")
    @PreAuthorize("@ss.hasPermission('erp:sale-opportunity-level:update')")
    public CommonResult<Boolean> updateSaleOpportunityLevelStatus(@Valid @RequestParam("id") Integer id,@RequestParam("status") Integer status ) {
        saleOpportunityLevelService.updateSaleOpportunityLevelStatus(id,status);
        return success(true);
    }

    @PostMapping("/create")
    @Operation(summary = "创建项目等级")
    @PreAuthorize("@ss.hasPermission('erp:sale-opportunity-level:create')")
    public CommonResult<Integer> createSaleOpportunityLevel(@Valid @RequestBody SaleOpportunityLevelSaveReqVO createReqVO) {
        return success(saleOpportunityLevelService.createSaleOpportunityLevel(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新项目等级")
    @PreAuthorize("@ss.hasPermission('erp:sale-opportunity-level:update')")
    public CommonResult<Boolean> updateSaleOpportunityLevel(@Valid @RequestBody SaleOpportunityLevelSaveReqVO updateReqVO) {
        saleOpportunityLevelService.updateSaleOpportunityLevel(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除项目等级")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('erp:sale-opportunity-level:delete')")
    public CommonResult<Boolean> deleteSaleOpportunityLevel(@RequestParam("id") Integer id) {
        saleOpportunityLevelService.deleteSaleOpportunityLevel(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得项目等级")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('erp:sale-opportunity-level:query')")
    public CommonResult<SaleOpportunityLevelRespVO> getSaleOpportunityLevel(@RequestParam("id") Integer id) {
        SaleOpportunityLevelDO saleOpportunityLevel = saleOpportunityLevelService.getSaleOpportunityLevel(id);
        return success(BeanUtils.toBean(saleOpportunityLevel, SaleOpportunityLevelRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得项目等级分页")
    @PreAuthorize("@ss.hasPermission('erp:sale-opportunity-level:query')")
    public CommonResult<PageResult<SaleOpportunityLevelRespVO>> getSaleOpportunityLevelPage(@Valid SaleOpportunityLevelPageReqVO pageReqVO) {
        PageResult<SaleOpportunityLevelDO> pageResult = saleOpportunityLevelService.getSaleOpportunityLevelPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, SaleOpportunityLevelRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出项目等级 Excel")
    @PreAuthorize("@ss.hasPermission('erp:sale-opportunity-level:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportSaleOpportunityLevelExcel(@Valid SaleOpportunityLevelPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<SaleOpportunityLevelDO> list = saleOpportunityLevelService.getSaleOpportunityLevelPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "项目等级.xls", "数据", SaleOpportunityLevelRespVO.class,
                        BeanUtils.toBean(list, SaleOpportunityLevelRespVO.class));
    }
}