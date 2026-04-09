package cn.iocoder.yudao.module.erp.controller.admin.saleopportunitybomrdscore.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

@Schema(description = "管理后台 - 销售机会项目BOM研发积分新增/修改 Request VO")
@Data
public class SaleOpportunityBomRdScoreSaveReqVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "7662")
    private Long id;

    @Schema(description = "研发人ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "17518")
    @NotEmpty(message = "研发人ID不能为空")
    private String developerId;

    @Schema(description = "研发人名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "王五")
    @NotEmpty(message = "研发人名称不能为空")
    private String developerName;

    @Schema(description = "所属年份", requiredMode = Schema.RequiredMode.REQUIRED)
//    @NotEmpty(message = "所属年份不能为空")
    private String year;

    @Schema(description = "所属月份", requiredMode = Schema.RequiredMode.REQUIRED)
//    @NotEmpty(message = "所属月份不能为空")
    private String month;

    @Schema(description = "完整月份(如2025-09)", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "完整月份(如2025-09)不能为空")
    private String fullMonth;

    @Schema(description = "分数")
    private BigDecimal score;

    @Schema(description = "状态（0-启用，1-禁用）", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
//    @NotNull(message = "状态（0-启用，1-禁用）不能为空")
    private Integer status;

    @Schema(description = "备注", example = "随便")
    private String remark;

}