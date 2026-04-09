package cn.iocoder.yudao.module.erp.controller.admin.sale.vo.order;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - ERP 销售订单分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ErpSaleOrderPageReqVO extends PageParam {

    @Schema(description = "销售单编号（唯一）")
    private String no;

    @Schema(description = "销售状态：0-业务终止 1-正常", example = "1")
    private Integer status;

    @Schema(description = "客户id", example = "1484")
    private Long customerId;

    @Schema(description = "结算账户编号", example = "16212")
    private Long accountId;

    @Schema(description = "销售用户编号", example = "6966")
    private Long saleUserId;

    @Schema(description = "下单时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private String[] orderTime;

    @Schema(description = "销售数量", example = "16038")
    private BigDecimal totalCount;

    @Schema(description = "合计价格，单位：元", example = "23432")
    private BigDecimal totalPrice;

    @Schema(description = "合计产品价格，单位：元", example = "9641")
    private BigDecimal totalProductPrice;

    @Schema(description = "合计税额，单位：元", example = "30257")
    private BigDecimal totalTaxPrice;

    @Schema(description = "优惠率，百分比")
    private BigDecimal discountPercent;

    @Schema(description = "优惠金额，单位：元", example = "19947")
    private BigDecimal discountPrice;

    @Schema(description = "定金金额，单位：元", example = "10830")
    private BigDecimal depositPrice;

    @Schema(description = "附件地址", example = "https://www.iocoder.cn")
    private String fileUrl;

    @Schema(description = "备注", example = "你猜")
    private String remark;

    @Schema(description = "销售出库数量", example = "27546")
    private BigDecimal outCount;

    @Schema(description = "销售退货数量", example = "29299")
    private BigDecimal returnCount;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    @Schema(description = "销售合同编号")
    private String saleContractNo;

    @Schema(description = "内部订单编号（唯一）")
    private String orderNo;

    @Schema(description = "客户名称", example = "芋艿")
    private String customerName;

    @Schema(description = "客户代码（关联客户表）")
    private String customerCode;

    @Schema(description = "客户原始订单号")
    private String customerOrderNo;

    @Schema(description = "下单类型：1-样品 2-量产 3-补单", example = "1")
    private Integer orderType;

    @Schema(description = "物料编码（关联物料表）")
    private String materialCode;

    @Schema(description = "物料名称", example = "王五")
    private String materialName;

    @Schema(description = "规格型号描述")
    private String specModel;

    @Schema(description = "计量单位（如：Pcs、个）")
    private String unit;

    @Schema(description = "出货特殊要求备注")
    private String shipmentNotes;

    @Schema(description = "剩余待交付数量")
    private Integer remainingQty;

    @Schema(description = "客户预估提货日期")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private String[] estimatedDeliveryDate;

    @Schema(description = "计划下单日期")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private String[] planDate;

    @Schema(description = "单据状态：0-创建 1-审核中 2-已审核", example = "1")
    private Integer approvalStatus;

    @Schema(description = "金蝶创建人")
    private String kingCreator;

    @Schema(description = "销售员", example = "芋艿")
    private String saleUserName;

    @Schema(description = "含税单价", example = "9.99")
    private BigDecimal productPrice;

    @Schema(description = "摘要", example = "擦擦擦")
    private String summary;

    @Schema(description = "产品线", example = "9XX")
    private String productLine;

    @Schema(description = "客户物料编码", example = "30005281")
    private String customerMaterialCode;

    @Schema(description = "客户物料名称", example = "10W 915nm 105um 光纤耦合输出半导体激光器")
    private String customerMaterialName;

    @Schema(description = "即时库存", example = "1111")
    private BigDecimal realTimeStock;

    @Schema(description = "单价", example = "9.99")
    private BigDecimal unitPrice;

    @Schema(description = "要货日期", example = "2025/10/1")
    private String requestedDeliveryDate;

    @Schema(description = "关闭状态(0-已关闭,1-正常)", example = "1")
    private Integer closeStatus;

    @Schema(description = "计划交货日期", example = "2025/10/07")
    private String planDeliveryDate;

    @Schema(description = "要货数量", example = "999")
    private BigDecimal requestedDeliveryQty;

    @Schema(description = "要货日期", example = "2025-11-11")
    private String requestedGoodDate;

}