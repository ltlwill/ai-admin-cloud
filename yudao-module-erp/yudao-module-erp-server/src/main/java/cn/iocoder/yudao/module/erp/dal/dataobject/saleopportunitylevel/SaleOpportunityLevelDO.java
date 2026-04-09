package cn.iocoder.yudao.module.erp.dal.dataobject.saleopportunitylevel;

import lombok.*;
import java.util.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 项目等级 DO
 *
 * @author 星汉管理员
 */
@TableName("erp_sale_opportunity_level")
@KeySequence("erp_sale_opportunity_level_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SaleOpportunityLevelDO extends BaseDO {

    /**
     * 等级id
     */
    @TableId
    private Integer id;
    /**
     * 等级名
     */
    private String rankName;
    /**
     * 分数
     */
    private BigDecimal score;
    /**
     * 备注
     */
    private String remark;
    /**
     * 状态（0-启用，1-禁用）
     */
    private Integer status;

}