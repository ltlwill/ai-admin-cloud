package cn.iocoder.yudao.module.erp.dal.dataobject.outsourcingorder;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 委外订单 DO
 *
 * @author 星汉管理员
 */
@TableName("erp_outsourcing_order")
@KeySequence("erp_outsourcing_order_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OutsourcingOrderDO extends BaseDO {

    /**
     * 序号
     */
    @TableId
    private Integer id;
    /**
     * 产品类型
     */
    private String productType;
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
    private String specModel;
    /**
     * 单位
     */
    private String unit;
    /**
     * 数量
     */
    private String quantity;
    /**
     * 业务状态
     */
    private String businessStatus;
    /**
     * 计划开工时间
     */
    private LocalDateTime plannedStartTime;
    /**
     * 计划完工时间
     */
    private LocalDateTime plannedCompletionTime;
    /**
     * BOM版本
     */
    private String bomVersion;
    /**
     * 采购组织
     */
    private String purchasingOrg;
    /**
     * 供应商
     */
    private String supplier;
    /**
     * 排产状态
     */
    private String schedulingStatus;
    /**
     * 领料状态
     */
    private String pickingStatus;
    /**
     * 结案人
     */
    private String closingPerson;
    /**
     * 结案类型
     */
    private String closingType;
    /**
     * 业务线
     */
    private String businessLine;
    /**
     * 累计退料数量
     */
    private String totalReturnQty;
    /**
     * 启用业务线日排
     */
    private String enableDailySchedule;
    /**
     * 已预留
     */
    private String reserved;
    /**
     * 生成下级订单标志
     */
    private String generateSubOrderFlag;

}