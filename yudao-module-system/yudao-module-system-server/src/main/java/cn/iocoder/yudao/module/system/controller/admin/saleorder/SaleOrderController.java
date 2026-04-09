package cn.iocoder.yudao.module.system.controller.admin.saleorder;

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

import cn.iocoder.yudao.module.system.controller.admin.saleorder.vo.*;
import cn.iocoder.yudao.module.system.dal.dataobject.saleorder.SaleOrderDO;
import cn.iocoder.yudao.module.system.service.saleorder.SaleOrderService;

@Tag(name = "管理后台 - 销售订单主")
@RestController
@RequestMapping("/system/sale-order")
@Validated
public class SaleOrderController {

    @Resource
    private SaleOrderService saleOrderService;

    @PostMapping("/create")
    @Operation(summary = "创建销售订单主")
    @PreAuthorize("@ss.hasPermission('system:sale-order:create')")
    public CommonResult<Integer> createSaleOrder(@Valid @RequestBody SaleOrderSaveReqVO createReqVO) {
        return success(saleOrderService.createSaleOrder(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新销售订单主")
    @PreAuthorize("@ss.hasPermission('system:sale-order:update')")
    public CommonResult<Boolean> updateSaleOrder(@Valid @RequestBody SaleOrderSaveReqVO updateReqVO) {
        saleOrderService.updateSaleOrder(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除销售订单主")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('system:sale-order:delete')")
    public CommonResult<Boolean> deleteSaleOrder(@RequestParam("id") Integer id) {
        saleOrderService.deleteSaleOrder(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得销售订单主")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('system:sale-order:query')")
    public CommonResult<SaleOrderRespVO> getSaleOrder(@RequestParam("id") Integer id) {
        SaleOrderDO saleOrder = saleOrderService.getSaleOrder(id);
        return success(BeanUtils.toBean(saleOrder, SaleOrderRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得销售订单主分页")
    @PreAuthorize("@ss.hasPermission('system:sale-order:query')")
    public CommonResult<PageResult<SaleOrderRespVO>> getSaleOrderPage(@Valid SaleOrderPageReqVO pageReqVO) {
        PageResult<SaleOrderDO> pageResult = saleOrderService.getSaleOrderPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, SaleOrderRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出销售订单主 Excel")
    @PreAuthorize("@ss.hasPermission('system:sale-order:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportSaleOrderExcel(@Valid SaleOrderPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<SaleOrderDO> list = saleOrderService.getSaleOrderPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "销售订单主.xls", "数据", SaleOrderRespVO.class,
                        BeanUtils.toBean(list, SaleOrderRespVO.class));
    }

    @PostMapping("/calculate")
    @Operation(summary = "导出销售订单主 Excel")
    @PreAuthorize("@ss.hasPermission('system:sale-order:calculate')")
    @ApiAccessLog(operateType = OTHER)
    public CommonResult<Boolean> calculateSaleOrder(@RequestParam String type,@RequestBody List<String> serialNo){
        saleOrderService.calculateSaleOrder(type, serialNo);
        return success(true);
    }

}