package cn.iocoder.yudao.module.erp.controller.admin.productionbom.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 生产用料清单 Response VO")
@Data
@ExcelIgnoreUnannotated
public class ProductionBomRespVO {

    @Schema(description = "ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "4521")
    @ExcelProperty("ID")
    private Integer id;

    @Schema(description = "单据编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("单据编号")
    private String documentNo;

    @Schema(description = "产品编码")
    @ExcelProperty("产品编码")
    private String productCode;

    @Schema(description = "生产订单编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("生产订单编号")
    private String productionOrderNo;

    @Schema(description = "生产订单行号")
    @ExcelProperty("生产订单行号")
    private String productionOrderLineNo;

    @Schema(description = "生产订单 - 状态", example = "2")
    @ExcelProperty("生产订单 - 状态")
    private String productionOrderStatus;

    @Schema(description = "子项物料编码")
    @ExcelProperty("子项物料编码")
    private String subItemMaterialCode;

    @Schema(description = "子项物料名称", example = "王五")
    @ExcelProperty("子项物料名称")
    private String subItemMaterialName;

    @Schema(description = "规格型号")
    @ExcelProperty("规格型号")
    private String specificationModel;

    @Schema(description = "子项类型", example = "2")
    @ExcelProperty("子项类型")
    private String subItemType;

    @Schema(description = "分子")
    @ExcelProperty("分子")
    private String numerator;

    @Schema(description = "分母")
    @ExcelProperty("分母")
    private String denominator;

    @Schema(description = "子项单位", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("子项单位")
    private String subItemUnit;

    @Schema(description = "应发数量")
    @ExcelProperty("应发数量")
    private String plannedIssueQuantity;

    @Schema(description = "已领数量")
    @ExcelProperty("已领数量")
    private String issuedQuantity;

    @Schema(description = "单据状态", example = "2")
    @ExcelProperty("单据状态")
    private String documentStatus;

    @Schema(description = "供料方式")
    @ExcelProperty("供料方式")
    private String materialSupplyMethod;

    @Schema(description = "未领数量")
    @ExcelProperty("未领数量")
    private String unissuedQuantity;

}