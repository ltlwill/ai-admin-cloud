package cn.iocoder.yudao.module.erp.controller.admin.projectevaluationattachment.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 项目价值评估附件分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ProjectEvaluationAttachmentPageReqVO extends PageParam {

    @Schema(description = "项目价值评估表ID", example = "19057")
    private Long projectId;

    @Schema(description = "附件名称", example = "附件名称")
    private String fileName;

    @Schema(description = "附件链接", example = "https://www.iocoder.cn")
    private String fileUrl;

    @Schema(description = "附件类型(0-CRM基本信息附件,1-CRM研发反馈附件,2-高级研发附件,3-设计附件,4-α样品附件,5-销售附件,6-光学研发附件,7-机械研发附件)", example = "1")
    private Integer type;

    @Schema(description = "状态（0-启用，1-禁用）", example = "1")
    private Integer status;

    @Schema(description = "备注", example = "你猜")
    private String remark;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}