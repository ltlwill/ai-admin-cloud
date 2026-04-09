package cn.iocoder.yudao.module.erp.controller.admin.sale.vo.order;

import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Schema(description = "管理后台 - ERP 销售订单新增/修改 Request VO")
@Data
public class ErpSaleOrderSaveReqVO {

    @Schema(description = "编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "505")
    private Long id;

    @Schema(description = "销售单编号（唯一）", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "销售单编号（唯一）不能为空")
    private String no;

    @Schema(description = "销售状态：0-业务终止 1-正常", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "销售状态：0-业务终止 1-正常不能为空")
    private Integer status;

    @Schema(description = "客户id", example = "1484")
    private Long customerId;

    @Schema(description = "结算账户编号", example = "16212")
    private Long accountId;

    @Schema(description = "销售用户编号", example = "6966")
    private Long saleUserId;

    @Schema(description = "下单时间")
    private String orderTime;

    @Schema(description = "销售数量", requiredMode = Schema.RequiredMode.REQUIRED, example = "16038")
    @NotNull(message = "销售数量不能为空")
    private BigDecimal totalCount;

    @Schema(description = "合计价格，单位：元", requiredMode = Schema.RequiredMode.REQUIRED, example = "23432")
    @NotNull(message = "合计价格，单位：元不能为空")
    private BigDecimal totalPrice;

    @Schema(description = "合计产品价格，单位：元", requiredMode = Schema.RequiredMode.REQUIRED, example = "9641")
    @NotNull(message = "合计产品价格，单位：元不能为空")
    private BigDecimal totalProductPrice;

    @Schema(description = "合计税额，单位：元", requiredMode = Schema.RequiredMode.REQUIRED, example = "30257")
    @NotNull(message = "合计税额，单位：元不能为空")
    private BigDecimal totalTaxPrice;

    @Schema(description = "优惠率，百分比", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "优惠率，百分比不能为空")
    private BigDecimal discountPercent;

    @Schema(description = "优惠金额，单位：元", requiredMode = Schema.RequiredMode.REQUIRED, example = "19947")
    @NotNull(message = "优惠金额，单位：元不能为空")
    private BigDecimal discountPrice;

    @Schema(description = "定金金额，单位：元", requiredMode = Schema.RequiredMode.REQUIRED, example = "10830")
    @NotNull(message = "定金金额，单位：元不能为空")
    private BigDecimal depositPrice;

    @Schema(description = "附件地址", example = "https://www.iocoder.cn")
    private String fileUrl;

    @Schema(description = "备注", example = "你猜")
    private String remark;

    @Schema(description = "销售出库数量", requiredMode = Schema.RequiredMode.REQUIRED, example = "27546")
    @NotNull(message = "销售出库数量不能为空")
    private BigDecimal outCount;

    @Schema(description = "销售退货数量", requiredMode = Schema.RequiredMode.REQUIRED, example = "29299")
    @NotNull(message = "销售退货数量不能为空")
    private BigDecimal returnCount;

    @Schema(description = "销售合同编号")
    private String saleContractNo;

    @Schema(description = "内部订单编号（唯一）")
    private String orderNo;

    @Schema(description = "客户名称", example = "芋艿")
    private String customerName;

    @Schema(description = "客户代码（关联客户表）", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "客户代码（关联客户表）不能为空")
    private String customerCode;

    @Schema(description = "客户原始订单号")
    private String customerOrderNo;

    @Schema(description = "下单类型：1-样品 2-量产 3-补单", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "下单类型：1-样品 2-量产 3-补单不能为空")
    private Integer orderType;

    @Schema(description = "物料编码（关联物料表）", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "物料编码（关联物料表）不能为空")
    private String materialCode;

    @Schema(description = "物料名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "王五")
    @NotEmpty(message = "物料名称不能为空")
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
    private String estimatedDeliveryDate;

    @Schema(description = "计划下单日期")
    private String planDate;

    @Schema(description = "单据状态：0-创建 1-审核中 2-已审核", example = "1")
    private Integer approvalStatus;

    @Schema(description = "金蝶创建人")
    private String kingCreator;

    @Schema(description = "销售员", example = "芋艿")
    private String saleUserName;

    @Schema(description = "含税单价", requiredMode = Schema.RequiredMode.REQUIRED, example = "11698")
    @NotNull(message = "含税单价不能为空")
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

    @Schema(description = "订单清单列表")
    private List<Item> items;

    @Data
    public static class Item {

        @Schema(description = "订单项编号", example = "11756")
        private Long id;

        @Schema(description = "产品编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "3113")
        @NotNull(message = "产品编号不能为空")
        private Long productId;

        @Schema(description = "产品单位单位", requiredMode = Schema.RequiredMode.REQUIRED, example = "3113")
        @NotNull(message = "产品单位单位不能为空")
        private Long productUnitId;

        @Schema(description = "产品单价", example = "100.00")
        private BigDecimal productPrice;

        @Schema(description = "产品数量", requiredMode = Schema.RequiredMode.REQUIRED, example = "100.00")
        @NotNull(message = "产品数量不能为空")
        private BigDecimal count;

        @Schema(description = "税率，百分比", example = "99.88")
        private BigDecimal taxPercent;

        @Schema(description = "备注", example = "随便")
        private String remark;

    }

}