package cn.iocoder.yudao.module.edu.controller.admin.coursecourseware.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 课程与课件关系分页 Request VO")
@Data
@Builder
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class CourseCoursewarePageReqVO extends PageParam {

    @Schema(description = "课程ID", example = "25607")
    private Long courseId;

    @Schema(description = "课件ID", example = "15405")
    private Long coursewareId;

    @Schema(description = "课件名称", example = "15405")
    private String coursewareTitle;

    @Schema(description = "课件链接", example = "15405")
    private String coursewareUrl;

    @Schema(description = "课件类型", example = "15405")
    private String coursewareExt;

    @Schema(description = "顺序")
    private Integer sortOrder;

    @Schema(description = "状态（0-启用，1-禁用）", example = "2")
    private Integer status;

    @Schema(description = "备注", example = "随便")
    private String remark;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}