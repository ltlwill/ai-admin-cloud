package cn.iocoder.yudao.module.erp.controller.admin.cloudstorage.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import jakarta.validation.constraints.*;

@Schema(description = "管理后台 - 网盘新增/修改 Request VO")
@Data
public class CloudStorageSaveReqVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "32460")
    private Long id;

    @Schema(description = "文件ID", example = "15392")
    private Long fileId;

    @Schema(description = "文件名", requiredMode = Schema.RequiredMode.REQUIRED, example = "张三")
    @NotEmpty(message = "文件名不能为空")
    private String fileName;

    @Schema(description = "文件链接", example = "https://www.iocoder.cn")
    private String fileUrl;

    @Schema(description = "文件后缀")
    private String fileExt;

    @Schema(description = "文件大小(字节)")
    private Long fileSize;

    @Schema(description = "文件类型(0:文件夹,1:文件)", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @NotNull(message = "文件类型(0:文件夹,1:文件)不能为空")
    private Integer fileType;

    @Schema(description = "父文件ID(0:顶层文件夹)", requiredMode = Schema.RequiredMode.REQUIRED, example = "11833")
    @NotNull(message = "父文件ID(0:顶层文件夹)不能为空")
    private Long parentId;

    @Schema(description = "父文件名称", example = "张三")
    private String parentName;

    @Schema(description = "创建人所属部门ID", example = "6453")
    private Long deptId;

    @Schema(description = "创建人所属部门名称", example = "赵六")
    private String deptName;

    @Schema(description = "文件夹全路径")
    private String folderFullPath;

    @Schema(description = "创建者名称", example = "张三")
    private String creatorName;

    @Schema(description = "更新者名称", example = "张三")
    private String updaterName;

    @Schema(description = "删除者ID", example = "11833")
    private String deletedBy;

    @Schema(description = "删除者名称", example = "张三")
    private String deletedName;

    @Schema(description = "删除时间", example = "2022-07-08 07:32:00")
    private String deletedTime;

    @Schema(description = "状态（0-启用，1-禁用）", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
//    @NotNull(message = "状态（0-启用，1-禁用）不能为空")
    private Integer status;

    @Schema(description = "备注", example = "你猜")
    private String remark;

}