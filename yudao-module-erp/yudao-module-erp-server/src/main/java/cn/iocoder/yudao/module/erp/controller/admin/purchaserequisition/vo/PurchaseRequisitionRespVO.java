package cn.iocoder.yudao.module.erp.controller.admin.purchaserequisition.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 采购申请单 Response VO")
@Data
@ExcelIgnoreUnannotated
public class PurchaseRequisitionRespVO {

    @Schema(description = "序号", requiredMode = Schema.RequiredMode.REQUIRED, example = "6526")
    @ExcelProperty("序号")
    private Integer id;

    @Schema(description = "需求组织", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("需求组织")
    private String demandOrganization;

    @Schema(description = "物料编码", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("物料编码")
    private String materialCode;

    @Schema(description = "物料名称", example = "赵六")
    @ExcelProperty("物料名称")
    private String materialName;

    @Schema(description = "规格型号")
    @ExcelProperty("规格型号")
    private String specificationModel;

    @Schema(description = "申请单位", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("申请单位")
    private String applyingUnit;

    @Schema(description = "申请数量")
    @ExcelProperty("申请数量")
    private String applicationQuantity;

    @Schema(description = "批准数量")
    @ExcelProperty("批准数量")
    private String approvedQuantity;

    @Schema(description = "到货日期")
    @ExcelProperty("到货日期")
    private LocalDateTime arrivalDate;

    @Schema(description = "采购组织", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("采购组织")
    private String purchasingOrganization;

    @Schema(description = "建议供应商")
    @ExcelProperty("建议供应商")
    private String suggestedSupplier;

    @Schema(description = "收料组织")
    @ExcelProperty("收料组织")
    private String receivingOrganization;

    @Schema(description = "库存单位", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("库存单位")
    private String inventoryUnit;

    @Schema(description = "库存单位数量")
    @ExcelProperty("库存单位数量")
    private String inventoryUnitQuantity;

    @Schema(description = "备注")
    @ExcelProperty("备注")
    private String remarks;

    @Schema(description = "需求部门", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("需求部门")
    private String demandDepartment;

    @Schema(description = "即时库存")
    @ExcelProperty("即时库存")
    private String immediateInventory;

    @Schema(description = "研发项目", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("研发项目")
    private String project;

    @Schema(description = "供应商物料编码")
    @ExcelProperty("供应商物料编码")
    private String supplierMaterialCode;

    @Schema(description = "供应商物料名称", example = "张三")
    @ExcelProperty("供应商物料名称")
    private String supplierMaterialName;

    @Schema(description = "物料地址")
    @ExcelProperty("物料地址")
    private String materialAddress;

}