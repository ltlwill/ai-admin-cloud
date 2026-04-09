package cn.iocoder.yudao.module.erp.controller.admin.saleopportunityattachment.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 销售机会附件分页 Request VO")
@Data
@Builder
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class SaleOpportunityAttachmentPageReqVO extends PageParam {

    @Schema(description = "销售机会ID", example = "7513")
    private Long opportunityId;

    @Schema(description = "附件ID", example = "24655")
    private String fileId;

    @Schema(description = "附件名称", example = "王五")
    private String fileName;

    @Schema(description = "文件相对路径")
    private String fileRalePath;

    @Schema(description = "文件绝对路径")
    private String fileAbsPath;

    @Schema(description = "附件链接", example = "https://www.iocoder.cn")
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

    @Schema(description = "状态（0-启用，1-禁用）", example = "1")
    private Integer status;

    @Schema(description = "备注", example = "你猜")
    private String remark;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}