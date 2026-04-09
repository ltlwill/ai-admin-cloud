package cn.iocoder.yudao.module.edu.controller.admin.courseware.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 课件管理 Response VO")
@Data
@ExcelIgnoreUnannotated
public class CoursewareRespVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "825")
    @ExcelProperty("主键")
    private Long id;

    @Schema(description = "课件标题", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("课件标题")
    private String title;

    @Schema(description = "所属分类ID", example = "21860")
    @ExcelProperty("所属分类ID")
    private Long cateId;

    @Schema(description = "所属分类名称", example = "芋艿")
    @ExcelProperty("所属分类名称")
    private String cateName;

    @Schema(description = "文件名称", example = "王五")
    @ExcelProperty("文件名称")
    private String fileName;

    @Schema(description = "文件相对路径")
    @ExcelProperty("文件相对路径")
    private String fileRalePath;

    @Schema(description = "文件绝对路径")
    @ExcelProperty("文件绝对路径")
    private String fileAbsPath;

    @Schema(description = "文件扩展名")
    @ExcelProperty("文件扩展名")
    private String fileExt;

    @Schema(description = "文件连接", example = "https://www.iocoder.cn")
    @ExcelProperty("文件连接")
    private String fileUrl;

    @Schema(description = "文件大小")
    @ExcelProperty("文件大小")
    private Long fileSize;

    @Schema(description = "课件时长")
    @ExcelProperty("课件时长")
    private Integer length;

    @Schema(description = "状态（0-启用，1-禁用）", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @ExcelProperty("状态（0-启用，1-禁用）")
    private Integer status;

    @Schema(description = "备注", example = "你猜")
    @ExcelProperty("备注")
    private String remark;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}