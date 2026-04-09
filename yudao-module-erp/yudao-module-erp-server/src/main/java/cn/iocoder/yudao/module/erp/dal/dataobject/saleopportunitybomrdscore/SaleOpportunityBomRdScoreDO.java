package cn.iocoder.yudao.module.erp.dal.dataobject.saleopportunitybomrdscore;

import lombok.*;
import java.util.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 销售机会项目BOM研发积分 DO
 *
 * @author 星汉管理员
 */
@TableName("erp_sale_opportunity_bom_rd_score")
@KeySequence("erp_sale_opportunity_bom_rd_score_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SaleOpportunityBomRdScoreDO extends BaseDO {

    /**
     * 主键ID
     */
    @TableId
    private Long id;
    /**
     * 研发人ID
     */
    private String developerId;
    /**
     * 研发人名称
     */
    private String developerName;
    /**
     * 所属年份
     */
    private String year;
    /**
     * 所属月份
     */
    private String month;
    /**
     * 完整月份(如2025-09)
     */
    private String fullMonth;
    /**
     * 分数
     */
    private BigDecimal score;
    /**
     * 状态（0-启用，1-禁用）
     */
    private Integer status;
    /**
     * 备注
     */
    private String remark;

}