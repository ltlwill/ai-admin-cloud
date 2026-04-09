package cn.iocoder.yudao.module.erp.dal.dataobject.saleopportunity;

import cn.iocoder.yudao.module.erp.dal.dataobject.saleopportunityattachment.SaleOpportunityAttachmentDO;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 销售机会 DO
 *
 * @author 星汉管理员
 */
@TableName("erp_sale_opportunity")
@KeySequence("erp_sale_opportunity_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SaleOpportunityDO extends BaseDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 项目编码(项目唯一标识)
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
     * 预计签约日期
     */
    private String closeDate;
    /**
     * 销售阶段
     */
    private String saleStag;
    /**
     * 销售机会所有人
     */
    private String ownerName;
    /**
     * 所属部门
     */
    private String departName;
    /**
     * 审批状态
     */
    private String approvalStatus;
    /**
     * 状态
     */
    private String opportunityStatus;
    /**
     * 备注
     */
    private String comment;
    /**
     * 规格型号
     */
    private String specModel;
    /**
     * 阶段更新时间
     */
    private String stageUpdatedAt;
    /**
     * 创建人
     */
    private String createdBy;
    /**
     * 创建时间
     */
    private String createdAt;
    /**
     * 修改人
     */
    private String updatedBy;
    /**
     * 修改时间
     */
    private String updatedAt;
    /**
     * 产品
     */
    private String product;
    /**
     * 业务类型
     */
    private String bizType;
    /**
     * 预估年需求量
     */
    private String estimatedAnnualDemand;
    /**
     * 需求数量
     */
    private String requiredQty;
    /**
     * 竞品现状
     */
    private String competitorCurrentStatus;
    /**
     * 立项目的或原因
     */
    private String purposeOrReason;
    /**
     * 立项产品类型
     */
    private String productType;
    /**
     * 研发反馈立项输出内容
     */
    private String rndFeedbackOutputContent;
    /**
     * 期望立项输出内容
     */
    private String expectedOutputContent;
    /**
     * 期望时间
     */
    private String expectedTime;
    /**
     * 应用领域
     */
    private String applicationField;
    /**
     * 原始项目等级
     */
    private String orgProjectLevel;

    /**
     * 项目等级
     */
    private String projectLevel;
    /**
     * NPI项目等级
     */
    private String npiProjectLevel;
    /**
     * 赢单率
     */
    private String winRate;
    /**
     * 赢单原因
     */
    private String winReason;
    /**
     * 赢单描述
     */
    private String winReasonDesc;
    /**
     * 输单阶段
     */
    private String loseStage;
    /**
     * 输单原因
     */
    private String loseReason;
    /**
     * 输单描述
     */
    private String loseReasonDesc;
    /**
     * 阶段分类
     */
    private String stageCategory;
    /**
     * 锁定状态
     */
    private String lockStatus;
    /**
     * 销售线索
     */
    private String salesLead;
    /**
     * 客户使用方式
     */
    private String customerUsageMethod;
    /**
     * 客户概况
     */
    private String customerProfile;
    /**
     * 客户备注
     */
    private String customerComment;
    /**
     * 客户要求(NA 95%)
     */
    private String customerReqNa;
    /**
     * 客户要求(光斑要求：(匀化/非匀化光纤))
     */
    private String customerReqLightSpot;
    /**
     * 客户要求(光电效率)
     */
    private String customerReqPhoEffic;
    /**
     * 客户要求(光纤直径：（纤芯/包层）)
     */
    private String customerReqFiberDiameter;
    /**
     * 客户要求(光纤长度)
     */
    private String customerReqFiberLength;
    /**
     * 客户要求(功率)
     */
    private String customerReqPower;
    /**
     * 客户要求(半高度)
     */
    private String customerReqHalfHeight;
    /**
     * 客户要求(外观尺寸)
     */
    private String customerReqDimensions;
    /**
     * 客户要求(是否锁波:（主光路&单路）)
     */
    private String customerReqWaveLocked;
    /**
     * 客户要求(波长)
     */
    private String customerReqWaveLength;
    /**
     * 客户要求(电压)
     */
    private String customerReqVoltage;
    /**
     * 客户要求(电流)
     */
    private String customerReqCurrent;
    /**
     * 客户要求(输出方式)
     */
    private String customerReqOutputType;
    /**
     * 客户要求(重量)
     */
    private String customerReqWeight;

    /**
     * 客户要求(防反射波段)
     */
    private String customerEvalAntiRefBand;


    /**
     * 客户要求(锁波电流/温度范围)
     */
    private String customerReqTempRange;
    /**
     * 技术评估(NA 95%)
     */
    private String techEvalReqNa;
    /**
     * 技术评估(光斑要求：(匀化/非匀化光纤))
     */
    private String techEvalLightSpot;
    /**
     * 技术评估(光电效率)
     */
    private String techEvalPhoEffic;
    /**
     * 技术评估(光纤直径：（纤芯/包层）)
     */
    private String techEvalFiberDiameter;
    /**
     * 技术评估(光纤长度)
     */
    private String techEvalFiberLength;
    /**
     * 技术评估(功率)
     */
    private String techEvalPower;
    /**
     * 技术评估(半高度)
     */
    private String techEvalHalfHeight;
    /**
     * 技术评估(外观尺寸)
     */
    private String techEvalDimensions;
    /**
     * 技术评估(是否锁波:（主光路&单路）)
     */
    private String techEvalWaveLocked;
    /**
     * 技术评估(波长)
     */
    private String techEvalWaveLength;
    /**
     * 技术评估(电压)
     */
    private String techEvalVoltage;
    /**
     * 技术评估(电流)
     */
    private String techEvalCurrent;
    /**
     * 技术评估(输出方式)
     */
    private String techEvalOutputType;
    /**
     * 技术评估(重量)
     */
    private String techEvalWeight;
    /**
     * 技术评估(锁波电流/温度范围)
     */
    private String techEvalTempRange;
    /**
     * 技术评估(防反射波段)
     */
    private String techEvalAntiRefBand;


    /**
     * 光学发布人ID
     */
    private String opticalPublisherId;
    /**
     * 光学发布人名称
     */
    private String opticalPublisherName;
    /**
     * 光学发布时间
     */
    private LocalDateTime opticalPublishTime;
    /**
     * 光学接单人ID
     */
    private String opticalReceiverId;
    /**
     * 光学接单人名称
     */
    private String opticalReceiverName;
    /**
     * 光学接单时间
     */
    private LocalDateTime opticalReceiveTime;
    /**
     * 光学研发状态（0-未发布,1-已发布,2-已接单,3-已取消,4-已结束）
     */
    private Integer opticalRdStatus;
    /**
     * 光学研发结束时间
     */
    private LocalDateTime opticalRdEndTime;
    /**
     * 机械发布人ID
     */
    private String mechanicalPublisherId;
    /**
     * 机械发布人名称
     */
    private String mechanicalPublisherName;
    /**
     * 机械发布时间
     */
    private LocalDateTime mechanicalPublishTime;
    /**
     * 机械接单人ID
     */
    private String mechanicalReceiverId;
    /**
     * 机械接单人名称
     */
    private String mechanicalReceiverName;
    /**
     * 机械发布时间
     */
    private LocalDateTime mechanicalReceiveTime;
    /**
     * 机械研发状态（0-未发布,1-已发布,2-已接单,3-已取消,4-已结束）
     */
    private Integer mechanicalRdStatus;
    /**
     * 机械研发结束时间
     */
    private LocalDateTime mechanicalRdEndTime;
    /**
     * 壳体名称
     */
    private String customSpecModel;
    /**
     * 壳体名称
     */
    private String shellName;
    /**
     * 数据源类型（0-CRM同步,1-本系统手动录入）
     */
    private Integer sourceType;
    /**
     * 项目负责人ID
     */
    private String projectMgrId;
    /**
     * 项目负责人
     */
    private String projectMgrName;
    /**
     * NPI研发状态(0-未发布,1-已发布,2-已接单,3-已取消,4-已结束)
     */
    private Integer npiRdStatus;
    /**
     * NPI研发结束时间
     */
    private LocalDateTime npiRdEndTime;
    /**
     * 研发范围(0-光学+机械,1-仅光学,2-仅机械)
     */
    private Integer rdScope;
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
     * PLM项目编号
     */
    private String plmCode;
    /**
     * PLM同步状态（0-未同步,1-同步成功,2-同步失败）
     */
    private Integer plmSyncStatus;
    /**
     * PLM同步消息
     */
    private String plmSyncMsg;
    /**
     * PLM同步时间
     */
    private LocalDateTime plmSyncTime;
    /**
     * PLM同步类型(0-新增,1-更新,2-删除)
     */
    private Integer plmSyncType;
    /**
     * 状态（0-启用，1-禁用）
     */
    private Integer status;
    /**
     * 备注
     */
    private String remark;

    /**
     *  附件
     */
    @TableField(exist = false)
    private List<SaleOpportunityAttachmentDO> attachments;

}