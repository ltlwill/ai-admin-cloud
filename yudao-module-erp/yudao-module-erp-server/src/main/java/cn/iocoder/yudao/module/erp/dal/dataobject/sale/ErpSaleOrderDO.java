package cn.iocoder.yudao.module.erp.dal.dataobject.sale;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.math.BigDecimal;

import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * ERP 销售订单 DO
 *
 * @author 星汉管理员
 */
@TableName("erp_sale_order")
@KeySequence("erp_sale_order_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ErpSaleOrderDO extends BaseDO {

    /**
     * 编号
     */
    @TableId
    private Long id;
    /**
     * 销售单编号（唯一）
     */
    private String no;
    /**
     * 销售状态：0-业务终止 1-正常
     */
    private Integer status;
    /**
     * 客户id
     */
    private Long customerId;
    /**
     * 结算账户编号
     */
    private Long accountId;
    /**
     * 销售用户编号
     */
    private Long saleUserId;
    /**
     * 下单时间
     */
    private String orderTime;
    /**
     * 销售数量
     */
    private BigDecimal totalCount;
    /**
     * 合计价格，单位：元
     */
    private BigDecimal totalPrice;
    /**
     * 合计产品价格，单位：元
     */
    private BigDecimal totalProductPrice;
    /**
     * 合计税额，单位：元
     */
    private BigDecimal totalTaxPrice;
    /**
     * 优惠率，百分比
     */
    private BigDecimal discountPercent;
    /**
     * 优惠金额，单位：元
     */
    private BigDecimal discountPrice;
    /**
     * 定金金额，单位：元
     */
    private BigDecimal depositPrice;
    /**
     * 附件地址
     */
    private String fileUrl;
    /**
     * 备注
     */
    private String remark;
    /**
     * 销售出库数量
     */
    private BigDecimal outCount;
    /**
     * 销售退货数量
     */
    private BigDecimal returnCount;
    /**
     * 销售合同编号
     */
    private String saleContractNo;
    /**
     * 内部订单编号（唯一）
     */
    private String orderNo;
    /**
     * 客户名称
     */
    private String customerName;
    /**
     * 客户代码（关联客户表）
     */
    private String customerCode;
    /**
     * 客户原始订单号
     */
    private String customerOrderNo;
    /**
     * 下单类型：1-样品 2-量产 3-补单
     */
    private Integer orderType;
    /**
     * 物料编码（关联物料表）
     */
    private String materialCode;
    /**
     * 物料名称
     */
    private String materialName;
    /**
     * 规格型号描述
     */
    private String specModel;
    /**
     * 计量单位（如：Pcs、个）
     */
    private String unit;
    /**
     * 出货特殊要求备注
     */
    private String shipmentNotes;
    /**
     * 剩余待交付数量
     */
    private Integer remainingQty;
    /**
     * 客户预估提货日期
     */
    private String estimatedDeliveryDate;
    /**
     * 计划下单日期
     */
    private String planDate;
    /**
     * 单据状态：0-创建 1-审核中 2-已审核
     */
    private Integer approvalStatus;
    /**
     * 金蝶创建人
     */
    private String kingCreator;
    /**
     * 销售员
     */
    private String saleUserName;
    /**
     * 含税单价
     */
    private BigDecimal productPrice;

    /**
     * 摘要
     */
    private String summary;
    /**
     * 产品线
     */
    private String productLine;
    /**
     * 客户物料编码
     */
    private String customerMaterialCode;
    /**
     * 客户物料名称
     */
    private String customerMaterialName;
    /**
     * 即时库存
     */
    private BigDecimal realTimeStock;
    /**
     * 单价
     */
    private BigDecimal unitPrice;
    /**
     * 要货日期
     */
    private String requestedDeliveryDate;

    /**
     * 关闭状态：0-已关闭 1-正常
     */
    private Integer closeStatus;

    /**
     *  计划交货日期
     */
    private String planDeliveryDate;

    /**
     * 要货数量
     */
    private BigDecimal requestedDeliveryQty;
    /**
     * 录入ID
     */
    private String entryid;
    /**
     * 要货日期
     */
    private String requestedGoodDate;

}