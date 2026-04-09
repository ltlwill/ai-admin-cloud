package cn.iocoder.yudao.module.erp.dal.dataobject.purchaserequisition;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 采购申请单 DO
 *
 * @author 星汉管理员
 */
@TableName("erp_purchase_requisition")
@KeySequence("erp_purchase_requisition_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PurchaseRequisitionDO extends BaseDO {

    /**
     * 序号
     */
    @TableId
    private Integer id;
    /**
     * 需求组织
     */
    private String demandOrganization;
    /**
     * 物料编码
     */
    private String materialCode;
    /**
     * 物料名称
     */
    private String materialName;
    /**
     * 规格型号
     */
    private String specificationModel;
    /**
     * 申请单位
     */
    private String applyingUnit;
    /**
     * 申请数量
     */
    private String applicationQuantity;
    /**
     * 批准数量
     */
    private String approvedQuantity;
    /**
     * 到货日期
     */
    private LocalDateTime arrivalDate;
    /**
     * 采购组织
     */
    private String purchasingOrganization;
    /**
     * 建议供应商
     */
    private String suggestedSupplier;
    /**
     * 收料组织
     */
    private String receivingOrganization;
    /**
     * 库存单位
     */
    private String inventoryUnit;
    /**
     * 库存单位数量
     */
    private String inventoryUnitQuantity;
    /**
     * 备注
     */
    private String remarks;
    /**
     * 需求部门
     */
    private String demandDepartment;
    /**
     * 即时库存
     */
    private String immediateInventory;
    /**
     * 研发项目
     */
    private String project;
    /**
     * 供应商物料编码
     */
    private String supplierMaterialCode;
    /**
     * 供应商物料名称
     */
    private String supplierMaterialName;
    /**
     * 物料地址
     */
    private String materialAddress;

}