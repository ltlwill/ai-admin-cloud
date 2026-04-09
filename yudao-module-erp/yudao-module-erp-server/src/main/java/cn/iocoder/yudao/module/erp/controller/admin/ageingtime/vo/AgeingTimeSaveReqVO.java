package cn.iocoder.yudao.module.erp.controller.admin.ageingtime.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

@Schema(description = "管理后台 - ERP 芯片老化时间新增/修改 Request VO")
@Data
public class AgeingTimeSaveReqVO {

    @Schema(description = "主键id", requiredMode = Schema.RequiredMode.REQUIRED, example = "31985")
    private Long id;

    @Schema(description = "状态", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "状态不能为空")
    private Integer status;

    @Schema(description = "规格型号")
    private String standard;

    @Schema(description = "老化时间(天)")
    private BigDecimal ageingTime;

    @Schema(description = "备注", example = "你猜")
    private String remark;

}