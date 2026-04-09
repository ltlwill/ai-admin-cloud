package cn.iocoder.yudao.module.edu.controller.admin.coverimage.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 封面图分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class CoverImagePageReqVO extends PageParam {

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

    @Schema(description = "状态（0-启用，1-禁用）", example = "1")
    private Integer status;

    @Schema(description = "备注", example = "你猜")
    private String remark;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}