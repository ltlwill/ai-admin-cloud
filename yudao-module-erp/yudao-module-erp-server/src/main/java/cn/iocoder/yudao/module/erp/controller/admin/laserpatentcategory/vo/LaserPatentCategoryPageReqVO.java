package cn.iocoder.yudao.module.erp.controller.admin.laserpatentcategory.vo;

import lombok.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 激光专利分类信息分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class LaserPatentCategoryPageReqVO extends PageParam {

    @Schema(description = "公告编号")
    private String noticeNo;

    @Schema(description = "标题")
    private String noticeTitle;

    @Schema(description = "申请日")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private String[] applicationDate;

    @Schema(description = "公告日")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private String[] noticeDate;

    @Schema(description = "预估到期日")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private String[] estimatedMaturityDate;

    @Schema(description = "当前申请(专利权)人")
    private String patentee;

    @Schema(description = "IPC分类号")
    private String ipcCategoryNo;

    @Schema(description = "发明人")
    private String inventor;

    @Schema(description = "摘要")
    private String summary;

    @Schema(description = "第一权利要求")
    private String firstClaim;

    @Schema(description = "申请号")
    private String applicationNo;

    @Schema(description = "标题(译)(简体中文)")
    private String noticeTitleZh;

    @Schema(description = "摘要(译)(简体中文)")
    private String summaryZh;

    @Schema(description = "授权日")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private String[] authDate;

    @Schema(description = "法律状态/事件", example = "2")
    private String legalStatus;

    @Schema(description = "分类", example = "王五")
    private String categoryName;

    @Schema(description = "激光器应用分类")
    private String laserApplyCategory;

    @Schema(description = "受理局")
    private String acceptingBureau;

    @Schema(description = "专利价值")
    private String patentValue;

    @Schema(description = "原始申请(专利权)人")
    private String originalPatentee;

    @Schema(description = "状态（0-启用，1-禁用）", example = "1")
    private Integer status;

    @Schema(description = "备注", example = "你猜")
    private String remark;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}