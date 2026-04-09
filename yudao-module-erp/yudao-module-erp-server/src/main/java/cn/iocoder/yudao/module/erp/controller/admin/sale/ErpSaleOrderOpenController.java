package cn.iocoder.yudao.module.erp.controller.admin.sale;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.OpenApiConstant;

import cn.iocoder.yudao.module.erp.controller.admin.sale.dto.order.ErpSaleOrderDTO;

import cn.iocoder.yudao.module.erp.service.sale.ErpSaleOrderService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;

import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - ERP 销售订单开放接口")
@RestController
@RequestMapping(OpenApiConstant.OPEN_API_PREFIX + "/erp/sale-order")
@Validated
public class ErpSaleOrderOpenController {

    @Resource
    private ErpSaleOrderService saleOrderService;

    @PostMapping("/create")
    @Operation(summary = "创建ERP 销售订单")
    public CommonResult<Boolean> createSaleOrder(@Valid @RequestBody List<ErpSaleOrderDTO> list) {
//        saleOrderService.createSaleOrders(list);
        saleOrderService.createOrUpdateSaleOrder(list);
        return success(true);
    }

    @PostMapping("/update")
    @Operation(summary = "更新ERP 销售订单")
    public CommonResult<Boolean> updateSaleOrder(@Valid @RequestBody List<ErpSaleOrderDTO> list) {
//        saleOrderService.updateSaleOrders(list);
        saleOrderService.createOrUpdateSaleOrder(list);
        return success(true);
    }

    @PostMapping("/delete")
    @Operation(summary = "删除ERP 销售订单")
    @Parameter(name = "noList", description = "编号", required = true)
    public CommonResult<Boolean> deleteSaleOrder(@RequestBody List<String> noList) {
        saleOrderService.deleteByNoList(noList);
        return success(true);
    }

}