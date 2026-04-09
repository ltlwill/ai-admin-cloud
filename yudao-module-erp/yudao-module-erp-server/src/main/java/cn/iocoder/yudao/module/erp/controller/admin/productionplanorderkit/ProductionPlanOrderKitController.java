package cn.iocoder.yudao.module.erp.controller.admin.productionplanorderkit;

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

import cn.iocoder.yudao.module.erp.controller.admin.productionplanorderkit.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.productionplanorderkit.ProductionPlanOrderKitDO;
import cn.iocoder.yudao.module.erp.service.productionplanorderkit.ProductionPlanOrderKitService;

@Tag(name = "管理后台 - 生产计划单齐套")
@RestController
@RequestMapping("/erp/production-plan-order-kit")
@Validated
public class ProductionPlanOrderKitController {

    @Resource
    private ProductionPlanOrderKitService productionPlanOrderKitService;

    @PostMapping("/create")
    @Operation(summary = "创建生产计划单齐套")
//    @PreAuthorize("@ss.hasPermission('erp:production-plan-order-kit:create')")
    public CommonResult<Long> createProductionPlanOrderKit(@Valid @RequestBody ProductionPlanOrderKitSaveReqVO createReqVO) {
        return success(productionPlanOrderKitService.createProductionPlanOrderKit(createReqVO));
    }

    @PostMapping("/create-update-list")
    @Operation(summary = "批量创建或修改生产计划单齐套")
//    @PreAuthorize("@ss.hasPermission('erp:production-plan-order-kit:create')")
    public CommonResult<Boolean> createOrUpdateProductionPlanOrderKitList(@Valid @RequestBody List<ProductionPlanOrderKitSaveReqVO> createReqVOList,Long planOrderId) {
        productionPlanOrderKitService.createOrUpdateProductionPlanOrderKitList(createReqVOList, planOrderId);
        return success(true);
    }

    @PutMapping("/update")
    @Operation(summary = "更新生产计划单齐套")
//    @PreAuthorize("@ss.hasPermission('erp:production-plan-order-kit:update')")
    public CommonResult<Boolean> updateProductionPlanOrderKit(@Valid @RequestBody ProductionPlanOrderKitSaveReqVO updateReqVO) {
        productionPlanOrderKitService.updateProductionPlanOrderKit(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除生产计划单齐套")
    @Parameter(name = "id", description = "编号", required = true)
//    @PreAuthorize("@ss.hasPermission('erp:production-plan-order-kit:delete')")
    public CommonResult<Boolean> deleteProductionPlanOrderKit(@RequestParam("id") Long id) {
        productionPlanOrderKitService.deleteProductionPlanOrderKit(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得生产计划单齐套")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
//    @PreAuthorize("@ss.hasPermission('erp:production-plan-order-kit:query')")
    public CommonResult<ProductionPlanOrderKitRespVO> getProductionPlanOrderKit(@RequestParam("id") Long id) {
        ProductionPlanOrderKitDO productionPlanOrderKit = productionPlanOrderKitService.getProductionPlanOrderKit(id);
        return success(BeanUtils.toBean(productionPlanOrderKit, ProductionPlanOrderKitRespVO.class));
    }

    @GetMapping("/list")
    @Operation(summary = "获得生产计划单齐套")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
//    @PreAuthorize("@ss.hasPermission('erp:production-plan-order-kit:query')")
    public CommonResult<List<ProductionPlanOrderKitRespVO>> getProductionPlanOrderKitList(@RequestParam("planOrderId") Long planOrderId) {
        List<ProductionPlanOrderKitDO> productionPlanOrderKitList = productionPlanOrderKitService.getProductionPlanOrderKitList(planOrderId);
        return success(BeanUtils.toBean(productionPlanOrderKitList, ProductionPlanOrderKitRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得生产计划单齐套分页")
//    @PreAuthorize("@ss.hasPermission('erp:production-plan-order-kit:query')")
    public CommonResult<PageResult<ProductionPlanOrderKitRespVO>> getProductionPlanOrderKitPage(@Valid ProductionPlanOrderKitPageReqVO pageReqVO) {
        PageResult<ProductionPlanOrderKitDO> pageResult = productionPlanOrderKitService.getProductionPlanOrderKitPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ProductionPlanOrderKitRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出生产计划单齐套 Excel")
//    @PreAuthorize("@ss.hasPermission('erp:production-plan-order-kit:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportProductionPlanOrderKitExcel(@Valid ProductionPlanOrderKitPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ProductionPlanOrderKitDO> list = productionPlanOrderKitService.getProductionPlanOrderKitPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "生产计划单齐套.xls", "数据", ProductionPlanOrderKitRespVO.class,
                        BeanUtils.toBean(list, ProductionPlanOrderKitRespVO.class));
    }

}