package cn.iocoder.yudao.module.system.dal.dataobject.saleorder;

import lombok.*;

import java.time.LocalDate;
import java.util.*;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 销售订单主 DO
 *
 * @author 星汉管理员
 */
@TableName("system_sale_order")
@KeySequence("system_sale_order_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SaleOrderDO extends BaseDO {

    /**
     * 主键ID
     */
    @TableId
    private Integer id;
    /**
     * 系统编号（唯一）
     */
    private String serialNo;
    /**
     * 关联的生产计划单编号
     */
    private String productionPlanNo;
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
     * 客户订单数量
     */
    private Integer orderQty;
    /**
     * 计划下单数量
     */
    private Integer planQty;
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
     * 审批状态：0-待提交 1-审核中 2-已通过 3-已拒绝
     */
    private Integer approvalStatus;
    /**
     * 通用备注信息
     */
    private String generalNotes;
    /**
     * 租户id
     */
    private Integer tenantId;
}