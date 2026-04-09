package cn.iocoder.yudao.module.erp.dal.dataobject.ageingtime;

import lombok.*;

import java.math.BigDecimal;

import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * ERP 芯片老化时间 DO
 *
 * @author 星汉管理员
 */
@TableName("erp_ageing_time")
@KeySequence("erp_ageing_time_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AgeingTimeDO extends BaseDO {

    /**
     * 主键id
     */
    @TableId
    private Long id;
    /**
     * 状态
     */
    private Integer status;
    /**
     * 规格型号
     */
    private String standard;
    /**
     * 老化时间(天)
     */
    private BigDecimal ageingTime;
    /**
     * 备注
     */
    private String remark;

}