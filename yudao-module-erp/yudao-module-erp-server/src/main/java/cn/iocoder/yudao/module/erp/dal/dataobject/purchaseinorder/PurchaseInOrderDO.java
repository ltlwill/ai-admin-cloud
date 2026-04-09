package cn.iocoder.yudao.module.erp.dal.dataobject.purchaseinorder;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 采购订单 DO
 *
 * @author 星汉管理员
 */
@TableName("erp_purchase_in_order")
@KeySequence("erp_purchase_in_order_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PurchaseInOrderDO extends BaseDO {

    /**
     * ID
     */
    @TableId
    private Integer id;
    /**
     * 单据编号
     */
    private String no;
    /**
     * 采购日期
     */
    private LocalDateTime purchaseDate;
    /**
     * 供应商
     */
    private String supplier;
    /**
     * 单据状态
     */
    private String documentStatus;
    /**
     * 采购组织
     */
    private String purchasingOrganization;
    /**
     * 关闭状态
     */
    private String closeStatus;
    /**
     * 物料编码
     */
    private String materialCode;
    /**
     * 物料名称
     */
    private String materialName;
    /**
     * 物料说明
     */
    private String materialDescription;
    /**
     * 采购单位
     */
    private String purchaseUnit;
    /**
     * 采购数量
     */
    private String purchaseQuantity;
    /**
     * 交货日期
     */
    private LocalDateTime deliveryDate;
    /**
     * 是否赠品
     */
    private String isGift;
    /**
     * 业务关闭
     */
    private String businessClosed;
    /**
     * 累计收料数量
     */
    private String accumulatedReceiptQuantity;
    /**
     * 剩余收料数量
     */
    private String remainingReceiptQuantity;
    /**
     * 累计入库数量
     */
    private String accumulatedStockInQuantity;
    /**
     * 剩余入库数量
     */
    private String remainingStockInQuantity;
    /**
     * 累计退料数量
     */
    private String accumulatedReturnQuantity;
    /**
     * 关联数量
     */
    private String associatedQuantity;
    /**
     * 应付数量
     */
    private String payableQuantity;
    /**
     * 库存数量
     */
    private String inventoryQuantity;
    /**
     * 委外领料套数
     */
    private String subcontractingPickSetCount;

}