package cn.iocoder.yudao.module.erp.dal.dataobject.productionbom;

import lombok.*;
import java.util.*;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 生产用料清单 DO
 *
 * @author 星汉管理员
 */
@TableName("erp_production_bom")
@KeySequence("erp_production_bom_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductionBomDO extends BaseDO {

    /**
     * ID
     */
    @TableId
    private Integer id;
    /**
     * 单据编号
     */
    private String documentNo;
    /**
     * 产品编码
     */
    private String productCode;
    /**
     * 生产订单编号
     */
    private String productionOrderNo;
    /**
     * 生产订单行号
     */
    private String productionOrderLineNo;
    /**
     * 生产订单 - 状态
     */
    private String productionOrderStatus;
    /**
     * 子项物料编码
     */
    private String subItemMaterialCode;
    /**
     * 子项物料名称
     */
    private String subItemMaterialName;
    /**
     * 规格型号
     */
    private String specificationModel;
    /**
     * 子项类型
     */
    private String subItemType;
    /**
     * 分子
     */
    private String numerator;
    /**
     * 分母
     */
    private String denominator;
    /**
     * 子项单位
     */
    private String subItemUnit;
    /**
     * 应发数量
     */
    private String plannedIssueQuantity;
    /**
     * 已领数量
     */
    private String issuedQuantity;
    /**
     * 单据状态
     */
    private String documentStatus;
    /**
     * 供料方式
     */
    private String materialSupplyMethod;
    /**
     * 未领数量
     */
    private String unissuedQuantity;

}