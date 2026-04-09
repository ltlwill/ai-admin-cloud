package cn.iocoder.yudao.module.erp.controller.admin.productionbom.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import jakarta.validation.constraints.*;

@Schema(description = "管理后台 - 生产用料清单新增/修改 Request VO")
@Data
public class ProductionBomSaveReqVO {

    @Schema(description = "ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "4521")
    private Integer id;

    @Schema(description = "单据编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "单据编号不能为空")
    private String documentNo;

    @Schema(description = "产品编码")
    private String productCode;

    @Schema(description = "生产订单编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "生产订单编号不能为空")
    private String productionOrderNo;

    @Schema(description = "生产订单行号")
    private String productionOrderLineNo;

    @Schema(description = "生产订单 - 状态", example = "2")
    private String productionOrderStatus;

    @Schema(description = "子项物料编码")
    private String subItemMaterialCode;

    @Schema(description = "子项物料名称", example = "王五")
    private String subItemMaterialName;

    @Schema(description = "规格型号")
    private String specificationModel;

    @Schema(description = "子项类型", example = "2")
    private String subItemType;

    @Schema(description = "分子")
    private String numerator;

    @Schema(description = "分母")
    private String denominator;

    @Schema(description = "子项单位", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "子项单位不能为空")
    private String subItemUnit;

    @Schema(description = "应发数量")
    private String plannedIssueQuantity;

    @Schema(description = "已领数量")
    private String issuedQuantity;

    @Schema(description = "单据状态", example = "2")
    private String documentStatus;

    @Schema(description = "供料方式")
    private String materialSupplyMethod;

    @Schema(description = "未领数量")
    private String unissuedQuantity;

}