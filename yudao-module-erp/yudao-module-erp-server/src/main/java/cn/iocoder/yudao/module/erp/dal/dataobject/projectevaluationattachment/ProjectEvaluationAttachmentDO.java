package cn.iocoder.yudao.module.erp.dal.dataobject.projectevaluationattachment;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDelDO;
import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 项目价值评估附件 DO
 *
 * @author 星汉管理员
 */
@TableName("erp_project_evaluation_attachment")
@KeySequence("erp_project_evaluation_attachment_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProjectEvaluationAttachmentDO extends BaseDelDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 项目价值评估表ID
     */
    private Long projectId;
    /**
     * 附件名称
     */
    private String fileName;
    /**
     * 附件链接
     */
    private String fileUrl;
    /**
     * 附件类型(0-CRM基本信息附件,1-CRM研发反馈附件,2-高级研发附件,3-设计附件,4-α样品附件,5-销售附件)
     */
    private Integer type;
    /**
     * 状态（0-启用，1-禁用）
     */
    private Integer status;
    /**
     * 备注
     */
    private String remark;

}