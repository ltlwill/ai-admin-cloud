package cn.iocoder.yudao.module.erp.controller.admin.rmaliabilitydetermination.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import jakarta.validation.constraints.*;

@Schema(description = "管理后台 - 责任判定新增/修改 Request VO")
@Data
public class RmaLiabilityDeterminationSaveReqVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "1536")
    private Integer id;

    @Schema(description = "责任负责人", requiredMode = Schema.RequiredMode.REQUIRED)
    private String manager;

    @Schema(description = "异常类型", requiredMode = Schema.RequiredMode.REQUIRED, example = "不好")
    @NotEmpty(message = "异常类型不能为空")
    private String exceptionReason;

    @Schema(description = "责任判断标准", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "责任判断标准不能为空")
    private String determinationStandards;

    @Schema(description = "判定结果", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "判定结果不能为空")
    private String determinateResult;

}