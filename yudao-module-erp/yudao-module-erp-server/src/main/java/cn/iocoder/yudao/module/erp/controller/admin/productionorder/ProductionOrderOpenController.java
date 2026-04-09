package cn.iocoder.yudao.module.erp.controller.admin.productionorder;

import cn.iocoder.yudao.framework.common.pojo.OpenApiConstant;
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

import cn.iocoder.yudao.module.erp.controller.admin.productionorder.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.productionorder.ProductionOrderDO;
import cn.iocoder.yudao.module.erp.service.productionorder.ProductionOrderService;

@Tag(name = "管理后台 - 生产列")
@RestController
@RequestMapping(OpenApiConstant.OPEN_API_PREFIX + "/erp/production-order")
@Validated
public class ProductionOrderOpenController {

    @Resource
    private ProductionOrderService productionOrderService;

    @PostMapping("/create")
    @Operation(summary = "创建生产列")
    @PreAuthorize("@ss.hasPermission('erp:production-order:create')")
    public CommonResult<Integer> createProductionOrder(@Valid @RequestBody ProductionOrderSaveReqVO createReqVO) {
        return success(productionOrderService.createProductionOrder(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新生产列")
    @PreAuthorize("@ss.hasPermission('erp:production-order:update')")
    public CommonResult<Boolean> updateProductionOrder(@Valid @RequestBody ProductionOrderSaveReqVO updateReqVO) {
        productionOrderService.updateProductionOrder(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除生产列")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('erp:production-order:delete')")
    public CommonResult<Boolean> deleteProductionOrder(@RequestParam("id") Integer id) {
        productionOrderService.deleteProductionOrder(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得生产列")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('erp:production-order:query')")
    public CommonResult<ProductionOrderRespVO> getProductionOrder(@RequestParam("id") Integer id) {
        ProductionOrderDO productionOrder = productionOrderService.getProductionOrder(id);
        return success(BeanUtils.toBean(productionOrder, ProductionOrderRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得生产列分页")
    @PreAuthorize("@ss.hasPermission('erp:production-order:query')")
    public CommonResult<PageResult<ProductionOrderRespVO>> getProductionOrderPage(@Valid ProductionOrderPageReqVO pageReqVO) {
        PageResult<ProductionOrderDO> pageResult = productionOrderService.getProductionOrderPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ProductionOrderRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出生产列 Excel")
    @PreAuthorize("@ss.hasPermission('erp:production-order:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportProductionOrderExcel(@Valid ProductionOrderPageReqVO pageReqVO,
                                           HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ProductionOrderDO> list = productionOrderService.getProductionOrderPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "生产列.xls", "数据", ProductionOrderRespVO.class,
                BeanUtils.toBean(list, ProductionOrderRespVO.class));
    }

}