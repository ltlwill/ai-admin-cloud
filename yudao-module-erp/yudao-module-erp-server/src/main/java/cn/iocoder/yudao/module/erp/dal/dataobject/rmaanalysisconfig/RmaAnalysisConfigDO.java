package cn.iocoder.yudao.module.erp.dal.dataobject.rmaanalysisconfig;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * RMA产品分析配置 DO
 *
 * @author 星汉管理员
 */
@TableName("erp_rma_analysis_config")
@KeySequence("erp_rma_analysis_config_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RmaAnalysisConfigDO extends BaseDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 技术负责人ID
     */
    private String techLeaderId;
    /**
     * 技术负责人名称
     */
    private String techLeaderName;
    /**
     * 退货类型
     */
    private String returnType;
    /**
     * 产品类型
     */
    private String productType;
    /**
     * 状态（0-启用，1-禁用）
     */
    private Integer status;
    /**
     * 备注
     */
    private String remark;

}