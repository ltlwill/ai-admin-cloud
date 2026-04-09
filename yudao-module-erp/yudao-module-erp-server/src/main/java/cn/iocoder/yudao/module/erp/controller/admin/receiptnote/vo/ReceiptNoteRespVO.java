package cn.iocoder.yudao.module.erp.controller.admin.receiptnote.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 收料通知单 Response VO")
@Data
@ExcelIgnoreUnannotated
public class ReceiptNoteRespVO {

    @Schema(description = "ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "364")
    @ExcelProperty("ID")
    private Integer id;

    @Schema(description = "单据编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("单据编号")
    private String no;

    @Schema(description = "收料日期")
    @ExcelProperty("收料日期")
    private LocalDateTime receiptDate;

    @Schema(description = "供应商")
    @ExcelProperty("供应商")
    private String supplier;

    @Schema(description = "收料组织")
    @ExcelProperty("收料组织")
    private String receivingOrganization;

    @Schema(description = "单据状态", example = "1")
    @ExcelProperty("单据状态")
    private String documentStatus;

    @Schema(description = "物料编码")
    @ExcelProperty("物料编码")
    private String materialCode;

    @Schema(description = "物料名称", example = "张三")
    @ExcelProperty("物料名称")
    private String materialName;

    @Schema(description = "收料单位")
    @ExcelProperty("收料单位")
    private String receiptUnit;

    @Schema(description = "交货数量")
    @ExcelProperty("交货数量")
    private String deliveryQuantity;

    @Schema(description = "仓库")
    @ExcelProperty("仓库")
    private String warehouse;

    @Schema(description = "仓位")
    @ExcelProperty("仓位")
    private String storageLocation;

    @Schema(description = "仓位,客户仓,编码")
    @ExcelProperty("仓位,客户仓,编码")
    private String locCustomerWhCode;

    @Schema(description = "仓位,客户仓,名称", example = "芋艿")
    @ExcelProperty("仓位,客户仓,名称")
    private String locCustomerWhName;

    @Schema(description = "仓位,委外仓,编码")
    @ExcelProperty("仓位,委外仓,编码")
    private String locSubcontractWhCode;

    @Schema(description = "仓位,委外仓,名称", example = "李四")
    @ExcelProperty("仓位,委外仓,名称")
    private String locSubcontractWhName;

    @Schema(description = "仓位,成品仓位组,编码")
    @ExcelProperty("仓位,成品仓位组,编码")
    private String locFinishedGroupCode;

    @Schema(description = "仓位,成品仓位组,名称", example = "王五")
    @ExcelProperty("仓位,成品仓位组,名称")
    private String locFinishedGroupName;

    @Schema(description = "仓位,来料不良仓,编码")
    @ExcelProperty("仓位,来料不良仓,编码")
    private String locIncomingDefWhCode;

    @Schema(description = "仓位,来料不良仓,名称", example = "张三")
    @ExcelProperty("仓位,来料不良仓,名称")
    private String locIncomingDefWhName;

    @Schema(description = "仓位,模具仓.编码")
    @ExcelProperty("仓位,模具仓.编码")
    private String locMoldWhCode;

    @Schema(description = "仓位,模具仓,名称", example = "张三")
    @ExcelProperty("仓位,模具仓,名称")
    private String locMoldWhName;

    @Schema(description = "仓位,内部仓库,编码")
    @ExcelProperty("仓位,内部仓库,编码")
    private String locInternalWhCode;

    @Schema(description = "仓位,内部仓库,名称", example = "李四")
    @ExcelProperty("仓位,内部仓库,名称")
    private String locInternalWhName;

    @Schema(description = "仓位,亚马逊仓库,编码")
    @ExcelProperty("仓位,亚马逊仓库,编码")
    private String locAmazonWhCode;

    @Schema(description = "仓位,亚马逊仓库,名称", example = "赵六")
    @ExcelProperty("仓位,亚马逊仓库,名称")
    private String locAmazonWhName;

    @Schema(description = "订单单号")
    @ExcelProperty("订单单号")
    private String orderNumber;

    @Schema(description = "行状态", example = "1")
    @ExcelProperty("行状态")
    private String lineStatus;

    @Schema(description = "供应商送货单号")
    @ExcelProperty("供应商送货单号")
    private String supplierDeliveryNote;

}