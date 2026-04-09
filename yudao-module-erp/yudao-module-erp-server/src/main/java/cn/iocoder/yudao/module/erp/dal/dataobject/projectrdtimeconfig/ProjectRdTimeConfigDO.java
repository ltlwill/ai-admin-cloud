package cn.iocoder.yudao.module.erp.dal.dataobject.projectrdtimeconfig;

import lombok.*;
import java.util.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 项目研发时间配置 DO
 *
 * @author 星汉管理员
 */
@TableName("erp_project_rd_time_config")
@KeySequence("erp_project_rd_time_config_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProjectRdTimeConfigDO extends BaseDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 项目阶段
     */
    private String stageName;
    /**
     * 耗时天数
     */
    private BigDecimal days;
    /**
     * 责任人ID
     */
    private String responsibleUserId;
    /**
     * 责任人名称
     */
    private String responsibleUserName;
    /**
     * 状态（0-启用，1-禁用）
     */
    private Integer status;
    /**
     * 备注
     */
    private String remark;

}