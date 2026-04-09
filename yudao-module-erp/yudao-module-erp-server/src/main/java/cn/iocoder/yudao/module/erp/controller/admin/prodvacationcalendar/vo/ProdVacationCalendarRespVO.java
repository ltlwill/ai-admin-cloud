package cn.iocoder.yudao.module.erp.controller.admin.prodvacationcalendar.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 生产休假日历 Response VO")
@Data
@ExcelIgnoreUnannotated
public class ProdVacationCalendarRespVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "2949")
    @ExcelProperty("主键")
    private Long id;

    @Schema(description = "车间ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "30790")
    @ExcelProperty("车间ID")
    private Long shopFloorId;

    @Schema(description = "产线ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "345")
    @ExcelProperty("产线ID")
    private Long produceLineId;

    @Schema(description = "年份")
    @ExcelProperty("年份")
    private String year;

    @Schema(description = "工作日信息")
    @ExcelProperty("工作日信息")
    private String workDateInfo;

    @Schema(description = "状态（0-启用，1-禁用）", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @ExcelProperty("状态（0-启用，1-禁用）")
    private Integer status;

    @Schema(description = "备注", example = "你说的对")
    @ExcelProperty("备注")
    private String remark;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}