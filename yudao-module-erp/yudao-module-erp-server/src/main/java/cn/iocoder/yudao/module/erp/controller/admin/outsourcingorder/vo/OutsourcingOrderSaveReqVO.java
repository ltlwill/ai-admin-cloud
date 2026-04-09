package cn.iocoder.yudao.module.erp.controller.admin.outsourcingorder.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import jakarta.validation.constraints.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - 委外订单新增/修改 Request VO")
@Data
public class OutsourcingOrderSaveReqVO {

    @Schema(description = "序号", requiredMode = Schema.RequiredMode.REQUIRED, example = "3034")
    private Integer id;

    @Schema(description = "产品类型", example = "1")
    private String productType;

    @Schema(description = "物料编码", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "物料编码不能为空")
    private String materialCode;

    @Schema(description = "物料名称", example = "芋艿")
    private String materialName;

    @Schema(description = "规格型号")
    private String specModel;

    @Schema(description = "单位", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "单位不能为空")
    private String unit;

    @Schema(description = "数量")
    private String quantity;

    @Schema(description = "业务状态", example = "2")
    private String businessStatus;

    @Schema(description = "计划开工时间")
    private LocalDateTime plannedStartTime;

    @Schema(description = "计划完工时间")
    private LocalDateTime plannedCompletionTime;

    @Schema(description = "BOM版本", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "BOM版本不能为空")
    private String bomVersion;

    @Schema(description = "采购组织")
    private String purchasingOrg;

    @Schema(description = "供应商")
    private String supplier;

    @Schema(description = "排产状态", example = "2")
    private String schedulingStatus;

    @Schema(description = "领料状态", example = "1")
    private String pickingStatus;

    @Schema(description = "结案人")
    private String closingPerson;

    @Schema(description = "结案类型", example = "2")
    private String closingType;

    @Schema(description = "业务线")
    private String businessLine;

    @Schema(description = "累计退料数量")
    private String totalReturnQty;

    @Schema(description = "启用业务线日排")
    private String enableDailySchedule;

    @Schema(description = "已预留")
    private String reserved;

    @Schema(description = "生成下级订单标志")
    private String generateSubOrderFlag;

}