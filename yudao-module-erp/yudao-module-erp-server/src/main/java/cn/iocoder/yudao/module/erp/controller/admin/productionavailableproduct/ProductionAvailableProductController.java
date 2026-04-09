package cn.iocoder.yudao.module.erp.controller.admin.productionavailableproduct;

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

import cn.iocoder.yudao.module.erp.controller.admin.productionavailableproduct.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.productionavailableproduct.ProductionAvailableProductDO;
import cn.iocoder.yudao.module.erp.service.productionavailableproduct.ProductionAvailableProductService;

@Tag(name = "管理后台 - 生产线可生产产品")
@RestController
@RequestMapping("/erp/production-available-product")
@Validated
public class ProductionAvailableProductController {

    @Resource
    private ProductionAvailableProductService productionAvailableProductService;

    @PostMapping("/create")
    @Operation(summary = "创建生产线可生产产品")
    @PreAuthorize("@ss.hasPermission('erp:production-available-product:create')")
    public CommonResult<Long> createProductionAvailableProduct(@Valid @RequestBody ProductionAvailableProductSaveReqVO createReqVO) {
        return success(productionAvailableProductService.createProductionAvailableProduct(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新生产线可生产产品")
    @PreAuthorize("@ss.hasPermission('erp:production-available-product:update')")
    public CommonResult<Boolean> updateProductionAvailableProduct(@Valid @RequestBody ProductionAvailableProductSaveReqVO updateReqVO) {
        productionAvailableProductService.updateProductionAvailableProduct(updateReqVO);
        return success(true);
    }

    @PutMapping("/update-status")
    @Operation(summary = "更新车间管理状态")
    @PreAuthorize("@ss.hasPermission('erp:production-available-product:update')")
    public CommonResult<Boolean> updateProduceLineStatus(@Valid @RequestParam("id") Long id,@RequestParam("status") Integer status ) {
        productionAvailableProductService.updateStatus(id,status);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除生产线可生产产品")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('erp:production-available-product:delete')")
    public CommonResult<Boolean> deleteProductionAvailableProduct(@RequestParam("id") Long id) {
        productionAvailableProductService.deleteProductionAvailableProduct(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得生产线可生产产品")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('erp:production-available-product:query')")
    public CommonResult<ProductionAvailableProductRespVO> getProductionAvailableProduct(@RequestParam("id") Long id) {
        ProductionAvailableProductDO productionAvailableProduct = productionAvailableProductService.getProductionAvailableProduct(id);
        return success(BeanUtils.toBean(productionAvailableProduct, ProductionAvailableProductRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得生产线可生产产品分页")
    @PreAuthorize("@ss.hasPermission('erp:production-available-product:query')")
    public CommonResult<PageResult<ProductionAvailableProductRespVO>> getProductionAvailableProductPage(@Valid ProductionAvailableProductPageReqVO pageReqVO) {
        PageResult<ProductionAvailableProductDO> pageResult = productionAvailableProductService.getProductionAvailableProductPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ProductionAvailableProductRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出生产线可生产产品 Excel")
    @PreAuthorize("@ss.hasPermission('erp:production-available-product:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportProductionAvailableProductExcel(@Valid ProductionAvailableProductPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ProductionAvailableProductDO> list = productionAvailableProductService.getProductionAvailableProductPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "生产线可生产产品.xls", "数据", ProductionAvailableProductRespVO.class,
                        BeanUtils.toBean(list, ProductionAvailableProductRespVO.class));
    }

}