package cn.iocoder.yudao.module.erp.controller.admin.purchaserequisition.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 采购申请单分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class PurchaseRequisitionPageReqVO extends PageParam {

    @Schema(description = "需求组织")
    private String demandOrganization;

    @Schema(description = "物料编码")
    private String materialCode;

    @Schema(description = "物料名称", example = "赵六")
    private String materialName;

    @Schema(description = "规格型号")
    private String specificationModel;

    @Schema(description = "申请单位")
    private String applyingUnit;

    @Schema(description = "申请数量")
    private String applicationQuantity;

    @Schema(description = "批准数量")
    private String approvedQuantity;

    @Schema(description = "到货日期")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] arrivalDate;

    @Schema(description = "采购组织")
    private String purchasingOrganization;

    @Schema(description = "建议供应商")
    private String suggestedSupplier;

    @Schema(description = "收料组织")
    private String receivingOrganization;

    @Schema(description = "库存单位")
    private String inventoryUnit;

    @Schema(description = "库存单位数量")
    private String inventoryUnitQuantity;

    @Schema(description = "备注")
    private String remarks;

    @Schema(description = "需求部门")
    private String demandDepartment;

    @Schema(description = "即时库存")
    private String immediateInventory;

    @Schema(description = "研发项目")
    private String project;

    @Schema(description = "供应商物料编码")
    private String supplierMaterialCode;

    @Schema(description = "供应商物料名称", example = "张三")
    private String supplierMaterialName;

    @Schema(description = "物料地址")
    private String materialAddress;

}