package cn.iocoder.yudao.module.erp.controller.admin.produceline.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

import java.io.Serializable;
import java.math.BigDecimal;

@Schema(description = "管理后台 - 产线产能VO")
@Data
@ToString(callSuper = true)
public class ProduceLineCapacityVO implements Cloneable, Serializable {

    @Schema(description = "车间ID", example = "21343")
    private Long shopFloorId;
    @Schema(description = "车间名称", example = "B4三楼")
    private String shopFloorName;
    @Schema(description = "产线ID", example = "1111")
    private Long produceLineId;
    @Schema(description = "产线编号", example = "B4L3-SALP-4#")
    private String produceLineCode;
    @Schema(description = "产线名称", example = "B4三楼差异化和自动化4#")
    private String produceLineName;
    @Schema(description = "产线ID", example = "21343")
    private Long workingProcedureId;
    @Schema(description = "产线名称", example = "垫片点胶(半自动)")
    private String workingProcedureName;
    @Schema(description = "日产能(个)", example = "100")
    private Double dayCapacityQty;
    @Schema(description = "月产能(个)", example = "100")
    private Double monthCapacityQty;
    @Schema(description = "日产能(路)", example = "1080")
    private Double dayCapacityCircuit;
    @Schema(description = "月产能(路)", example = "10056")
    private Double monthCapacityCircuit;
    @Schema(description = "产品路数)", example = "6")
    private Integer productCircuitQty;
    @Schema(description = "MES产线编号", example = "X21243")
    private String mesWorkLineCode;
    @Schema(description = "每日壳体数量", example = "333")
    private BigDecimal dailyShellTypeQty;
}
