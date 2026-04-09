package cn.iocoder.yudao.module.erp.controller.admin.outsourcingmateriallist.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import jakarta.validation.constraints.*;

@Schema(description = "管理后台 - 委外用料清单新增/修改 Request VO")
@Data
public class OutsourcingMaterialListSaveReqVO {

    @Schema(description = "ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "25306")
    private Integer id;

    @Schema(description = "单据编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "单据编号不能为空")
    private String no;

    @Schema(description = "产品编码")
    private String productCode;

    @Schema(description = "委外订单编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "委外订单编号不能为空")
    private String outOrderNo;

    @Schema(description = "委外订单行号")
    private String outOrderLineNo;

    @Schema(description = "委外订单状态", example = "1")
    private String outOrderStatus;

    @Schema(description = "子项物料编码", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "子项物料编码不能为空")
    private String subItemMaterialCode;

    @Schema(description = "子项物料名称", example = "赵六")
    private String subItemMaterialName;

    @Schema(description = "规格型号")
    private String specModel;

    @Schema(description = "子项类型", example = "1")
    private String subItemType;

    @Schema(description = "子项单位", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "子项单位不能为空")
    private String subItemUnit;

    @Schema(description = "应发数量")
    private String requiredQuantity;

    @Schema(description = "已领数量")
    private String issuedQuantity;

    @Schema(description = "单据状态", example = "2")
    private String documentStatus;

}