package cn.iocoder.yudao.module.erp.dal.dataobject.producecapacitydetail;

import lombok.*;

import java.math.BigDecimal;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 生产产能明细 DO
 *
 * @author 星汉管理员
 */
@TableName("erp_produce_capacity_detail")
@KeySequence("erp_produce_capacity_detail_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProduceCapacityDetailDO extends BaseDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 车间ID
     */
    private Long workShopId;
    /**
     * 产线ID
     */
    private Long produceLineId;
    /**
     * 所属年份
     */
    private String year;
    /**
     * 所属月份
     */
    private String month;
    /**
     * 日(每月第几天)
     */
    private String day;
    /**
     * 日期
     */
    private String fullDate;
    /**
     * 产能
     */
    private BigDecimal produceCapacity;
    /**
     * 状态（0-启用，1-禁用）
     */
    private Integer status;
    /**
     * 备注
     */
    private String remark;

}