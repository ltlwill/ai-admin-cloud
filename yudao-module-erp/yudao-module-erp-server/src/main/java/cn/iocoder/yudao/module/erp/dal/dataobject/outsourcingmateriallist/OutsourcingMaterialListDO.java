package cn.iocoder.yudao.module.erp.dal.dataobject.outsourcingmateriallist;

import lombok.*;
import java.util.*;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 委外用料清单 DO
 *
 * @author 星汉管理员
 */
@TableName("erp_outsourcing_material_list")
@KeySequence("erp_outsourcing_material_list_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OutsourcingMaterialListDO extends BaseDO {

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
     * 产品编码
     */
    private String productCode;
    /**
     * 委外订单编号
     */
    private String outOrderNo;
    /**
     * 委外订单行号
     */
    private String outOrderLineNo;
    /**
     * 委外订单状态
     */
    private String outOrderStatus;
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
    private String specModel;
    /**
     * 子项类型
     */
    private String subItemType;
    /**
     * 子项单位
     */
    private String subItemUnit;
    /**
     * 应发数量
     */
    private String requiredQuantity;
    /**
     * 已领数量
     */
    private String issuedQuantity;
    /**
     * 单据状态
     */
    private String documentStatus;

}