package cn.iocoder.yudao.module.erp.dal.dataobject.saleopportunitynpiinfo;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 销售机会项目NPI研发信息 DO
 *
 * @author 星汉管理员
 */
@TableName("erp_sale_opportunity_npi_info")
@KeySequence("erp_sale_opportunity_npi_info_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SaleOpportunityNpiInfoDO extends BaseDO {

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
     * 发布人ID
     */
    private String publisherId;
    /**
     * 发布人名称
     */
    private String publisherName;
    /**
     * 审批时间
     */
    private LocalDateTime publishTime;
    /**
     * 发布描述
     */
    private String publishDesc;
    /**
     * 发布审批人ID
     */
    private String pubApproverId;
    /**
     * 发布审批人名称
     */
    private String pubApproverName;
    /**
     * 发布审批时间
     */
    private LocalDateTime pubApproveTime;
    /**
     * 发布审批状态(0-未审批,1-审批通过,2-审批不通过)
     */
    private Integer pubApproveStatus;
    /**
     * 发布审批意见
     */
    private String pubApproveComment;
    /**
     * 研发人ID
     */
    private String developerId;
    /**
     * 研发人员名称
     */
    private String developerName;
    /**
     * 研发接单时间
     */
    private LocalDateTime rdAcceptTime;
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
     * 研发审批人ID
     */
    private String rdApproverId;
    /**
     * 研发审批人名称
     */
    private String rdApproverName;
    /**
     * 研发审批时间
     */
    private LocalDateTime rdApproveTime;
    /**
     * 研发审批状态(0-未审批,1-审批通过,2-审批不通过)
     */
    private Integer rdApproveStatus;
    /**
     * 研发审批意见
     */
    private String rdApproveComment;
    /**
     * 状态（0-启用，1-禁用）
     */
    private Integer status;
    /**
     * 备注
     */
    private String remark;

}