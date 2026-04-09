package cn.iocoder.yudao.module.erp.dal.dataobject.produceline;

import lombok.*;
import java.math.BigDecimal;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 产线管理 DO
 *
 * @author 星汉管理员
 */
@TableName("erp_produce_line")
@KeySequence("erp_produce_line_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProduceLineDO extends BaseDO {

    /**
     * 产线编号（主键，起始值1000）
     */
    @TableId
    private Long id;
    /**
     * 产线编号
     */
    private String code;
    /**
     * 产线名称
     */
    private String name;
    /**
     * 车间编号(即erp_shop_floor表ID)
     */
    private Long shopFloorId;
    /**
     * 状态（0-启用，1-禁用）
     */
    private Integer status;
    /**
     * 备注
     */
    private String remark;

    /**
     * 生产周期(天)
     */
    @TableField(updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal productionCycle;

    /**
     * 最大产能个数
     */
    @TableField(updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal minCapacityQty;
    /**
     * 生产线默认产能路
     */
    @TableField(updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal maxCapacityQty;
    /**
     * 生产产品类型
     */
    private String productType;

    /**
     * MES产线编号
     */
    private String mesWorkLineCode;

    /**
     * 每日壳体数量
     */
    private BigDecimal dailyShellTypeQty;
}