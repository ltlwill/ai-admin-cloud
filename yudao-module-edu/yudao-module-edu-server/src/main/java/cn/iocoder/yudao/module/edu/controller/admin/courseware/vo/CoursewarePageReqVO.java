package cn.iocoder.yudao.module.edu.controller.admin.courseware.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 课件管理分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class CoursewarePageReqVO extends PageParam {

    @Schema(description = "课件标题")
    private String title;

    @Schema(description = "所属分类ID", example = "21860")
    private Long cateId;

    @Schema(description = "所属分类名称", example = "芋艿")
    private String cateName;

    @Schema(description = "文件名称", example = "王五")
    private String fileName;

    @Schema(description = "文件相对路径")
    private String fileRalePath;

    @Schema(description = "文件绝对路径")
    private String fileAbsPath;

    @Schema(description = "文件扩展名")
    private String fileExt;

    @Schema(description = "文件连接", example = "https://www.iocoder.cn")
    private String fileUrl;

    @Schema(description = "文件大小")
    private Long fileSize;

    @Schema(description = "课件时长")
    private Integer length;

    @Schema(description = "状态（0-启用，1-禁用）", example = "2")
    private Integer status;

    @Schema(description = "备注", example = "你猜")
    private String remark;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}