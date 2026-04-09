package cn.iocoder.yudao.module.erp.controller.admin.productionplanorderkit.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

@Schema(description = "管理后台 - 生产计划单齐套新增/修改 Request VO")
@Data
public class ProductionPlanOrderKitSaveReqVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "15760")
    private Long id;

    @Schema(description = "计划单表ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "6409")
//    @NotNull(message = "计划单表ID不能为空")
    private Long planOrderId;

    @Schema(description = "生产计划单编号")
    private String productionPlanNo;

    @Schema(description = "订单编号")
    private String orderNo;

    @Schema(description = "物料编码", requiredMode = Schema.RequiredMode.REQUIRED)
//    @NotEmpty(message = "物料编码不能为空")
    private String materialCode;

    @Schema(description = "物料名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "王五")
//    @NotEmpty(message = "物料名称不能为空")
    private String materialName;

    @Schema(description = "规格型号描述")
    private String specModel;

    @Schema(description = "齐套数量")
    private BigDecimal kittedQty;

    @Schema(description = "上线时间")
    private String kittedTime;

    @Schema(description = "状态（0-启用，1-禁用）", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
//    @NotNull(message = "状态（0-启用，1-禁用）不能为空")
    private Integer status;

    @Schema(description = "备注", example = "你猜")
    private String remark;

}