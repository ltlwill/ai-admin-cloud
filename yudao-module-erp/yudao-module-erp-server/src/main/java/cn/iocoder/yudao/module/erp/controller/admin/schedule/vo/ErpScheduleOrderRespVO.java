package cn.iocoder.yudao.module.erp.controller.admin.schedule.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - ERP排产计划 Response VO")
@Data
@ExcelIgnoreUnannotated
public class ErpScheduleOrderRespVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "25339")
    @ExcelProperty("主键ID")
    private Integer id;

    @Schema(description = "工单号", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("工单号")
    private String workNo;

    @Schema(description = "生产计划单号", requiredMode = Schema.RequiredMode.REQUIRED, example = "20250603003")
    @ExcelProperty("生产计划单号")
    private String productionPlanNo;

    @Schema(description = "工单类型：1-普通工单 2-特殊工单", example = "1")
//    @ExcelProperty("工单类型：1-普通工单 2-特殊工单")
    private Integer orderType;

    @Schema(description = "工单类型")
    @ExcelProperty("工单类型")
    private String orderTypeStr;

    @Schema(description = "产品代码", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("产品代码")
    private String materialCode;

    @Schema(description = "产品名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "芋艿")
    @ExcelProperty("产品名称")
    private String materialName;

    @Schema(description = "规格型号")
    @ExcelProperty("规格型号")
    private String specModel;

    @Schema(description = "车间id", requiredMode = Schema.RequiredMode.REQUIRED, example = "19817")
//    @ExcelProperty("车间id")
    private Long workshopId;

    @Schema(description = "产线id", requiredMode = Schema.RequiredMode.REQUIRED, example = "19817")
    private Long produceLineId;

    @Schema(description = "车间名称")
    @ExcelProperty("车间名称")
    private String workshopName;

    @Schema(description = "数量", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("数量")
    private Integer scheduleQty;

    @Schema(description = "开工日期")
    @ExcelProperty("开工日期")
    private String startWorkDate;

    @Schema(description = "完工日期")
    @ExcelProperty("完工日期")
    private String completeWorkDate;

    @Schema(description = "备注", example = "你猜")
    @ExcelProperty("备注")
    private String remark;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @Schema(description = "客户预估提货日期")
    @ExcelProperty("客户预估提货日期")
    private String estimatedDeliveryDate;

    @Schema(description = "壳体类型")
    @ExcelProperty("壳体类型")
    private String shellType;


}