package cn.iocoder.yudao.module.erp.dal.dataobject.receiptnote;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 收料通知单 DO
 *
 * @author 星汉管理员
 */
@TableName("erp_receipt_note")
@KeySequence("erp_receipt_note_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ReceiptNoteDO extends BaseDO {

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
     * 收料日期
     */
    private LocalDateTime receiptDate;
    /**
     * 供应商
     */
    private String supplier;
    /**
     * 收料组织
     */
    private String receivingOrganization;
    /**
     * 单据状态
     */
    private String documentStatus;
    /**
     * 物料编码
     */
    private String materialCode;
    /**
     * 物料名称
     */
    private String materialName;
    /**
     * 收料单位
     */
    private String receiptUnit;
    /**
     * 交货数量
     */
    private String deliveryQuantity;
    /**
     * 仓库
     */
    private String warehouse;
    /**
     * 仓位
     */
    private String storageLocation;
    /**
     * 仓位,客户仓,编码
     */
    private String locCustomerWhCode;
    /**
     * 仓位,客户仓,名称
     */
    private String locCustomerWhName;
    /**
     * 仓位,委外仓,编码
     */
    private String locSubcontractWhCode;
    /**
     * 仓位,委外仓,名称
     */
    private String locSubcontractWhName;
    /**
     * 仓位,成品仓位组,编码
     */
    private String locFinishedGroupCode;
    /**
     * 仓位,成品仓位组,名称
     */
    private String locFinishedGroupName;
    /**
     * 仓位,来料不良仓,编码
     */
    private String locIncomingDefWhCode;
    /**
     * 仓位,来料不良仓,名称
     */
    private String locIncomingDefWhName;
    /**
     * 仓位,模具仓.编码
     */
    private String locMoldWhCode;
    /**
     * 仓位,模具仓,名称
     */
    private String locMoldWhName;
    /**
     * 仓位,内部仓库,编码
     */
    private String locInternalWhCode;
    /**
     * 仓位,内部仓库,名称
     */
    private String locInternalWhName;
    /**
     * 仓位,亚马逊仓库,编码
     */
    private String locAmazonWhCode;
    /**
     * 仓位,亚马逊仓库,名称
     */
    private String locAmazonWhName;
    /**
     * 订单单号
     */
    private String orderNumber;
    /**
     * 行状态
     */
    private String lineStatus;
    /**
     * 供应商送货单号
     */
    private String supplierDeliveryNote;

}