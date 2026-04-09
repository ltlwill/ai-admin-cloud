package cn.iocoder.yudao.module.erp.dal.dataobject.projectevaluation;

import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 项目价值评估 DO
 *
 * @author 星汉管理员
 */
@TableName("erp_project_evaluation")
@KeySequence("erp_project_evaluation_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProjectEvaluationDO extends BaseDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 项目编号
     */
    private String code;
    /**
     * 项目名称
     */
    private String name;
    /**
     * 预计签约金额
     */
    private BigDecimal money;
    /**
     * 预计签约金额货币类型(元、美元)
     */
    private String currency;
    /**
     * 客户编码
     */
    private String customerCode;
    /**
     * 客户名称
     */
    private String customerName;
    /**
     * 立项创建时间
     */
    private String initiationCreateAt;
    /**
     * 立项提交时间
     */
    private String initiationSubmitAt;
    /**
     * 立项审核时间
     */
    private String initiationApproveAt;
    /**
     * CRM项目等级
     */
    private String crmProjectLevel;
    /**
     * 项目等级
     */
    private String projectLevel;
    /**
     * 立项产品类型
     */
    private String productType;
    /**
     * 预计签约日期
     */
    private String closeDate;
    /**
     * 创建人
     */
    private String createdBy;
    /**
     * 创建时间
     */
    private String createdAt;
    /**
     * 项目备注
     */
    private String comment;
    /**
     * 客户备注
     */
    private String customerComment;
    /**
     * 规格型号
     */
    private String specModel;
    /**
     * 壳体名称
     */
    private String shellName;
    /**
     * 立项时间
     */
    private LocalDateTime initiationTime;
    /**
     * 立项备注
     */
    private String initiationComment;
    /**
     * 业务负责人ID
     */
    private String businessLeaderId;
    /**
     * 业务负责人名称
     */
    private String businessLeaderName;
    /**
     * 项目管理人ID
     */
    private String projectManagerId;
    /**
     * 项目管理人名称
     */
    private String projectManagerName;
    /**
     * 高级研发人ID
     */
    private String seniorRdId;
    /**
     * 高级研发人名称
     */
    private String seniorRdName;
    /**
     * 高级研发完成时间
     */
    private LocalDateTime seniorRdCompleteTime;
    /**
     * 高级研发备注
     */
    private String seniorRdComment;
    /**
     * 光学设计人ID
     */
    private String designerId;
    /**
     * 光学设计人名称
     */
    private String designerName;
    /**
     * 光学设计完成日
     */
    private LocalDateTime optDesignCompleteTime;
    /**
     * 规格书完成人ID
     */
    private String specDocUserId;
    /**
     * 规格书完成人名称
     */
    private String specDocUserName;
    /**
     * 规格书完成日
     */
    private LocalDateTime specDocCompleteTime;
    /**
     * 机械设计人ID
     */
    private String mechDesignerId;
    /**
     * 机械设计人名称
     */
    private String mechDesignerName;
    /**
     * 机械设计完成日
     */
    private LocalDateTime mechDesignCompleteTime;
    /**
     * 报告完成日
     */
    private LocalDate mechReportCompleteTime;
    /**
     * 设计完成时间(设计图完成日)
     */
    private LocalDateTime designCompleteTime;
    /**
     * 设计备注
     */
    private String designRdComment;
    /**
     * 样品制作人ID
     */
    private String sampleProducerId;
    /**
     * 样品制作人名称
     */
    private String sampleProducerName;
    /**
     * 样品制作完成时间(α样品完成日)
     */
    private LocalDateTime sampleProduceCompleteTime;
    /**
     * 样品制作备注
     */
    private String sampleProduceComment;
    /**
     * 销售人ID
     */
    private String sellerId;
    /**
     * 销售人名称
     */
    private String sellerName;
    /**
     * 销售完成时间(客户论证完成日)
     */
    private LocalDateTime sellCompleteTime;
    /**
     * 销售备注
     */
    private String sellComment;
    /**
     * PLM用户ID
     */
    private String plmUserId;
    /**
     * PLM用户名称
     */
    private String plmUserName;
    /**
     * 软件设计人ID
     */
    private String softwareUserId;
    /**
     *  软件设计人名称
     */
    private String softwareUserName;
    /**
     * 软件设计完成日
     */
    private LocalDateTime softwareCompleteTime;
    /**
     * 电子设计人ID
     */
    private String electronicUserId;
    /**
     * 电子设计人名称
     */
    private String electronicUserName;
    /**
     * 电子设计完成日
     */
    private LocalDateTime electronicCompleteTime;
    /**
     * PMC人ID
     */
    private String pmcUserId;
    /**
     * PMC人名称
     */
    private String pmcUserName;
    /**
     * 小批量订单负责人ID
     */
    private String littleOrderUserId;
    /**
     * 小批量订单负责人名称
     */
    private String littleOrderUserName;
    /**
     * 物料齐套人ID
     */
    private String materialSetPersonId;
    /**
     * 物料齐套名称
     */
    private String materialSetPersonName;
    /**
     * 物料齐套时间
     */
    private LocalDateTime materialSetTime;
    /**
     * 开单人ID
     */
    private String orderCreatorId;
    /**
     * 开单人名称
     */
    private String orderCreatorName;
    /**
     * 开单时间
     */
    private LocalDateTime orderCreateTime;
    /**
     * 大批量订单负责人ID
     */
    private String bigOrderUserId;
    /**
     * 大批量订单负责人名称
     */
    private String bigOrderUserName;
    /**
     * 大批量订单完成日
     */
    private LocalDateTime bigOrderCompleteTime;
    /**
     * 终止状态(0-未终止,1-终止)
     */
    private Integer terminationStatus;
    /**
     * 终止时间
     */
    private LocalDateTime terminationTime;
    /**
     * 终止原因
     */
    private String terminationReason;
    /**
     * 终止人ID
     */
    private String terminateUserId;
    /**
     * 终止人名称
     */
    private String terminateUserName;
    /**
     * 数据来源(0-CRM同步,1-本系统手动录入)
     */
    private Integer sourceType;
    /**
     * PLM项目编号
     */
    private String plmCode;
    /**
     * 阶段(项目状态)
     */
    private Integer stage;
    /**
     * 状态（0-启用，1-禁用）
     */
    private Integer status;
    /**
     * 备注
     */
    private String remark;

}