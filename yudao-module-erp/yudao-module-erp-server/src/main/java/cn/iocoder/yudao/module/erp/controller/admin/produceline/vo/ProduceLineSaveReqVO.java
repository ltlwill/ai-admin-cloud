package cn.iocoder.yudao.module.erp.controller.admin.produceline.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.math.BigDecimal;

import jakarta.validation.constraints.*;

@Schema(description = "管理后台 - 产线管理新增/修改 Request VO")
@Data
public class ProduceLineSaveReqVO {

    @Schema(description = "编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "25372")
    private Long id;

    @Schema(description = "产线编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "CX1111")
    @NotEmpty(message = "产线编号不能为空")
    private String code;

    @Schema(description = "产线名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "张三")
    @NotEmpty(message = "产线名称不能为空")
    private String name;

    @Schema(description = "车间编号(即erp_shop_floor表ID)", requiredMode = Schema.RequiredMode.REQUIRED, example = "21343")
    @NotNull(message = "车间编号(即erp_shop_floor表ID)不能为空")
    private Long shopFloorId;

    @Schema(description = "状态（0-启用，1-禁用）", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "状态（0-启用，1-禁用）不能为空")
    private Integer status;

    @Schema(description = "生产周期（天）", example = "3")
    private BigDecimal productionCycle;

    @Schema(description = "最小产能(个)", example = "333")
    private BigDecimal minCapacityQty;

    @Schema(description = "最大产能(个)", example = "333")
    private BigDecimal maxCapacityQty;

    @Schema(description = "MES产线编号", example = "X21243")
    private String mesWorkLineCode;

    @Schema(description = "每日壳体数量", example = "333")
    private BigDecimal dailyShellTypeQty;

    @Schema(description = "备注", example = "随便")
    private String remark;

}