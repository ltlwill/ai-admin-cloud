package cn.iocoder.yudao.module.erp.controller.admin.outsourcingorder.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 委外订单分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class OutsourcingOrderPageReqVO extends PageParam {

    @Schema(description = "产品类型", example = "1")
    private String productType;

    @Schema(description = "物料编码")
    private String materialCode;

    @Schema(description = "物料名称", example = "芋艿")
    private String materialName;

    @Schema(description = "规格型号")
    private String specModel;

    @Schema(description = "单位")
    private String unit;

    @Schema(description = "数量")
    private String quantity;

    @Schema(description = "业务状态", example = "2")
    private String businessStatus;

    @Schema(description = "计划开工时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] plannedStartTime;

    @Schema(description = "计划完工时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] plannedCompletionTime;

    @Schema(description = "BOM版本")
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