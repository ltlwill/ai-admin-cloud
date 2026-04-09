package cn.iocoder.yudao.module.erp.controller.admin.laserpatentfiles.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import jakarta.validation.constraints.*;

@Schema(description = "管理后台 - 激光专利文件新增/修改 Request VO")
@Data
public class LaserPatentFilesSaveReqVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "2332")
    private Long id;

    @Schema(description = "公告编号")
    private String noticeNo;

    @Schema(description = "文件名称", example = "芋艿")
    private String fileName;

    @Schema(description = "文件相对路径")
    private String fileRalePath;

    @Schema(description = "文件绝对路径")
    private String fileAbsPath;

    @Schema(description = "文件扩展名")
    private String fileExt;

    @Schema(description = "文件连接", example = "https://www.iocoder.cn")
    private String fileUrl;

    @Schema(description = "文件大小(字节)")
    private Long fileSize;

    @Schema(description = "状态（0-启用，1-禁用）", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "状态（0-启用，1-禁用）不能为空")
    private Integer status;

    @Schema(description = "备注", example = "你猜")
    private String remark;

}