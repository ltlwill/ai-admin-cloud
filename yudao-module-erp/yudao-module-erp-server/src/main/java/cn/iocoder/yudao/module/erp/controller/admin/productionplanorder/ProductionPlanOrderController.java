package cn.iocoder.yudao.module.erp.controller.admin.productionplanorder;

import cn.iocoder.yudao.module.erp.controller.admin.product.vo.product.ErpProductRespVO;
import cn.iocoder.yudao.module.erp.controller.admin.productionplanorderschedule.vo.ProductionPlanOrderScheduleRespVO;
import cn.iocoder.yudao.module.erp.controller.admin.schedule.vo.SchedulePlanOrderRespVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.productionplanorderschedule.ProductionPlanOrderScheduleDO;
import cn.iocoder.yudao.module.erp.dal.dataobject.schedule.ErpScheduleOrderDO;
import cn.iocoder.yudao.module.erp.excel.ProductionPlanOrderExcelColorHandler;
import com.alibaba.excel.write.metadata.style.WriteCellStyle;
import jakarta.validation.constraints.NotNull;
import org.apache.commons.lang3.StringUtils;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.springframework.util.CollectionUtils;
import org.springframework.web.bind.annotation.*;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.security.access.prepost.PreAuthorize;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Operation;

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

import cn.iocoder.yudao.module.erp.controller.admin.productionplanorder.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.productionplanorder.ProductionPlanOrderDO;
import cn.iocoder.yudao.module.erp.service.productionplanorder.ProductionPlanOrderService;

@Tag(name = "管理后台 - 生产计划单")
@RestController
@RequestMapping("/erp/production-plan-order")
@Validated
public class ProductionPlanOrderController {

    @Resource
    private ProductionPlanOrderService productionPlanOrderService;

    @PostMapping("/create")
    @Operation(summary = "创建生产计划单")
    @PreAuthorize("@ss.hasPermission('erp:production-plan-order:create')")
    public CommonResult<Long> createProductionPlanOrder(@Valid @RequestBody ProductionPlanOrderSaveReqVO createReqVO) {
        return success(productionPlanOrderService.createProductionPlanOrder(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新生产计划主")
    @PreAuthorize("@ss.hasPermission('erp:production-plan-order:update')")
    public CommonResult<Boolean> updateProductionPlanOrder(@Valid @RequestBody ProductionPlanOrderSaveReqVO updateReqVO) {
        productionPlanOrderService.updateProductionPlanOrder(updateReqVO);
        return success(true);
    }

    @PutMapping("/update-detail")
    @Operation(summary = "更新生产计划主")
    @PreAuthorize("@ss.hasPermission('erp:production-plan-order:update')")
    public CommonResult<Boolean> updateProductionPlanOrderWithScheduleDetail(@Valid @RequestBody ProductionPlanOrderPartUpdateReqVO updateReqVO) {
        productionPlanOrderService.updateProductionPlanOrderWithScheduleDetail(updateReqVO);
        return success(true);
    }

    @PutMapping("/part-update")
    @Operation(summary = "更新生产计划主")
    @PreAuthorize("@ss.hasPermission('erp:production-plan-order:update')")
    public CommonResult<Boolean> partUpdateProductionPlanOrder(@Valid @RequestBody ProductionPlanOrderPartUpdateReqVO updateReqVO) {
        productionPlanOrderService.partUpdateProductionPlanOrder(updateReqVO);
        return success(true);
    }


    @PutMapping("/updateBatchScheduledOrderStatus")
    @Operation(summary = "每日更新生产计划单状态")
//    @PreAuthorize("@ss.hasPermission('erp:production-plan-order:update')")
    public CommonResult<Boolean> updateBatchScheduledOrderStatus() {
        productionPlanOrderService.updateBatchScheduledOrderStatus();
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除生产计划主")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('erp:production-plan-order:delete')")
    public CommonResult<Boolean> deleteProductionPlanOrder(@RequestParam("id") Long id) {
        productionPlanOrderService.deleteProductionPlanOrder(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得生产计划主")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('erp:production-plan-order:query')")
    public CommonResult<ProductionPlanOrderRespVO> getProductionPlanOrder(@RequestParam("id") Long id) {
        ProductionPlanOrderDO productionPlanOrder = productionPlanOrderService.getProductionPlanOrder(id);
        return success(BeanUtils.toBean(productionPlanOrder, ProductionPlanOrderRespVO.class));
    }

    @GetMapping("/get-detail")
    @Operation(summary = "获得生产计划主")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('erp:production-plan-order:query')")
    public CommonResult<ProductionPlanOrderRespVO> getProductionPlanOrderDetails(@RequestParam("id") Long id) {
        ProductionPlanOrderRespVO respVO = productionPlanOrderService.getProductionPlanOrderDetails(id);
        return success(respVO);
    }

    @GetMapping("/page")
    @Operation(summary = "获得生产计划主分页")
    @PreAuthorize("@ss.hasPermission('erp:production-plan-order:query')")
    public CommonResult<PageResult<ProductionPlanOrderRespVO>> getProductionPlanOrderPage(@Valid ProductionPlanOrderPageReqVO pageReqVO) {
        PageResult<ProductionPlanOrderDO> pageResult = productionPlanOrderService.getProductionPlanOrderPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ProductionPlanOrderRespVO.class));
    }

    @GetMapping("/page2")
    @Operation(summary = "获得生产计划主分页")
    @PreAuthorize("@ss.hasPermission('erp:production-plan-order:query')")
    public CommonResult<PageResult<ProductionPlanOrderRespVO>> getProductionPlanOrderPage2(@Valid ProductionPlanOrderPageReqVO pageReqVO) {
        PageResult<ProductionPlanOrderRespVO> pageResult = productionPlanOrderService.getProductionPlanOrderPage2(pageReqVO);
        return success(pageResult);
    }

    @GetMapping("/page-custom")
    @Operation(summary = "获得生产计划主分页")
    @PreAuthorize("@ss.hasPermission('erp:production-plan-order:query')")
    public CommonResult<PageResult<ProductionPlanOrderRespVO>> getProductionPlanOrderPageByCustom(@Valid ProductionPlanOrderPageReqVO pageReqVO) {
        PageResult<ProductionPlanOrderRespVO> pageResult = productionPlanOrderService.getProductionPlanOrderPageByCustom(pageReqVO);
        return success(pageResult);
    }

    @GetMapping("/page-summary")
    @Operation(summary = "获得生产计划汇总分页")
//    @PreAuthorize("@ss.hasPermission('erp:production-plan-order:query')")
    public CommonResult<PageResult<ProductionPlanOrderRespVO>> getProductionPlanOrderSummaryPage(@Valid ProductionPlanOrderPageReqVO pageReqVO) {
        PageResult<ProductionPlanOrderRespVO> pageResult = productionPlanOrderService.getProductionPlanOrderSummaryPage(pageReqVO);
        return success(pageResult);
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出生产计划主 Excel")
    @PreAuthorize("@ss.hasPermission('erp:production-plan-order:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportProductionPlanOrderExcel(@Valid ProductionPlanOrderPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ProductionPlanOrderDO> list = productionPlanOrderService.getProductionPlanOrderPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "生产计划主.xls", "数据", ProductionPlanOrderRespVO.class,
                        BeanUtils.toBean(list, ProductionPlanOrderRespVO.class));
    }
    @GetMapping("/export-excel-custom")
    @Operation(summary = "导出生产计划主 Excel")
    @PreAuthorize("@ss.hasPermission('erp:production-plan-order:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportProductionPlanOrderExcelByCustom(@Valid ProductionPlanOrderPageReqVO pageReqVO,
                                               HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ProductionPlanOrderRespVO> list = productionPlanOrderService.getProductionPlanOrderPageByCustom(pageReqVO).getList();
        List<ProductionPlanOrderExcelExportRespVO> exportList = BeanUtils.toBean(list, ProductionPlanOrderExcelExportRespVO.class);
        exportList = constructExportExcelListData(exportList);
        // 导出 Excel
        ExcelUtils.write(response, "生产计划单.xls", "数据", ProductionPlanOrderExcelExportRespVO.class
                ,exportList,new ProductionPlanOrderExcelColorHandler());
    }

    private List<ProductionPlanOrderExcelExportRespVO> constructExportExcelListData(List<ProductionPlanOrderExcelExportRespVO> list){
        if(!CollectionUtils.isEmpty(list)){
            list.forEach(item -> constructExportExcelVoData(item));
        }
        return summaryExportExcelListData(list);
    }

    private List<ProductionPlanOrderExcelExportRespVO> summaryExportExcelListData(List<ProductionPlanOrderExcelExportRespVO> list){
        list = CollectionUtils.isEmpty(list) ? new ArrayList<>() : list;
        final int remainingQty = list.stream().mapToInt(item -> item.getRemainingQty() == null ? 0 : item.getRemainingQty().intValue()).sum();
        final int chipChannels = list.stream().mapToInt(item -> item.getChipChannels() == null ? 0 : item.getChipChannels().intValue()).sum();
        final int totalChipChannels = list.stream().mapToInt(item -> item.getTotalChipChannels() == null ? 0 : item.getTotalChipChannels().intValue()).sum();
        final int realTimeStock = list.stream().mapToInt(item -> item.getRealTimeStock() == null ? 0 : item.getRealTimeStock().intValue()).sum();
        final int wipQty = list.stream().mapToInt(item -> item.getWipQty() == null ? 0 : item.getWipQty().intValue()).sum();
        final int orderWipQty = list.stream().mapToInt(item -> item.getOrderWipQty() == null ? 0 : item.getOrderWipQty().intValue()).sum();
        final int scheduledQty = list.stream().mapToInt(item -> item.getScheduledQty() == null ? 0 : item.getScheduledQty().intValue()).sum();
        final int kittedQty = list.stream().mapToInt(item -> item.getKittedQty() == null ? 0 : item.getKittedQty().intValue()).sum();
        final double manualStock = list.stream().mapToDouble(item -> item.getManualStock() == null ? 0 : item.getManualStock().doubleValue()).sum();
        ProductionPlanOrderExcelExportRespVO summary = ProductionPlanOrderExcelExportRespVO.builder()
                .orderNo("合计")
                .remainingQty(remainingQty)
                .chipChannels(chipChannels)
                .totalChipChannels(totalChipChannels)
                .realTimeStock(new BigDecimal(realTimeStock))
                .wipQty(wipQty)
                .orderWipQty(orderWipQty)
                .scheduledQty(scheduledQty)
                .manualStock(new BigDecimal(manualStock))
                .kittedQty(new BigDecimal(kittedQty))
                .isSummary(true)
                .build();
        list.add( summary);
        return list;
    }

    private void constructExportExcelVoData(ProductionPlanOrderExcelExportRespVO vo){
        ErpProductRespVO erpProduct = vo.getErpProduct();
        Integer chipChannels = erpProduct == null ? null : erpProduct.getChipChannels();
        Integer remainingQty = vo.getRemainingQty();
        Integer totalChipChannels = chipChannels == null || remainingQty == null ? 0 : chipChannels * remainingQty;
        List<ProductionPlanOrderScheduleRespVO> scheduleDetail = vo.getScheduleDetail();
        Integer scheduledQty = scheduleDetail == null ? 0 : scheduleDetail.stream()
                .mapToInt(item -> item.getScheduledQty() == null ? 0 : item.getScheduledQty().intValue()).sum();
//        Integer kittedQty = scheduleDetail == null ? 0 : scheduleDetail.stream()
//                .mapToInt(item -> item.getKittedQty() == null ? 0 : item.getKittedQty().intValue()).sum();
        BigDecimal kittedQty = vo.getKittedQty() == null ? new BigDecimal(0) : vo.getKittedQty();
        String onlineTime = scheduleDetail == null ? null : scheduleDetail.stream()
                .map(item -> item.getOnlineTime()).findFirst().orElse(null);
        List<String> outputTimeList = scheduleDetail == null ? null : scheduleDetail.stream()
                .map(item -> item.getOutputTime())
                .collect(Collectors.toList())
                .stream()
                .sorted(Comparator.naturalOrder())
                .collect(Collectors.toList());
        String outputTime = CollectionUtils.isEmpty(outputTimeList) ? vo.getOutputTime() : outputTimeList.get(outputTimeList.size() - 1);
        vo.setChipChannels(chipChannels);
        vo.setTotalChipChannels(totalChipChannels);
        vo.setScheduledQty(scheduledQty);
        vo.setKittedQty(kittedQty);
        vo.setOnlineTime(onlineTime);
        vo.setOutputTime(outputTime);
        vo.setOrderTime(StringUtils.isBlank(vo.getOrderTime()) ? null : vo.getOrderTime().split("\\s+")[0]);
        vo.setShellType(vo.getErpProduct() == null ? null : vo.getErpProduct().getShellType());
    }


    @GetMapping("/get-production-plan-order-list")
    @Operation(summary = "获取需要计算排产的销售计划单列表")
    public List<ProductionPlanOrderScheduleCalcVO> getScheduleCalcProductionPlanOrderList(){
        return productionPlanOrderService.getScheduleCalcProductionPlanOrderList();
    }

    @GetMapping("/schedule-production-plan-order")
    @Operation(summary = "排产销售计划单")
    public void scheduleProductionPlanOrder(){
        productionPlanOrderService.scheduleProductionPlanOrder();
    }

    @PostMapping("/schedule")
    @Operation(summary = "排产生产计划单")
//    @PreAuthorize("@ss.hasPermission('erp:production-plan-order:shcedule')")
    @ApiAccessLog(operateType = OTHER)
    public CommonResult<Boolean> schedulePlanOrder(@RequestParam int type,@RequestBody ProductionPlanOrderScheduleParam param){
        productionPlanOrderService.schedulePlanOrder(type, param);
        return success(true);
    }

    @GetMapping("/getSchedulePlanOrderList")
    @Operation(summary = "获取排产情况")
    public CommonResult<List<ProductionPlanOrderScheduleDO>> getSchedulePlanOrderList(){
        List<ProductionPlanOrderScheduleDO> newScheduleOrders = productionPlanOrderService.schedulePlanOrder(2,null);
        return success(newScheduleOrders);
    }

    @PostMapping("/re-schedule")
    @Operation(summary = "重新排产销售计划单")
//    @PreAuthorize("@ss.hasPermission('erp:production-plan-order:shcedule')")
    @ApiAccessLog(operateType = OTHER)
    public CommonResult<Boolean> reSchedulePlanOrder(){
        // TODO
        return success(true);
    }

    @PostMapping("/cancel-schedule")
    @Operation(summary = "取消排产销售计划单")
//    @PreAuthorize("@ss.hasPermission('erp:production-plan-order:shcedule')")
    @ApiAccessLog(operateType = OTHER)
    public CommonResult<Boolean> cancelSchedulePlanOrder(@RequestBody @NotNull(message = "请选择数据") List<Long> ids){
        productionPlanOrderService.cancelSchedulePlanOrder(ids);
        return success(true);
    }

    @PostMapping("/insert-schedule")
    @Operation(summary = "插单排产销售计划单")
//    @PreAuthorize("@ss.hasPermission('erp:production-plan-order:shcedule')")
    @ApiAccessLog(operateType = OTHER)
    public CommonResult<Boolean> insertSchedulePlanOrder(@RequestBody List<Long> ids){
        // TODO
        return success(true);
    }


    @PostMapping("/qyErpScheduleOrderDOsList")
    @Operation(summary = "查询排产")
    @ApiAccessLog(operateType = OTHER)
    public CommonResult<List<ErpScheduleOrderDO>> qyErpScheduleOrderDOsList() {
        SchedulePlanOrderRespVO schedulePlanOrderRespVO=  productionPlanOrderService.getSchedulePlanOrderResp(null);

        return success(schedulePlanOrderRespVO.getNewScheduleOrders());
    }

    @GetMapping("/getCrmProductionPlan")
    @Operation(summary = "查询Crm生产计划单列表")
    @ApiAccessLog(operateType = OTHER)
    public CommonResult<List<CrmProductionPlanOrderRespVO>> getCrmProductionPlan() {
        List<CrmProductionPlanOrderRespVO> crmProductionPlanOrderRespVOs=  productionPlanOrderService.getCrmProductionPlan(null);

        return success(crmProductionPlanOrderRespVOs);
    }

    @PostMapping("/edit-shell-type")
    @Operation(summary = "修改壳体")
    @ApiAccessLog(operateType = OTHER)
    public CommonResult<ProductionPlanOrderRespVO> editShellType(@Valid Long id, Long produceLineId, String shellType) {
        ProductionPlanOrderRespVO respVO = productionPlanOrderService.editShellType(id, produceLineId, shellType);
        return success(respVO);
    }

}