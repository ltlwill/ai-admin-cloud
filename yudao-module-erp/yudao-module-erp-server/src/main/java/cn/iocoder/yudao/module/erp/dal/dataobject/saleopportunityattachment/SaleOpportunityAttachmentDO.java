package cn.iocoder.yudao.module.erp.dal.dataobject.saleopportunityattachment;

import lombok.*;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 销售机会附件 DO
 *
 * @author 星汉管理员
 */
@TableName("erp_sale_opportunity_attachment")
@KeySequence("erp_sale_opportunity_attachment_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SaleOpportunityAttachmentDO extends BaseDO {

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
     * 附件ID
     */
    private String fileId;
    /**
     * 附件名称
     */
    private String fileName;
    /**
     * 文件相对路径
     */
    private String fileRalePath;
    /**
     * 文件绝对路径
     */
    private String fileAbsPath;
    /**
     * 附件链接
     */
    private String fileUrl;
    /**
     * 附件大小
     */
    private Long fileSize;
    /**
     * 附件类型(0-基本信息附件,1-研发反馈附件,2-光学研发附件,3-机械研发附件)
     */
    private Integer type;
    /**
     * 研发阶段(0-dp0,1-dp1,2-dp2,3-dp3,4-dp4)
     */
    private Integer rdStage;
    /**
     * 临时销售机会ID
     */
    private String tempOpportunityId;
    /**
     * 研发人员ID
     */
    private String developerId;
    /**
     * 状态（0-启用，1-禁用）
     */
    private Integer status;
    /**
     * 备注
     */
    private String remark;

}