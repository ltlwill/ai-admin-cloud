package cn.iocoder.yudao.module.erp.controller.admin.purchaseinorder.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 采购订单分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class PurchaseInOrderPageReqVO extends PageParam {

    @Schema(description = "单据编号")
    private String no;

    @Schema(description = "采购日期")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] purchaseDate;

    @Schema(description = "供应商")
    private String supplier;

    @Schema(description = "单据状态", example = "2")
    private String documentStatus;

    @Schema(description = "采购组织")
    private String purchasingOrganization;

    @Schema(description = "关闭状态", example = "1")
    private String closeStatus;

    @Schema(description = "物料编码")
    private String materialCode;

    @Schema(description = "物料名称", example = "王五")
    private String materialName;

    @Schema(description = "物料说明", example = "你猜")
    private String materialDescription;

    @Schema(description = "采购单位")
    private String purchaseUnit;

    @Schema(description = "采购数量")
    private String purchaseQuantity;

    @Schema(description = "交货日期")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] deliveryDate;

    @Schema(description = "是否赠品")
    private String isGift;

    @Schema(description = "业务关闭")
    private String businessClosed;

    @Schema(description = "累计收料数量")
    private String accumulatedReceiptQuantity;

    @Schema(description = "剩余收料数量")
    private String remainingReceiptQuantity;

    @Schema(description = "累计入库数量")
    private String accumulatedStockInQuantity;

    @Schema(description = "剩余入库数量")
    private String remainingStockInQuantity;

    @Schema(description = "累计退料数量")
    private String accumulatedReturnQuantity;

    @Schema(description = "关联数量")
    private String associatedQuantity;

    @Schema(description = "应付数量")
    private String payableQuantity;

    @Schema(description = "库存数量")
    private String inventoryQuantity;

    @Schema(description = "委外领料套数", example = "26502")
    private String subcontractingPickSetCount;

}