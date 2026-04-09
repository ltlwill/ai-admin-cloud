package cn.iocoder.yudao.module.erp.dal.dataobject.producelineprocedure;

import lombok.*;

import java.math.BigDecimal;

import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 产线工序关系 DO
 *
 * @author 星汉管理员
 */
@TableName("erp_produce_line_procedure")
@KeySequence("erp_produce_line_procedure_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProduceLineProcedureDO extends BaseDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 车间ID
     */
    private Long shopFloorId;
    /**
     * 车间名称
     */
    private String shopFloorName;
    /**
     * 产线ID
     */
    private Long produceLineId;
    /**
     * 产线名称
     */
    private String produceLineName;
    /**
     * 工序ID
     */
    private Long workingProcedureId;
    /**
     * 工序名称
     */
    private String workingProcedureName;

    /**
     * 工序分组名
     */
    private String groupName;
    /**
     * 设备数量
     */
    private Integer deviceQty;
    /**
     * 单路工时（S）
     */
    private BigDecimal singleWorkingHours;
    /**
     * 小时产量（路）
     */
    private BigDecimal hourProduceCircuit;
    /**
     * 小时产量（个）
     */
    private BigDecimal hourProduceQty;
    /**
     * 班次时长（H）
     */
    private BigDecimal shiftHourDuration;
    /**
     * 良品率
     */
    private BigDecimal yieldRate;
    /**
     * 稼动率/生产效率
     */
    private BigDecimal productionEfficiency;
    /**
     * 设备日产能(路)
     */
    private BigDecimal dayProduceCircuit;
    /**
     * 设备日产能（个）
     */
    private BigDecimal dayProduceQty;
    /**
     * 设备月产能（路，28D）
     */
    private BigDecimal monthProduceCircuit;
    /**
     * 设备月产能（个，28D）
     */
    private BigDecimal monthProduceQty;
    /**
     * 统计维度（0-按个，1-按路）
     */
    private Integer statisticType;
    /**
     * 状态（0-启用，1-禁用）
     */
    private Integer status;
    /**
     * 备注
     */
    private String remark;
    /**
     * 顺序
     */
    private Integer sortOrder;

}