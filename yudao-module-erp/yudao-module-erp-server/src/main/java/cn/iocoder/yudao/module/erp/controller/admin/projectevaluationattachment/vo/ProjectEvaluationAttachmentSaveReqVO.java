package cn.iocoder.yudao.module.erp.controller.admin.projectevaluationattachment.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import jakarta.validation.constraints.*;

@Schema(description = "管理后台 - 项目价值评估附件新增/修改 Request VO")
@Data
public class ProjectEvaluationAttachmentSaveReqVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "6610")
    private Long id;

    @Schema(description = "项目价值评估表ID", example = "19057")
    private Long projectId;

    @Schema(description = "附件名称", example = "附件名称")
    @NotEmpty(message = "附件名称不能为空")
    private String fileName;

    @Schema(description = "附件链接", requiredMode = Schema.RequiredMode.REQUIRED, example = "https://www.iocoder.cn")
    @NotEmpty(message = "附件链接不能为空")
    private String fileUrl;

    @Schema(description = "附件类型(0-CRM基本信息附件,1-CRM研发反馈附件,2-高级研发附件,3-设计附件,4-α样品附件,5-销售附件,6-光学研发附件,7-机械研发附件)", example = "1")
    private Integer type;

    @Schema(description = "状态（0-启用，1-禁用）", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "状态（0-启用，1-禁用）不能为空")
    private Integer status;

    @Schema(description = "备注", example = "你猜")
    private String remark;

}