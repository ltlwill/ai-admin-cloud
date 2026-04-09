package cn.iocoder.yudao.module.erp.controller.admin.prodvacationcalendardetail.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 生产休假日历明细 Response VO")
@Data
@ExcelIgnoreUnannotated
public class ProdVacationCalendarDetailRespVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "1794")
    @ExcelProperty("主键")
    private Long id;

    @Schema(description = "日历ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "32415")
    @ExcelProperty("日历ID")
    private Long calendarId;

    @Schema(description = "休假日所属年份")
    @ExcelProperty("休假日所属年份")
    private String vacationYear;

    @Schema(description = "休假日所属月份")
    @ExcelProperty("休假日所属月份")
    private String vacationMonth;

    @Schema(description = "休假日（每月第几天）")
    @ExcelProperty("休假日（每月第几天）")
    private String vacationDay;

    @Schema(description = "休假日")
    @ExcelProperty("休假日")
    private String vacationDate;

    @Schema(description = "休假日时间(时分秒)")
    @ExcelProperty("休假日时间(时分秒)")
    private String vacationTime;

    @Schema(description = "状态（0-启用，1-禁用）", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @ExcelProperty("状态（0-启用，1-禁用）")
    private Integer status;

    @Schema(description = "备注", example = "你猜")
    @ExcelProperty("备注")
    private String remark;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}