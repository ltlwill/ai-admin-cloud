package cn.iocoder.yudao.module.erp.controller.admin.rmaanalysisconfig.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import jakarta.validation.constraints.*;

@Schema(description = "管理后台 - RMA产品分析配置新增/修改 Request VO")
@Data
public class RmaAnalysisConfigSaveReqVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "7218")
    private Long id;

    @Schema(description = "技术负责人ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "1718")
    @NotEmpty(message = "技术负责人ID不能为空")
    private String techLeaderId;

    @Schema(description = "技术负责人名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "李四")
    @NotEmpty(message = "技术负责人名称不能为空")
    private String techLeaderName;

    @Schema(description = "退货类型", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @NotEmpty(message = "退货类型不能为空")
    private String returnType;

    @Schema(description = "产品类型", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotEmpty(message = "产品类型不能为空")
    private String productType;

    @Schema(description = "状态（0-启用，1-禁用）", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
//    @NotNull(message = "状态（0-启用，1-禁用）不能为空")
    private Integer status;

    @Schema(description = "备注", example = "你说的对")
    private String remark;

}