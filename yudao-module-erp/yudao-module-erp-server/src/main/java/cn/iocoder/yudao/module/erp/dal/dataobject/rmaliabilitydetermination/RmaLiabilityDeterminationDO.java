package cn.iocoder.yudao.module.erp.dal.dataobject.rmaliabilitydetermination;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 责任判定 DO
 *
 * @author 星汉管理员
 */
@TableName("erp_rma_liability_determination")
@KeySequence("erp_rma_liability_determination_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RmaLiabilityDeterminationDO extends BaseDO {

    /**
     * id
     */
    @TableId
    private Integer id;
    /**
     * 责任负责人
     */
    private String manager;
    /**
     * 异常类型
     */
    private String exceptionReason;
    /**
     * 责任判断标准
     */
    private String determinationStandards;
    /**
     * 判定结果
     */
    private String determinateResult;

}