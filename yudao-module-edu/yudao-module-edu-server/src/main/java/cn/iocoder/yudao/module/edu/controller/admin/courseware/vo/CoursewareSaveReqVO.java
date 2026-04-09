package cn.iocoder.yudao.module.edu.controller.admin.courseware.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import jakarta.validation.constraints.*;

@Schema(description = "管理后台 - 课件管理新增/修改 Request VO")
@Data
public class CoursewareSaveReqVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "825")
    private Long id;

    @Schema(description = "课件标题", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "课件标题不能为空")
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

    @Schema(description = "状态（0-启用，1-禁用）", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
//    @NotNull(message = "状态（0-启用，1-禁用）不能为空")
    private Integer status;

    @Schema(description = "备注", example = "你猜")
    private String remark;

}