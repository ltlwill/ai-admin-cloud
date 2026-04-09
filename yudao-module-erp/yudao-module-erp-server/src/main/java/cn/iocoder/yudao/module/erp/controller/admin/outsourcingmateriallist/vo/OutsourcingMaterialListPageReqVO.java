package cn.iocoder.yudao.module.erp.controller.admin.outsourcingmateriallist.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;

@Schema(description = "管理后台 - 委外用料清单分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class OutsourcingMaterialListPageReqVO extends PageParam {

    @Schema(description = "单据编号")
    private String no;

    @Schema(description = "产品编码")
    private String productCode;

    @Schema(description = "委外订单编号")
    private String outOrderNo;

    @Schema(description = "委外订单行号")
    private String outOrderLineNo;

    @Schema(description = "委外订单状态", example = "1")
    private String outOrderStatus;

    @Schema(description = "子项物料编码")
    private String subItemMaterialCode;

    @Schema(description = "子项物料名称", example = "赵六")
    private String subItemMaterialName;

    @Schema(description = "规格型号")
    private String specModel;

    @Schema(description = "子项类型", example = "1")
    private String subItemType;

    @Schema(description = "子项单位")
    private String subItemUnit;

    @Schema(description = "应发数量")
    private String requiredQuantity;

    @Schema(description = "已领数量")
    private String issuedQuantity;

    @Schema(description = "单据状态", example = "2")
    private String documentStatus;

}