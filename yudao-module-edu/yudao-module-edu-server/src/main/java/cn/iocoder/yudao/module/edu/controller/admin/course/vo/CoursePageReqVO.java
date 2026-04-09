package cn.iocoder.yudao.module.edu.controller.admin.course.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 课程管理分页 Request VO")
@Data
@Builder
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class CoursePageReqVO extends PageParam {

    @Schema(description = "课程标题")
    private String title;

    @Schema(description = "所属分类ID", example = "21461")
    private Long cateId;

    @Schema(description = "所属分类名称", example = "李四")
    private String cateName;

    @Schema(description = "封面图", example = "https://www.iocoder.cn")
    private String coverUrl;

    @Schema(description = "课件数量")
    private Integer coursewareQty;

    @Schema(description = "课程时长(秒)")
    private Integer length;

    @Schema(description = "学习进度")
    private Integer learnProgress;

    @Schema(description = "学习人数")
    private Integer learnUserQty;

    @Schema(description = "完成人数")
    private Integer learnCompleteUserQty;

    @Schema(description = "课程状态(0-未发布,1-已发布,2-已结束)", example = "2")
    private Integer courseStatus;

    @Schema(description = "状态（0-启用，1-禁用）", example = "2")
    private Integer status;

    @Schema(description = "备注", example = "你猜")
    private String remark;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}