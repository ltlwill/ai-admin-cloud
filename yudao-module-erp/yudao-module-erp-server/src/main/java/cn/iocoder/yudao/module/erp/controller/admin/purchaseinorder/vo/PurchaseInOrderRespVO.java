package cn.iocoder.yudao.module.erp.controller.admin.purchaseinorder.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 采购订单 Response VO")
@Data
@ExcelIgnoreUnannotated
public class PurchaseInOrderRespVO {

    @Schema(description = "ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "4948")
    @ExcelProperty("ID")
    private Integer id;

    @Schema(description = "单据编号")
    @ExcelProperty("单据编号")
    private String no;

    @Schema(description = "采购日期")
    @ExcelProperty("采购日期")
    private LocalDateTime purchaseDate;

    @Schema(description = "供应商")
    @ExcelProperty("供应商")
    private String supplier;

    @Schema(description = "单据状态", example = "2")
    @ExcelProperty("单据状态")
    private String documentStatus;

    @Schema(description = "采购组织")
    @ExcelProperty("采购组织")
    private String purchasingOrganization;

    @Schema(description = "关闭状态", example = "1")
    @ExcelProperty("关闭状态")
    private String closeStatus;

    @Schema(description = "物料编码")
    @ExcelProperty("物料编码")
    private String materialCode;

    @Schema(description = "物料名称", example = "王五")
    @ExcelProperty("物料名称")
    private String materialName;

    @Schema(description = "物料说明", example = "你猜")
    @ExcelProperty("物料说明")
    private String materialDescription;

    @Schema(description = "采购单位")
    @ExcelProperty("采购单位")
    private String purchaseUnit;

    @Schema(description = "采购数量")
    @ExcelProperty("采购数量")
    private String purchaseQuantity;

    @Schema(description = "交货日期")
    @ExcelProperty("交货日期")
    private LocalDateTime deliveryDate;

    @Schema(description = "是否赠品")
    @ExcelProperty("是否赠品")
    private String isGift;

    @Schema(description = "业务关闭")
    @ExcelProperty("业务关闭")
    private String businessClosed;

    @Schema(description = "累计收料数量")
    @ExcelProperty("累计收料数量")
    private String accumulatedReceiptQuantity;

    @Schema(description = "剩余收料数量")
    @ExcelProperty("剩余收料数量")
    private String remainingReceiptQuantity;

    @Schema(description = "累计入库数量")
    @ExcelProperty("累计入库数量")
    private String accumulatedStockInQuantity;

    @Schema(description = "剩余入库数量")
    @ExcelProperty("剩余入库数量")
    private String remainingStockInQuantity;

    @Schema(description = "累计退料数量")
    @ExcelProperty("累计退料数量")
    private String accumulatedReturnQuantity;

    @Schema(description = "关联数量")
    @ExcelProperty("关联数量")
    private String associatedQuantity;

    @Schema(description = "应付数量")
    @ExcelProperty("应付数量")
    private String payableQuantity;

    @Schema(description = "库存数量")
    @ExcelProperty("库存数量")
    private String inventoryQuantity;

    @Schema(description = "委外领料套数", example = "26502")
    @ExcelProperty("委外领料套数")
    private String subcontractingPickSetCount;

}