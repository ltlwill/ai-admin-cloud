package cn.iocoder.yudao.module.erp.dal.dataobject.schedule;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDelDO;
import lombok.*;
import com.baomidou.mybatisplus.annotation.*;

/**
 * ERP排产计划 DO
 *
 * @author 星汉管理员
 */
@TableName("erp_schedule_order")
@KeySequence("erp_schedule_order_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ErpScheduleOrderDO extends BaseDelDO {

    /**
     * 主键ID
     */
    @TableId
    private Integer id;
    /**
     * 工单号
     */
    private String workNo;
    /**
     * 生产计划单号
     */
    private String productionPlanNo;
    /**
     * 工单类型：1-普通工单 2-特殊工单
     */
    private Integer orderType;
    /**
     * 产品代码
     */
    private String materialCode;
    /**
     * 产品名称
     */
    private String materialName;
    /**
     * 规格型号
     */
    private String specModel;
    /**
     * 车间id
     */
    private Long workshopId;

    /**
     * 产线id
     */
    private Long produceLineId;

    /**
     * 数量
     */
    private Integer scheduleQty;
    /**
     * 开工日期
     */
    private String startWorkDate;
    /**
     * 完工日期
     */
    private String completeWorkDate;
    /**
     * 备注
     */
    private String remark;
    /**
     * 客户预估提货日期
     */
    private String estimatedDeliveryDate;

    /**
     * 壳体类型
     */
    private String shellType;
    /**
     * 生产计划系统编号
     */
    private String planSerialNo;

}