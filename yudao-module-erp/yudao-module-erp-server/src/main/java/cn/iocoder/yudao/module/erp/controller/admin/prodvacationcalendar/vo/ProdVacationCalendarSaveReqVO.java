package cn.iocoder.yudao.module.erp.controller.admin.prodvacationcalendar.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import jakarta.validation.constraints.*;

@Schema(description = "管理后台 - 生产休假日历新增/修改 Request VO")
@Data
public class ProdVacationCalendarSaveReqVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "2949")
    private Long id;

    @Schema(description = "车间ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "30790")
    @NotNull(message = "车间ID不能为空")
    private Long shopFloorId;

    @Schema(description = "产线ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "345")
    @NotNull(message = "产线ID不能为空")
    private Long produceLineId;

    @Schema(description = "年份")
    private String year;

    @Schema(description = "工作日信息")
    private String workDateInfo;

    @Schema(description = "状态（0-启用，1-禁用）", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
//    @NotNull(message = "状态（0-启用，1-禁用）不能为空")
    private Integer status;

    @Schema(description = "备注", example = "你说的对")
    private String remark;

}