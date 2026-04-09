package cn.iocoder.yudao.module.erp.dal.dataobject.saleopportunityrdstage;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 销售机会项目研发阶段信息 DO
 *
 * @author 星汉管理员
 */
@TableName("erp_sale_opportunity_rd_stage")
@KeySequence("erp_sale_opportunity_rd_stage_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SaleOpportunityRdStageDO extends BaseDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 销售机会ID
     */
    private Long opportunityId;
    /**
     * 研发人ID
     */
    private String developerId;
    /**
     * 研发人员名称
     */
    private String developerName;
    /**
     * 研发类型(0-光学研发,1-机械研发)
     */
    private Integer rdType;
    /**
     * 研发阶段(0-dp0,1-dp1,2-dp2,3-dp3,4-dp4)
     */
    private Integer rdStage;
    /**
     * 研发状态(0-未开始,1-研发中,2-已完成)
     */
    private Integer rdStatus;
    /**
     * 研发描述
     */
    private String rdDesc;
    /**
     * 研发开始时间
     */
    private LocalDateTime startTime;
    /**
     * 研发结束时间
     */
    private LocalDateTime endTime;
    /**
     * 审批人ID
     */
    private String approverId;
    /**
     * 审批人名称
     */
    private String approverName;
    /**
     * 审批时间
     */
    private LocalDateTime approveTime;
    /**
     * 审批状态(0-未审批,1-审批通过,2-审批不通过)
     */
    private Integer approveStatus;
    /**
     * 审批意见
     */
    private String approveComment;
    /**
     * 状态（0-启用，1-禁用）
     */
    private Integer status;
    /**
     * 备注
     */
    private String remark;

}