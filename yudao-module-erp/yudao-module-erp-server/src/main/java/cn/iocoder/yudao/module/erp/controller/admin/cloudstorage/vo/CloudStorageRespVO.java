package cn.iocoder.yudao.module.erp.controller.admin.cloudstorage.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 网盘 Response VO")
@Data
@ExcelIgnoreUnannotated
public class CloudStorageRespVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "32460")
    @ExcelProperty("主键")
    private Long id;

    @Schema(description = "文件ID", example = "15392")
    @ExcelProperty("文件ID")
    private Long fileId;

    @Schema(description = "文件名", requiredMode = Schema.RequiredMode.REQUIRED, example = "张三")
    @ExcelProperty("文件名")
    private String fileName;

    @Schema(description = "文件链接", example = "https://www.iocoder.cn")
    @ExcelProperty("文件链接")
    private String fileUrl;

    @Schema(description = "文件后缀")
    @ExcelProperty("文件后缀")
    private String fileExt;

    @Schema(description = "文件大小(字节)")
    @ExcelProperty("文件大小(字节)")
    private Long fileSize;

    @Schema(description = "文件类型(0:文件夹,1:文件)", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @ExcelProperty("文件类型(0:文件夹,1:文件)")
    private Integer fileType;

    @Schema(description = "父文件ID(0:顶层文件夹)", requiredMode = Schema.RequiredMode.REQUIRED, example = "11833")
    @ExcelProperty("父文件ID(0:顶层文件夹)")
    private Long parentId;

    @Schema(description = "父文件名称", example = "张三")
    @ExcelProperty("父文件名称")
    private String parentName;

    @Schema(description = "创建人所属部门ID", example = "6453")
    @ExcelProperty("创建人所属部门ID")
    private Long deptId;

    @Schema(description = "创建人所属部门名称", example = "赵六")
    @ExcelProperty("创建人所属部门名称")
    private String deptName;

    @Schema(description = "文件夹全路径")
    @ExcelProperty("文件夹全路径")
    private String folderFullPath;

    @Schema(description = "状态（0-启用，1-禁用）", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @ExcelProperty("状态（0-启用，1-禁用）")
    private Integer status;

    @Schema(description = "备注", example = "你猜")
    @ExcelProperty("备注")
    private String remark;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @Schema(description = "创建者名称", example = "张三")
    @ExcelProperty("创建者名称")
    private String creatorName;

    @Schema(description = "更新时间")
    @ExcelProperty("更新时间")
    private LocalDateTime updateTime;

    @Schema(description = "更新者名称", example = "张三")
    @ExcelProperty("更新者名称")
    private String updaterName;

    @Schema(description = "删除者ID", example = "11833")
    private String deletedBy;

    @Schema(description = "删除者名称", example = "张三")
    private String deletedName;

    @Schema(description = "删除时间", example = "2022-07-08 07:32:00")
    private String deletedTime;
}