package cn.iocoder.yudao.module.erp.controller.admin.prodvacationcalendardetail.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import jakarta.validation.constraints.*;

@Schema(description = "管理后台 - 生产休假日历明细新增/修改 Request VO")
@Data
public class ProdVacationCalendarDetailSaveReqVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "1794")
    private Long id;

    @Schema(description = "日历ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "32415")
    @NotNull(message = "日历ID不能为空")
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
    private String vacationTime;

    @Schema(description = "状态（0-启用，1-禁用）", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
//    @NotNull(message = "状态（0-启用，1-禁用）不能为空")
    private Integer status;

    @Schema(description = "备注", example = "你猜")
    private String remark;

}