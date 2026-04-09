package cn.iocoder.yudao.module.erp.controller.admin.projectrdtimeconfig.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

@Schema(description = "管理后台 - 项目研发时间配置新增/修改 Request VO")
@Data
public class ProjectRdTimeConfigSaveReqVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "29461")
    private Long id;

    @Schema(description = "项目阶段", requiredMode = Schema.RequiredMode.REQUIRED, example = "李四")
    @NotEmpty(message = "项目阶段不能为空")
    private String stageName;

    @Schema(description = "耗时天数")
    private BigDecimal days;

    @Schema(description = "责任人ID", example = "1756")
    private String responsibleUserId;

    @Schema(description = "责任人名称", example = "赵六")
    private String responsibleUserName;

    @Schema(description = "状态（0-启用，1-禁用）", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
//    @NotNull(message = "状态（0-启用，1-禁用）不能为空")
    private Integer status;

    @Schema(description = "备注", example = "随便")
    private String remark;

}