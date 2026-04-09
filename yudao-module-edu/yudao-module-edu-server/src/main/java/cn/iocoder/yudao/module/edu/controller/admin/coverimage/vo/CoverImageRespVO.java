package cn.iocoder.yudao.module.edu.controller.admin.coverimage.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 封面图 Response VO")
@Data
@ExcelIgnoreUnannotated
public class CoverImageRespVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "4600")
    @ExcelProperty("主键")
    private Long id;

    @Schema(description = "图片名称", example = "张三")
    @ExcelProperty("图片名称")
    private String imageName;

    @Schema(description = "图片相对路径")
    @ExcelProperty("图片相对路径")
    private String imageRalePath;

    @Schema(description = "图片绝对路径")
    @ExcelProperty("图片绝对路径")
    private String imageAbsPath;

    @Schema(description = "图片扩展名")
    @ExcelProperty("图片扩展名")
    private String imageExt;

    @Schema(description = "图片连接", example = "https://www.iocoder.cn")
    @ExcelProperty("图片连接")
    private String imageUrl;

    @Schema(description = "图片大小(字节)")
    @ExcelProperty("图片大小(字节)")
    private Long imageSize;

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