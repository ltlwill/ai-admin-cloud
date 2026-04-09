package cn.iocoder.yudao.module.edu.controller.admin.coverimage.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import jakarta.validation.constraints.*;

@Schema(description = "管理后台 - 封面图新增/修改 Request VO")
@Data
public class CoverImageSaveReqVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "4600")
    private Long id;

    @Schema(description = "图片名称", example = "张三")
    private String imageName;

    @Schema(description = "图片相对路径")
    private String imageRalePath;

    @Schema(description = "图片绝对路径")
    private String imageAbsPath;

    @Schema(description = "图片扩展名")
    private String imageExt;

    @Schema(description = "图片连接", example = "https://www.iocoder.cn")
    private String imageUrl;

    @Schema(description = "图片大小(字节)")
    private Long imageSize;

    @Schema(description = "状态（0-启用，1-禁用）", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
//    @NotNull(message = "状态（0-启用，1-禁用）不能为空")
    private Integer status;

    @Schema(description = "备注", example = "你猜")
    private String remark;

}