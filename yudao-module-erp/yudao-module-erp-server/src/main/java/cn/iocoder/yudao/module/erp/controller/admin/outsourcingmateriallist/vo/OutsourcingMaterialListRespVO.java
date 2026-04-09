package cn.iocoder.yudao.module.erp.controller.admin.outsourcingmateriallist.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 委外用料清单 Response VO")
@Data
@ExcelIgnoreUnannotated
public class OutsourcingMaterialListRespVO {

    @Schema(description = "ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "25306")
    @ExcelProperty("ID")
    private Integer id;

    @Schema(description = "单据编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("单据编号")
    private String no;

    @Schema(description = "产品编码")
    @ExcelProperty("产品编码")
    private String productCode;

    @Schema(description = "委外订单编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("委外订单编号")
    private String outOrderNo;

    @Schema(description = "委外订单行号")
    @ExcelProperty("委外订单行号")
    private String outOrderLineNo;

    @Schema(description = "委外订单状态", example = "1")
    @ExcelProperty("委外订单状态")
    private String outOrderStatus;

    @Schema(description = "子项物料编码", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("子项物料编码")
    private String subItemMaterialCode;

    @Schema(description = "子项物料名称", example = "赵六")
    @ExcelProperty("子项物料名称")
    private String subItemMaterialName;

    @Schema(description = "规格型号")
    @ExcelProperty("规格型号")
    private String specModel;

    @Schema(description = "子项类型", example = "1")
    @ExcelProperty("子项类型")
    private String subItemType;

    @Schema(description = "子项单位", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("子项单位")
    private String subItemUnit;

    @Schema(description = "应发数量")
    @ExcelProperty("应发数量")
    private String requiredQuantity;

    @Schema(description = "已领数量")
    @ExcelProperty("已领数量")
    private String issuedQuantity;

    @Schema(description = "单据状态", example = "2")
    @ExcelProperty("单据状态")
    private String documentStatus;

}