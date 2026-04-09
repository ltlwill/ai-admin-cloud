package cn.iocoder.yudao.module.erp.controller.admin.schedule;

import cn.iocoder.yudao.module.erp.controller.admin.productionplanorder.vo.ProductionPlanOrderPruductVO;
import cn.iocoder.yudao.module.erp.service.productionplanorder.ProductionPlanOrderService;
import org.springframework.transaction.annotation.Transactional;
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
import java.util.stream.Collectors;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import static cn.iocoder.yudao.framework.apilog.core.enums.OperateTypeEnum.*;

import cn.iocoder.yudao.module.erp.controller.admin.schedule.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.schedule.ErpScheduleOrderDO;
import cn.iocoder.yudao.module.erp.service.schedule.ErpScheduleOrderService;

@Tag(name = "管理后台 - ERP排产计划")
@RestController
@RequestMapping("/erp/schedule-order")
@Validated
public class ErpScheduleOrderController {

    @Resource
    private ErpScheduleOrderService scheduleOrderService;

    @Resource
    ProductionPlanOrderService productionPlanOrderService;

    @PostMapping("/create")
    @Operation(summary = "创建ERP排产计划")
    @PreAuthorize("@ss.hasPermission('erp:schedule-order:create')")
    public CommonResult<Integer> createScheduleOrder(@Valid @RequestBody ErpScheduleOrderSaveReqVO createReqVO) {
        return success(scheduleOrderService.createScheduleOrder(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新ERP排产计划")
    @PreAuthorize("@ss.hasPermission('erp:schedule-order:update')")
    public CommonResult<Boolean> updateScheduleOrder(@Valid @RequestBody ErpScheduleOrderSaveReqVO updateReqVO) {
        scheduleOrderService.updateScheduleOrder(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除ERP排产计划")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('erp:schedule-order:delete')")
    public CommonResult<Boolean> deleteScheduleOrder(@RequestParam("id") Integer id) {
        scheduleOrderService.deleteScheduleOrder(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得ERP排产计划")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('erp:schedule-order:query')")
    public CommonResult<ErpScheduleOrderRespVO> getScheduleOrder(@RequestParam("id") Integer id) {
        ErpScheduleOrderDO scheduleOrder = scheduleOrderService.getScheduleOrder(id);
        return success(BeanUtils.toBean(scheduleOrder, ErpScheduleOrderRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得ERP排产计划分页")
    @PreAuthorize("@ss.hasPermission('erp:schedule-order:query')")
    public CommonResult<PageResult<ErpScheduleOrderRespVO>> getScheduleOrderPage(@Valid ErpScheduleOrderPageReqVO pageReqVO) {
        PageResult<ErpScheduleOrderDO> pageResult = scheduleOrderService.getScheduleOrderPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ErpScheduleOrderRespVO.class));
    }

    @GetMapping(value = {"/list-all-simple", "/simple-list"})
    @Operation(summary = "获得ERP排产计划分页")
    @PreAuthorize("@ss.hasPermission('erp:schedule-order:query')")
    public CommonResult<List<ErpScheduleOrderRespVO>> getSimpleScheduleOrderList(@Valid ErpScheduleOrderPageReqVO pageReqVO) {
        List<ErpScheduleOrderDO> pageResult = scheduleOrderService.getScheduleOrderList(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ErpScheduleOrderRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出ERP排产计划 Excel")
    @PreAuthorize("@ss.hasPermission('erp:schedule-order:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportScheduleOrderExcel(@Valid ErpScheduleOrderPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ErpScheduleOrderDO> list = scheduleOrderService.getScheduleOrderPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "ERP排产计划.xls", "数据", ErpScheduleOrderRespVO.class,
                        BeanUtils.toBean(list, ErpScheduleOrderRespVO.class));
    }


    @PostMapping("/doSchedulingPd")
    @Operation(summary = "生产排产")
    @Transactional
    public CommonResult<List<ErpScheduleOrderDO>> doSchedulingPd() {

        List<ProductionPlanOrderPruductVO> saleOrderMaterialVOs = productionPlanOrderService.qyProductionPlanOrderPruductList(null);

        List<ErpScheduleOrderDO> erpScheduleOrderDOs = scheduleOrderService.doSchedulingPd(saleOrderMaterialVOs);
        scheduleOrderService.insertBatchScheduleOrder(erpScheduleOrderDOs);

        List<Long> idList = saleOrderMaterialVOs.stream()
                .map(ProductionPlanOrderPruductVO::getId)
                .collect(Collectors.toList());
        productionPlanOrderService.updateBatchOrderStatus(idList, 1);

        return success(erpScheduleOrderDOs);
    }



}