package cn.iocoder.yudao.module.erp.controller.admin.productionbom.dto.bom;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ErpProductionBomDTO {

    @Schema(description = "单据编号", example = "PPBOM0004628")
    @NotNull(message = "单据编号不能为空")
    private String documentNo;

    @Schema(description = "产品编码", example = "DO2AA175")
    private String productCode;

    @Schema(description = "生产订单编号", example = "RMA002734")
    @NotNull(message = "生产订单编号不能为空")
    private String productionOrderNo;

    @Schema(description = "生产订单行号", example = "1")
    private String productionOrderLineNo;

    @Schema(description = "生产订单状态", example = "0-开工，1-完工，2-计划确认，3-结案")
    private String productionOrderStatus;

    @Schema(description = "子项物料编码", example = "DO2AA175")
    private String materialCode;

    @Schema(description = "子项物料名称", example = "X1 Pro 欧版")
    private String subItemMaterialName;

    @Schema(description = "规格型号", example = "X1 Pro-D")
    private String specificationModel;

    @Schema(description = "子项类型", example = "标准件")
    private String subItemType;

    @Schema(description = "分子", example = "0")
    private String numerator;

    @Schema(description = "分母", example = "1")
    @NotNull(message = "单位不能为空")
    private String denominator;

    @Schema(description = "子项单位", example = "如：Pcs、个")
    @NotNull(message = "子项单位不能为空")
    private String subItemUnit;

    @Schema(description = "应发数量", example = "1")
    private String plannedIssueQuantity;

    @Schema(description = "已领数量", example = "1")
    private String issuedQuantity;

    @Schema(description = "单据状态", example = "已审核")
    private String documentStatus;

    @Schema(description = "供料方式", example = "")
    private String materialSupplyMethod;

    @Schema(description = "未领数量", example = "300")
    private String unissuedQuantity;
}
