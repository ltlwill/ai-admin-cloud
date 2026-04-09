package cn.iocoder.yudao.module.erp.controller.admin.productionplanorderschedule;

import cn.iocoder.yudao.module.erp.controller.admin.product.vo.product.ErpProductRespVO;
import cn.iocoder.yudao.module.erp.controller.admin.productionplanorder.vo.ProductionPlanOrderExcelExportRespVO;
import org.springframework.util.CollectionUtils;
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

import java.math.BigDecimal;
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

import cn.iocoder.yudao.module.erp.controller.admin.productionplanorderschedule.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.productionplanorderschedule.ProductionPlanOrderScheduleDO;
import cn.iocoder.yudao.module.erp.service.productionplanorderschedule.ProductionPlanOrderScheduleService;

@Tag(name = "管理后台 - 生产计划单排产")
@RestController
@RequestMapping("/erp/production-plan-order-schedule")
@Validated
public class ProductionPlanOrderScheduleController {

    @Resource
    private ProductionPlanOrderScheduleService productionPlanOrderScheduleService;

    @PostMapping("/create")
    @Operation(summary = "创建生产计划单排产")
    @PreAuthorize("@ss.hasPermission('erp:production-plan-order-schedule:create')")
    public CommonResult<Long> createProductionPlanOrderSchedule(@Valid @RequestBody ProductionPlanOrderScheduleSaveReqVO createReqVO) {
        return success(productionPlanOrderScheduleService.createProductionPlanOrderSchedule(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新生产计划单排产")
    @PreAuthorize("@ss.hasPermission('erp:production-plan-order-schedule:update')")
    public CommonResult<Boolean> updateProductionPlanOrderSchedule(@Valid @RequestBody ProductionPlanOrderScheduleSaveReqVO updateReqVO) {
        productionPlanOrderScheduleService.updateProductionPlanOrderSchedule(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除生产计划单排产")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('erp:production-plan-order-schedule:delete')")
    public CommonResult<Boolean> deleteProductionPlanOrderSchedule(@RequestParam("id") Long id) {
        productionPlanOrderScheduleService.deleteProductionPlanOrderSchedule(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得生产计划单排产")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('erp:production-plan-order-schedule:query')")
    public CommonResult<ProductionPlanOrderScheduleRespVO> getProductionPlanOrderSchedule(@RequestParam("id") Long id) {
        ProductionPlanOrderScheduleDO productionPlanOrderSchedule = productionPlanOrderScheduleService.getProductionPlanOrderSchedule(id);
        return success(BeanUtils.toBean(productionPlanOrderSchedule, ProductionPlanOrderScheduleRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得生产计划单排产分页")
    @PreAuthorize("@ss.hasPermission('erp:production-plan-order-schedule:query')")
    public CommonResult<PageResult<ProductionPlanOrderScheduleRespVO>> getProductionPlanOrderSchedulePage(@Valid ProductionPlanOrderSchedulePageReqVO pageReqVO) {
        PageResult<ProductionPlanOrderScheduleDO> pageResult = productionPlanOrderScheduleService.getProductionPlanOrderSchedulePage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ProductionPlanOrderScheduleRespVO.class));
    }

    @GetMapping("/page-custom")
    @Operation(summary = "获得生产计划单排产分页")
    @PreAuthorize("@ss.hasPermission('erp:production-plan-order-schedule:query')")
    public CommonResult<PageResult<ProductionPlanOrderScheduleRespVO>> getProductionPlanOrderSchedulePageByCustom(@Valid ProductionPlanOrderSchedulePageReqVO pageReqVO) {
        PageResult<ProductionPlanOrderScheduleRespVO> pageResult = productionPlanOrderScheduleService.getProductionPlanOrderSchedulePageByCustom(pageReqVO);
        return success(pageResult);
    }

    @GetMapping("/dailySummary")
    @Operation(summary = "获取每天物料产量甘特")
    @PreAuthorize("@ss.hasPermission('erp:production-plan-order-schedule:dailySummary')")
    public CommonResult<List<ProductionPlanOrderScheduleDailyRespVO>> dailySummary(@Valid ProductionPlanOrderScheduleDailyReqVO reqVO) {
        List<ProductionPlanOrderScheduleDailyRespVO> list = productionPlanOrderScheduleService.dailySummary(reqVO);
        return success(list);
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出生产计划单排产 Excel")
    @PreAuthorize("@ss.hasPermission('erp:production-plan-order-schedule:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportProductionPlanOrderScheduleExcel(@Valid ProductionPlanOrderSchedulePageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ProductionPlanOrderScheduleDO> list = productionPlanOrderScheduleService.getProductionPlanOrderSchedulePage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "生产计划单排产.xls", "数据", ProductionPlanOrderScheduleRespVO.class,
                        BeanUtils.toBean(list, ProductionPlanOrderScheduleRespVO.class));
    }

    @GetMapping("/export-excel-custom")
    @Operation(summary = "导出生产计划单排产 Excel")
    @PreAuthorize("@ss.hasPermission('erp:production-plan-order-schedule:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportProductionPlanOrderScheduleExcelByCustom(@Valid ProductionPlanOrderSchedulePageReqVO pageReqVO,
                                                       HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(1000000);
        List<ProductionPlanOrderScheduleRespVO> list = productionPlanOrderScheduleService.getProductionPlanOrderSchedulePageByCustom(pageReqVO).getList();
        List<ProductionPlanOrderScheduleExcelRespVO> excelList = BeanUtils.toBean(list, ProductionPlanOrderScheduleExcelRespVO.class);
        excelList = constructExportExcelListData(excelList);
        // 导出 Excel
        ExcelUtils.write(response, "生产计划单排产.xls", "数据", ProductionPlanOrderScheduleExcelRespVO.class,excelList);
    }

    private List<ProductionPlanOrderScheduleExcelRespVO> constructExportExcelListData(List<ProductionPlanOrderScheduleExcelRespVO> list){
        if(!CollectionUtils.isEmpty(list)){
            list.forEach(item -> constructExportExcelVoData(item));
        }
        return summaryExportExcelListData(list);
    }

    private List<ProductionPlanOrderScheduleExcelRespVO> summaryExportExcelListData(List<ProductionPlanOrderScheduleExcelRespVO> list){
        list = CollectionUtils.isEmpty(list) ? new ArrayList<>() : list;
        final int totalWip = list.stream().filter(item -> item.getWipQty() != null).collect(Collectors.summingInt(ProductionPlanOrderScheduleExcelRespVO::getWipQty));
        final int totalScheduleQty = list.stream().mapToInt(item -> item.getScheduledQty() == null ? 0 : item.getScheduledQty().intValue()).sum();
        final int wipAndScheduledQty = list.stream().mapToInt(item -> item.getWipAndScheduledQty() == null ? 0 : item.getWipAndScheduledQty().intValue()).sum();
        final int chipChannels = list.stream().mapToInt(item -> item.getChipChannels() == null ? 0 : item.getChipChannels().intValue()).sum();
        final int totalChipChannels = list.stream().mapToInt(item -> item.getTotalChipChannels() == null ? 0 : item.getTotalChipChannels().intValue()).sum();
        ProductionPlanOrderScheduleExcelRespVO summary = ProductionPlanOrderScheduleExcelRespVO.builder()
                .materialCode("合计")
                .wipQty(totalWip)
                .scheduledQty(new BigDecimal(totalScheduleQty))
                .wipAndScheduledQty(new BigDecimal(wipAndScheduledQty))
                .chipChannels(chipChannels)
                .totalChipChannels(totalChipChannels)
                .isSummary(true)
                .build();
        list.add(summary);
        return list;
    }

    private void constructExportExcelVoData(ProductionPlanOrderScheduleExcelRespVO vo){
        ErpProductRespVO erpProduct = vo.getErpProduct();
        Integer chipChannels = erpProduct == null ? null : erpProduct.getChipChannels();
        Integer wipAndScheduledQty = vo.getScheduledQty() == null && vo.getWipQty() == null
                ? null : (vo.getScheduledQty() == null ? 0 : vo.getScheduledQty().intValue()) +
                (vo.getWipQty() == null ? 0 : vo.getWipQty().intValue());
        Integer totalChipChannels = chipChannels == null || wipAndScheduledQty == null ? null : chipChannels * Math.abs(wipAndScheduledQty);
        vo.setChipChannels(chipChannels);
        vo.setTotalChipChannels(totalChipChannels);
        vo.setWipAndScheduledQty(wipAndScheduledQty == null ? null : new BigDecimal(wipAndScheduledQty + ""));
    }

}