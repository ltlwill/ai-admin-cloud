package cn.iocoder.yudao.module.erp.controller.admin.laserpatentfiles.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 激光专利文件 Response VO")
@Data
@ExcelIgnoreUnannotated
public class LaserPatentFilesRespVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "2332")
    @ExcelProperty("主键")
    private Long id;

    @Schema(description = "公告编号")
    @ExcelProperty("公告编号")
    private String noticeNo;

    @Schema(description = "文件名称", example = "芋艿")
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

    @Schema(description = "文件大小(字节)")
    @ExcelProperty("文件大小(字节)")
    private Long fileSize;

    @Schema(description = "状态（0-启用，1-禁用）", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @ExcelProperty("状态（0-启用，1-禁用）")
    private Integer status;

    @Schema(description = "备注", example = "你猜")
    @ExcelProperty("备注")
    private String remark;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}