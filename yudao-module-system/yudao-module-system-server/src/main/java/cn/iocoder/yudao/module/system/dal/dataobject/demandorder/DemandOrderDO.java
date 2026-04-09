package cn.iocoder.yudao.module.system.dal.dataobject.demandorder;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 需求订单 DO
 *
 * @author 星汉管理员
 */
@TableName("system_demand_order")
@KeySequence("system_demand_order_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DemandOrderDO extends BaseDO {

    /**
     * 主键ID
     */
    @TableId
    private Long id;
    /**
     * 订单编号
     */
    private String orderNo;
    /**
     * 物料名称
     */
    private String materialName;
    /**
     * 物料编码
     */
    private String materialCode;
    /**
     * 客户名称
     */
    private String customerName;
    /**
     * 客户编码
     */
    private String customerCode;
    /**
     * 订单交期
     */
    private String orderDeliveryDate;
    /**
     * 产品数量
     */
    private Integer productQty;
    /**
     * 实际库存
     */
    private Integer realInventoryQty;
    /**
     * 订单状态
     */
    private Integer orderStatus;
    /**
     * 计划开始时间
     */
    private String planStartTime;
    /**
     * 计划结束时间
     */
    private String planEndTime;
    /**
     * 交期差异天数
     */
    private Integer deliveryDiffDays;
    /**
     * 订单进度
     */
    private Double orderProgress;
    /**
     * 订单优先级
     */
    private Integer orderPriority;
    /**
     * 数据来源
     */
    private String dataSource;
}