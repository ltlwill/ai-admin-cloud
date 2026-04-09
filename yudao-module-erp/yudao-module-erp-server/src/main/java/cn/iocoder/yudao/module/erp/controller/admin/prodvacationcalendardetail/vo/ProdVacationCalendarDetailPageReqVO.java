package cn.iocoder.yudao.module.erp.controller.admin.prodvacationcalendardetail.vo;

import lombok.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 生产休假日历明细分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ProdVacationCalendarDetailPageReqVO extends PageParam {

    @Schema(description = "日历ID", example = "32415")
    private Long calendarId;

    @Schema(description = "休假日所属年份")
    private String vacationYear;

    @Schema(description = "休假日所属月份")
    private String vacationMonth;

    @Schema(description = "休假日(每月第几天)")
    private String vacationDay;

    @Schema(description = "休假日")
    private String vacationDate;

    @Schema(description = "休假日时间(时分秒)")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private String[] vacationTime;

    @Schema(description = "状态（0-启用，1-禁用）", example = "2")
    private Integer status;

    @Schema(description = "备注", example = "你猜")
    private String remark;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}