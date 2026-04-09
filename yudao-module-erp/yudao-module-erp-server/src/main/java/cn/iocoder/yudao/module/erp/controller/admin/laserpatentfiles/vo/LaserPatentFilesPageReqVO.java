package cn.iocoder.yudao.module.erp.controller.admin.laserpatentfiles.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 激光专利文件分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class LaserPatentFilesPageReqVO extends PageParam {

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

    @Schema(description = "状态（0-启用，1-禁用）", example = "1")
    private Integer status;

    @Schema(description = "备注", example = "你猜")
    private String remark;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}