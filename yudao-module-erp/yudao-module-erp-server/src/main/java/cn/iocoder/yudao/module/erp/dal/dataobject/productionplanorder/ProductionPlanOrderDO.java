package cn.iocoder.yudao.module.erp.dal.dataobject.productionplanorder;

import lombok.*;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

import java.math.BigDecimal;

/**
 * 销售订单主 DO
 *
 * @author 星汉管理员
 */
@TableName("erp_production_plan_order")
@KeySequence("erp_production_plan_order_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductionPlanOrderDO extends BaseDO {
    public static final int DEFAULT_PLAN_ORDER_MIN_SCHEDULE_PERIOD = 4;
    public static final int ERP_PLAN_ORDER_SCHEDULE_MONTH = 3;
    /**
     * 主键ID
     */
    @TableId
    private Long id;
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
     * 订单状态 订单状态(0-未排产,1-已排产,2-生产中,3-已完成,4-已终止)
     */
    private Integer orderStatus;

    /**
     * crm订单id
     */
    private Long crmId;


    /**
     * 下单时间
     */
    private String orderTime;

    /**
     * 销售员
     */
    private String saleUserName;

    /**
     * 业务终止状态：0-业务终止 1-正常
     */
    private Integer status;

    /**
     * 关闭状态(0-已关闭,1-正常)
     */
    private Integer closeStatus;

    /**
     * 销售数量
     */
    private BigDecimal totalCount;

    /**
     * 合计产品价格，单位：元
     */
    private BigDecimal totalProductPrice;

    /**
     * 合计税额，单位：元
     */
    private BigDecimal totalTaxPrice;

    /**
     * 摘要
     */
    private String summary;

    /**
     * 累计出库数量
     */
    private BigDecimal outCount;

    /**
     * 累计退货数量
     */
    private BigDecimal returnCount;

    /**
     * 金蝶创建人
     */
    private String kingCreator;

    /**
     * 销售合同编号
     */
    private String saleContractNo;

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
     * 计划交货日期
     */
    private String planDeliveryDate;

    /**
     * 要货数量
     */
    private BigDecimal requestedDeliveryQty;
    /**
     * 优先级
     */
    private Integer priority;
    /**
     * 排产数量
     */
    private BigDecimal scheduledQty;
    /**
     * 齐套数量
     */
    private BigDecimal kittedQty;
    /**
     * 上线时间
     */
    private String onlineTime;
    /**
     *  产出时间
     */
    private String outputTime;

    /**
     * 数据类型(0-ERP同步,1-手动录入)
     */
    private Short dataType;

    /**
     * 车间ID
     */
    private Long workshopId;

    /**
     * 产线ID
     */
    private Long produceLineId;
    /**
     * 是否排产(0-不排产,1-排产)
     */
    private Integer scheduleState;

    /**
     * 手动库存
     */
    private BigDecimal manualStock;

    /**
     * 录入ID
     */
    private String entryid;
    /**
     * 要货日期
     */
    private String requestedGoodDate;

    public final static class DataType {
        public static final Short ERP_SYNC = 0;     // ERP同步
        public static final Short MANUAL_ENTRY = 1; // 手动录入
    }

    public final static class OrderStatus {
        public static final int UN_SCHEDULE = 0;        // 未排产
        public static final Integer SCHEDULED = 1;      // 已排产
        public static final Integer IN_PRODUCTION = 2;  // 生产中
        public static final Integer COMPLETED = 3;      // 已完成
        public static final Integer TERMINATED = 4;     // 已终止
    }
    public final static class ProduceStatus {

        public static final Integer SCHEDULED = 1;  //需要排产
        public static final int UN_SCHEDULE = 0;        // 不需要排产
    }
}