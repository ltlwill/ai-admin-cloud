package cn.iocoder.yudao.module.erp.controller.admin.producelineprocedureatv.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

@Schema(description = "管理后台 - 产线工序ATV工序明细新增/修改 Request VO")
@Data
public class ProduceLineProcedureAtvSaveReqVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "8887")
    private Long id;

    @Schema(description = "车间ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "10895")
    @NotNull(message = "车间ID不能为空")
    private Long shopFloorId;

    @Schema(description = "车间名称", example = "芋艿")
    private String shopFloorName;

    @Schema(description = "产线ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "30282")
    @NotNull(message = "产线ID不能为空")
    private Long produceLineId;

    @Schema(description = "产线名称", example = "芋艿")
    private String produceLineName;

    @Schema(description = "工序ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "27635")
    @NotNull(message = "工序ID不能为空")
    private Long workingProcedureId;

    @Schema(description = "工序名称", example = "赵六")
    private String workingProcedureName;

    @Schema(description = "设备数量")
    private Integer deviceQty;

    @Schema(description = "产品路数")
    private Integer productCircuitQty;

    @Schema(description = "单路工时（S）")
    private BigDecimal singleWorkingHours;

    @Schema(description = "小时产量（路）")
    private BigDecimal hourProduceCircuit;

    @Schema(description = "小时产量（个）")
    private BigDecimal hourProduceQty;

    @Schema(description = "设备日产能(路)")
    private BigDecimal dayProduceCircuit;

    @Schema(description = "设备日产能（个）")
    private BigDecimal dayProduceQty;

    @Schema(description = "设备月产能（路，28D）")
    private BigDecimal monthProduceCircuit;

    @Schema(description = "设备月产能（个，28D）")
    private BigDecimal monthProduceQty;

    @Schema(description = "顺序")
    private Integer sortOrder;

    @Schema(description = "状态（0-启用，1-禁用）", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "状态（0-启用，1-禁用）不能为空")
    private Integer status;

    @Schema(description = "备注", example = "你说的对")
    private String remark;

}