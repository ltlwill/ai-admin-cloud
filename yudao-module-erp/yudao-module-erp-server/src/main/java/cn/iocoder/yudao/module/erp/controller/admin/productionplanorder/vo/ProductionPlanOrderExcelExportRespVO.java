package cn.iocoder.yudao.module.erp.controller.admin.productionplanorder.vo;

import cn.iocoder.yudao.framework.excel.core.annotations.DictFormat;
import cn.iocoder.yudao.framework.excel.core.convert.DictConvert;
import cn.iocoder.yudao.module.erp.controller.admin.product.vo.product.ErpProductRespVO;
import cn.iocoder.yudao.module.erp.controller.admin.productionplanorderschedule.vo.ProductionPlanOrderScheduleRespVO;
import cn.iocoder.yudao.module.erp.enums.DictTypeConstants;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Schema(description = "管理后台 - 生产计划单Excel导出 VO")
@Data
@Builder
@ExcelIgnoreUnannotated
public class ProductionPlanOrderExcelExportRespVO {

    @Schema(description = "订单号")
    @ExcelProperty("订单号")
    private String orderNo;

    @Schema(description = "产品线", example = "蓝光")
    @ExcelProperty("产品线")
    private String productLine;

    @Schema(description = "产线ID")
    private Integer produceLineId;

    @Schema(description = "产线", example = "B4四楼1#")
    @ExcelProperty("产线")
    private String produceLineName;

    @Schema(description = "成品料号", example = "D01AA2100")
    @ExcelProperty("成品料号")
    private String materialCode;

    @Schema(description = "规格")
    @ExcelProperty("规格")
    @ColumnWidth(10)
    private String specModel;

    @Schema(description = "壳体", example = "D01")
    @ExcelProperty("壳体")
    private String shellType;

    @Schema(description = "未交订单")
    @ExcelProperty("未交订单")
    private Integer remainingQty;

    @Schema(description = "单芯片路数")
    @ExcelProperty("单芯片路数")
    private Integer chipChannels;

    @Schema(description = "总路数")
    @ExcelProperty("总路数")
    private Integer totalChipChannels;

    @Schema(description = "即时库存", example = "111")
    @ExcelProperty("即时库存")
    private BigDecimal realTimeStock;

    @Schema(description = "手工库存", example = "999")
//    @ExcelProperty("手工库存")
    private BigDecimal manualStock;

    @Schema(description = "MES WIP", example = "999")
    @ExcelProperty("MES WIP")
    @ColumnWidth(10)
    private Integer wipQty;

    @Schema(description = "工单在制", example = "999")
    @ExcelProperty("工单在制")
    private Integer orderWipQty;

    @Schema(description = "排产数量", example = "999")
//    @ExcelProperty("排产数量")
    private Integer scheduledQty;

    @Schema(description = "待排产数量", example = "999")
    @ExcelProperty("待排产数量")
    private BigDecimal waitScheduledQty;

    @Schema(description = "总需求数量", example = "999")
    private BigDecimal totalRequestedDeliveryQty;

    @Schema(description = "齐套数量", example = "999")
    @ExcelProperty("齐套数量")
    private BigDecimal kittedQty;

    @Schema(description = "下单时间", example = "2025/10/01")
    @ExcelProperty("下单时间")
    private String orderTime;

    @Schema(description = "期望交付时间", example = "2025/10/01")
//    @ExcelProperty("期望交付时间")
    private String requestedDeliveryDate;

    @Schema(description = "要货日期", example = "2025-11-11")
    @ExcelProperty("要货日期")
    private String requestedGoodDate;

    @Schema(description = " 上线时间", example = "2025/10/07")
    @ExcelProperty("上线时间")
    private String onlineTime;

    @Schema(description = " 产出时间", example = "2025/10/07")
    @ExcelProperty("产出时间")
    private String outputTime;

    @Schema(description = "优先级", example = "3")
    @ExcelProperty(value="优先级", converter = DictConvert.class)
    @DictFormat(DictTypeConstants.ERP_PRODUCTION_ORDER_PRIORITY)
    private Integer priority;

    @Schema(description = "是否排产(0-不排产,1-排产)", example = "1")
    @ExcelProperty(value="是否排产", converter = DictConvert.class)
    @DictFormat(DictTypeConstants.ERP_REQUISITION_ORDER_SCHEDULE_STATE)
    private Integer scheduleState;

    @Schema(description = "订单状态")
    @ExcelProperty(value="订单状态", converter = DictConvert.class)
    @DictFormat(DictTypeConstants.PRODUCE_ORDER_STATUS)
    private Integer orderStatus;

    @Schema(description = "是否汇总")
    private boolean isSummary;

    @Schema(description = "基础物料信息")
    private ErpProductRespVO erpProduct;

    @Schema(description = "排产明细")
    private List<ProductionPlanOrderScheduleRespVO> scheduleDetail;

}