package cn.iocoder.yudao.module.erp.controller.admin.sale.vo.order;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - ERP 销售订单 Response VO")
@Data
@ExcelIgnoreUnannotated
public class ErpSaleOrderRespVO {

    @Schema(description = "编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "505")
    @ExcelProperty("编号")
    private Long id;

    @Schema(description = "销售单编号（唯一）", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("销售单编号（唯一）")
    private String no;

    @Schema(description = "销售状态：0-业务终止 1-正常", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @ExcelProperty("销售状态：0-业务终止 1-正常")
    private Integer status;

    @Schema(description = "客户id", example = "1484")
    @ExcelProperty("客户id")
    private Long customerId;

    @Schema(description = "结算账户编号", example = "16212")
    @ExcelProperty("结算账户编号")
    private Long accountId;

    @Schema(description = "销售用户编号", example = "6966")
    @ExcelProperty("销售用户编号")
    private Long saleUserId;

    @Schema(description = "下单时间")
    @ExcelProperty("下单时间")
    private String orderTime;

    @Schema(description = "销售数量", requiredMode = Schema.RequiredMode.REQUIRED, example = "16038")
    @ExcelProperty("销售数量")
    private BigDecimal totalCount;

    @Schema(description = "合计价格，单位：元", requiredMode = Schema.RequiredMode.REQUIRED, example = "23432")
    @ExcelProperty("合计价格，单位：元")
    private BigDecimal totalPrice;

    @Schema(description = "合计产品价格，单位：元", requiredMode = Schema.RequiredMode.REQUIRED, example = "9641")
    @ExcelProperty("合计产品价格，单位：元")
    private BigDecimal totalProductPrice;

    @Schema(description = "合计税额，单位：元", requiredMode = Schema.RequiredMode.REQUIRED, example = "30257")
    @ExcelProperty("合计税额，单位：元")
    private BigDecimal totalTaxPrice;

    @Schema(description = "优惠率，百分比", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("优惠率，百分比")
    private BigDecimal discountPercent;

    @Schema(description = "优惠金额，单位：元", requiredMode = Schema.RequiredMode.REQUIRED, example = "19947")
    @ExcelProperty("优惠金额，单位：元")
    private BigDecimal discountPrice;

    @Schema(description = "定金金额，单位：元", requiredMode = Schema.RequiredMode.REQUIRED, example = "10830")
    @ExcelProperty("定金金额，单位：元")
    private BigDecimal depositPrice;

    @Schema(description = "附件地址", example = "https://www.iocoder.cn")
    @ExcelProperty("附件地址")
    private String fileUrl;

    @Schema(description = "备注", example = "你猜")
    @ExcelProperty("备注")
    private String remark;

    @Schema(description = "销售出库数量", requiredMode = Schema.RequiredMode.REQUIRED, example = "27546")
    @ExcelProperty("销售出库数量")
    private BigDecimal outCount;

    @Schema(description = "销售退货数量", requiredMode = Schema.RequiredMode.REQUIRED, example = "29299")
    @ExcelProperty("销售退货数量")
    private BigDecimal returnCount;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @Schema(description = "销售合同编号")
    @ExcelProperty("销售合同编号")
    private String saleContractNo;

    @Schema(description = "内部订单编号（唯一）")
    @ExcelProperty("内部订单编号（唯一）")
    private String orderNo;

    @Schema(description = "客户名称", example = "芋艿")
    @ExcelProperty("客户名称")
    private String customerName;

    @Schema(description = "客户代码（关联客户表）", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("客户代码（关联客户表）")
    private String customerCode;

    @Schema(description = "客户原始订单号")
    @ExcelProperty("客户原始订单号")
    private String customerOrderNo;

    @Schema(description = "下单类型：1-样品 2-量产 3-补单", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @ExcelProperty("下单类型：1-样品 2-量产 3-补单")
    private Integer orderType;

    @Schema(description = "物料编码（关联物料表）", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("物料编码（关联物料表）")
    private String materialCode;

    @Schema(description = "物料名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "王五")
    @ExcelProperty("物料名称")
    private String materialName;

    @Schema(description = "规格型号描述")
    @ExcelProperty("规格型号描述")
    private String specModel;

    @Schema(description = "计量单位（如：Pcs、个）")
    @ExcelProperty("计量单位（如：Pcs、个）")
    private String unit;

    @Schema(description = "出货特殊要求备注")
    @ExcelProperty("出货特殊要求备注")
    private String shipmentNotes;

    @Schema(description = "剩余待交付数量")
    @ExcelProperty("剩余待交付数量")
    private Integer remainingQty;

    @Schema(description = "客户预估提货日期")
    @ExcelProperty("客户预估提货日期")
    private String estimatedDeliveryDate;

    @Schema(description = "计划下单日期")
    @ExcelProperty("计划下单日期")
    private String planDate;

    @Schema(description = "单据状态：0-创建 1-审核中 2-已审核", example = "1")
    @ExcelProperty("单据状态：0-创建 1-审核中 2-已审核")
    private Integer approvalStatus;

    @Schema(description = "金蝶创建人")
    @ExcelProperty("金蝶创建人")
    private String kingCreator;

    @Schema(description = "销售员", example = "芋艿")
    @ExcelProperty("销售员")
    private String saleUserName;

    @Schema(description = "含税单价", requiredMode = Schema.RequiredMode.REQUIRED, example = "11698")
    @ExcelProperty("含税单价")
    private BigDecimal productPrice;

    @Schema(description = "摘要", example = "擦擦擦")
    @ExcelProperty("摘要")
    private String summary;

    @Schema(description = "产品线", example = "9XX")
    @ExcelProperty("产品线")
    private String productLine;

    @Schema(description = "客户物料编码", example = "30005281")
    @ExcelProperty("客户物料编码")
    private String customerMaterialCode;

    @Schema(description = "客户物料名称", example = "10W 915nm 105um 光纤耦合输出半导体激光器")
    @ExcelProperty("客户物料名称")
    private String customerMaterialName;

    @Schema(description = "即时库存", example = "1111")
    @ExcelProperty("即时库存")
    private BigDecimal realTimeStock;

    @Schema(description = "单价", example = "9.99")
    @ExcelProperty("单价")
    private BigDecimal unitPrice;

    @Schema(description = "要货日期", example = "2025/10/1")
//    @ExcelProperty("要货日期")
    private String requestedDeliveryDate;

    @Schema(description = "要货日期", example = "2025-11-11")
    @ExcelProperty("要货日期")
    private String requestedGoodDate;

    @Schema(description = "关闭状态(0-已关闭,1-正常)", example = "1")
    @ExcelProperty("关闭状态(0-已关闭,1-正常)")
    private Integer closeStatus;

    @Schema(description = "要货日期", example = "2025/10/07")
    @ExcelProperty("计划交货日期")
    private String planDeliveryDate;

    @Schema(description = "要货数量", example = "999")
    @ExcelProperty("要货数量")
    private BigDecimal requestedDeliveryQty;


}