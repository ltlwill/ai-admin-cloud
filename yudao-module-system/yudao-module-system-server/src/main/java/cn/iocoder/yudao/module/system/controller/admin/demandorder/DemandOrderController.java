package cn.iocoder.yudao.module.system.controller.admin.demandorder;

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

import cn.iocoder.yudao.module.system.controller.admin.demandorder.vo.*;
import cn.iocoder.yudao.module.system.dal.dataobject.demandorder.DemandOrderDO;
import cn.iocoder.yudao.module.system.service.demandorder.DemandOrderService;

@Tag(name = "管理后台 - 需求订单")
@RestController
@RequestMapping("/system/demand-order")
@Validated
public class DemandOrderController {

    @Resource
    private DemandOrderService demandOrderService;

    @PostMapping("/create")
    @Operation(summary = "创建需求订单")
    @PreAuthorize("@ss.hasPermission('system:demand-order:create')")
    public CommonResult<Long> createDemandOrder(@Valid @RequestBody DemandOrderSaveReqVO createReqVO) {
        return success(demandOrderService.createDemandOrder(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新需求订单")
    @PreAuthorize("@ss.hasPermission('system:demand-order:update')")
    public CommonResult<Boolean> updateDemandOrder(@Valid @RequestBody DemandOrderSaveReqVO updateReqVO) {
        demandOrderService.updateDemandOrder(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除需求订单")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('system:demand-order:delete')")
    public CommonResult<Boolean> deleteDemandOrder(@RequestParam("id") Long id) {
        demandOrderService.deleteDemandOrder(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得需求订单")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('system:demand-order:query')")
    public CommonResult<DemandOrderRespVO> getDemandOrder(@RequestParam("id") Long id) {
        DemandOrderDO demandOrder = demandOrderService.getDemandOrder(id);
        return success(BeanUtils.toBean(demandOrder, DemandOrderRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得需求订单分页")
    @PreAuthorize("@ss.hasPermission('system:demand-order:query')")
    public CommonResult<PageResult<DemandOrderRespVO>> getDemandOrderPage(@Valid DemandOrderPageReqVO pageReqVO) {
        PageResult<DemandOrderDO> pageResult = demandOrderService.getDemandOrderPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, DemandOrderRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出需求订单 Excel")
    @PreAuthorize("@ss.hasPermission('system:demand-order:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportDemandOrderExcel(@Valid DemandOrderPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<DemandOrderDO> list = demandOrderService.getDemandOrderPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "需求订单.xls", "数据", DemandOrderRespVO.class,
                        BeanUtils.toBean(list, DemandOrderRespVO.class));
    }

}