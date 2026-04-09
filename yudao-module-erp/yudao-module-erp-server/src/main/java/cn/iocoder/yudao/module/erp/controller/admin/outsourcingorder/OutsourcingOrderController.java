package cn.iocoder.yudao.module.erp.controller.admin.outsourcingorder;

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

import cn.iocoder.yudao.module.erp.controller.admin.outsourcingorder.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.outsourcingorder.OutsourcingOrderDO;
import cn.iocoder.yudao.module.erp.service.outsourcingorder.OutsourcingOrderService;

@Tag(name = "管理后台 - 委外订单")
@RestController
@RequestMapping(OpenApiConstant.OPEN_API_PREFIX + "/erp/outsourcing-order")
@Validated
public class OutsourcingOrderController {

    @Resource
    private OutsourcingOrderService outsourcingOrderService;

    @PostMapping("/create")
    @Operation(summary = "创建委外订单")
    @PreAuthorize("@ss.hasPermission('erp:outsourcing-order:create')")
    public CommonResult<Integer> createOutsourcingOrder(@Valid @RequestBody OutsourcingOrderSaveReqVO createReqVO) {
        return success(outsourcingOrderService.createOutsourcingOrder(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新委外订单")
    @PreAuthorize("@ss.hasPermission('erp:outsourcing-order:update')")
    public CommonResult<Boolean> updateOutsourcingOrder(@Valid @RequestBody OutsourcingOrderSaveReqVO updateReqVO) {
        outsourcingOrderService.updateOutsourcingOrder(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除委外订单")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('erp:outsourcing-order:delete')")
    public CommonResult<Boolean> deleteOutsourcingOrder(@RequestParam("id") Integer id) {
        outsourcingOrderService.deleteOutsourcingOrder(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得委外订单")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('erp:outsourcing-order:query')")
    public CommonResult<OutsourcingOrderRespVO> getOutsourcingOrder(@RequestParam("id") Integer id) {
        OutsourcingOrderDO outsourcingOrder = outsourcingOrderService.getOutsourcingOrder(id);
        return success(BeanUtils.toBean(outsourcingOrder, OutsourcingOrderRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得委外订单分页")
    @PreAuthorize("@ss.hasPermission('erp:outsourcing-order:query')")
    public CommonResult<PageResult<OutsourcingOrderRespVO>> getOutsourcingOrderPage(@Valid OutsourcingOrderPageReqVO pageReqVO) {
        PageResult<OutsourcingOrderDO> pageResult = outsourcingOrderService.getOutsourcingOrderPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, OutsourcingOrderRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出委外订单 Excel")
    @PreAuthorize("@ss.hasPermission('erp:outsourcing-order:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportOutsourcingOrderExcel(@Valid OutsourcingOrderPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<OutsourcingOrderDO> list = outsourcingOrderService.getOutsourcingOrderPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "委外订单.xls", "数据", OutsourcingOrderRespVO.class,
                        BeanUtils.toBean(list, OutsourcingOrderRespVO.class));
    }

}