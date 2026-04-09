package cn.iocoder.yudao.module.erp.controller.admin.saleopportunityattachment.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import jakarta.validation.constraints.*;

@Schema(description = "管理后台 - 销售机会附件新增/修改 Request VO")
@Data
public class SaleOpportunityAttachmentSaveReqVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "31382")
    private Long id;

    @Schema(description = "销售机会ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "7513")
    @NotNull(message = "销售机会ID不能为空")
    private Long opportunityId;

    @Schema(description = "附件ID", example = "24655")
    private String fileId;

    @Schema(description = "附件名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "王五")
    @NotEmpty(message = "附件名称不能为空")
    private String fileName;

    @Schema(description = "文件相对路径")
    private String fileRalePath;

    @Schema(description = "文件绝对路径")
    private String fileAbsPath;

    @Schema(description = "附件链接", requiredMode = Schema.RequiredMode.REQUIRED, example = "https://www.iocoder.cn")
    @NotEmpty(message = "附件链接不能为空")
    private String fileUrl;

    @Schema(description = "附件大小")
    private Long fileSize;

    @Schema(description = "附件类型(0-基本信息附件,1-研发反馈附件,2-光学研发附件,3-机械研发附件)")
    private Integer type;

    @Schema(description = "研发阶段(0-dp0,1-dp1,2-dp2,3-dp3,4-dp4)", example = "1")
    private Integer rdStage;

    @Schema(description = "临时销售机会ID")
    private String tempOpportunityId;

    @Schema(description = "研发人员ID")
    private String developerId;

    @Schema(description = "状态（0-启用，1-禁用）", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "状态（0-启用，1-禁用）不能为空")
    private Integer status;

    @Schema(description = "备注", example = "你猜")
    private String remark;

}