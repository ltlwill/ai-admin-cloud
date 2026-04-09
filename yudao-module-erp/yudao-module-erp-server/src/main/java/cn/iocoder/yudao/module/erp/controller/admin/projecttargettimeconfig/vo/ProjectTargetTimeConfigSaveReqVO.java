package cn.iocoder.yudao.module.erp.controller.admin.projecttargettimeconfig.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

@Schema(description = "管理后台 - 项目价值评估目标时间配置新增/修改 Request VO")
@Data
public class ProjectTargetTimeConfigSaveReqVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "19745")
    private Long id;

    @Schema(description = "项目阶段", requiredMode = Schema.RequiredMode.REQUIRED, example = "芋艿")
    @NotEmpty(message = "项目阶段不能为空")
    private String stageName;

    @Schema(description = "耗时天数")
    @NotNull(message = "耗时天数不能为空")
    private BigDecimal days;

    @Schema(description = "状态（0-启用，1-禁用）", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
//    @NotNull(message = "状态（0-启用，1-禁用）不能为空")
    private Integer status;

    @Schema(description = "备注", example = "你猜")
    private String remark;

}