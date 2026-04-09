package cn.iocoder.yudao.module.erp.controller.admin.outsourcingorder.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 委外订单 Response VO")
@Data
@ExcelIgnoreUnannotated
public class OutsourcingOrderRespVO {

    @Schema(description = "序号", requiredMode = Schema.RequiredMode.REQUIRED, example = "3034")
    @ExcelProperty("序号")
    private Integer id;

    @Schema(description = "产品类型", example = "1")
    @ExcelProperty("产品类型")
    private String productType;

    @Schema(description = "物料编码", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("物料编码")
    private String materialCode;

    @Schema(description = "物料名称", example = "芋艿")
    @ExcelProperty("物料名称")
    private String materialName;

    @Schema(description = "规格型号")
    @ExcelProperty("规格型号")
    private String specModel;

    @Schema(description = "单位", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("单位")
    private String unit;

    @Schema(description = "数量")
    @ExcelProperty("数量")
    private String quantity;

    @Schema(description = "业务状态", example = "2")
    @ExcelProperty("业务状态")
    private String businessStatus;

    @Schema(description = "计划开工时间")
    @ExcelProperty("计划开工时间")
    private LocalDateTime plannedStartTime;

    @Schema(description = "计划完工时间")
    @ExcelProperty("计划完工时间")
    private LocalDateTime plannedCompletionTime;

    @Schema(description = "BOM版本", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("BOM版本")
    private String bomVersion;

    @Schema(description = "采购组织")
    @ExcelProperty("采购组织")
    private String purchasingOrg;

    @Schema(description = "供应商")
    @ExcelProperty("供应商")
    private String supplier;

    @Schema(description = "排产状态", example = "2")
    @ExcelProperty("排产状态")
    private String schedulingStatus;

    @Schema(description = "领料状态", example = "1")
    @ExcelProperty("领料状态")
    private String pickingStatus;

    @Schema(description = "结案人")
    @ExcelProperty("结案人")
    private String closingPerson;

    @Schema(description = "结案类型", example = "2")
    @ExcelProperty("结案类型")
    private String closingType;

    @Schema(description = "业务线")
    @ExcelProperty("业务线")
    private String businessLine;

    @Schema(description = "累计退料数量")
    @ExcelProperty("累计退料数量")
    private String totalReturnQty;

    @Schema(description = "启用业务线日排")
    @ExcelProperty("启用业务线日排")
    private String enableDailySchedule;

    @Schema(description = "已预留")
    @ExcelProperty("已预留")
    private String reserved;

    @Schema(description = "生成下级订单标志")
    @ExcelProperty("生成下级订单标志")
    private String generateSubOrderFlag;

}