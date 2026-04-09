package cn.iocoder.yudao.module.erp.controller.admin.saleopportunity.vo;

import cn.iocoder.yudao.framework.excel.core.annotations.DictFormat;
import cn.iocoder.yudao.framework.excel.core.convert.DictConvert;
import cn.iocoder.yudao.module.erp.controller.admin.saleopportunityattachment.vo.SaleOpportunityAttachmentRespVO;
import cn.iocoder.yudao.module.erp.controller.admin.saleopportunitynpiinfo.vo.SaleOpportunityNpiInfoRespVO;
import cn.iocoder.yudao.module.erp.controller.admin.saleopportunityrdstage.vo.SaleOpportunityRdStageRespVO;
import cn.iocoder.yudao.module.erp.enums.DictTypeConstants;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "管理后台 - 销售机会 Response VO")
@Data
@ExcelIgnoreUnannotated
public class SaleOpportunityExcelRespVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "2501")
//    @ExcelProperty("主键")
    private Long id;

    @Schema(description = "项目编码(项目唯一标识)")
//    @ExcelProperty("项目编码(项目唯一标识)")
    private String code;

    @Schema(description = "项目名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "9XX 3500瓦 365")
    @ExcelProperty("项目名称")
    private String name;

    @Schema(description = "预计签约金额")
    @ExcelProperty("预计签约金额")
    private BigDecimal money;

    @Schema(description = "预计签约金额货币类型(元、美元)")
//    @ExcelProperty("预计签约金额货币类型(元、美元)")
    private String currency;

    @Schema(description = "客户编码")
//    @ExcelProperty("客户编码")
    private String customerCode;

    @Schema(description = "客户名称", example = "李四")
    @ExcelProperty("客户名称")
    private String customerName;

    @Schema(description = "立项时间(CRM)")
    @ExcelProperty("立项时间(CRM)")
    private String initiationSubmitAt;

    @Schema(description = "预计签约日期")
    @ExcelProperty("预计签约日期")
    private String closeDate;

    @Schema(description = "销售阶段")
    @ExcelProperty("销售阶段")
    private String saleStag;

    @Schema(description = "销售机会所有人", example = "芋艿")
    @ExcelProperty("销售机会所有人")
    private String ownerName;

    @Schema(description = "所属部门", example = "王五")
//    @ExcelProperty("所属部门")
    private String departName;

    @Schema(description = "审批状态", example = "1")
//    @ExcelProperty(value = "审批状态",converter = DictConvert.class)
//    @DictFormat(DictTypeConstants.ERP_SALE_OPPORTUNITY_APPROVE_STATUS)
    private String approvalStatus;

    @Schema(description = "状态", example = "2")
//    @ExcelProperty("状态")
    private String opportunityStatus;

    @Schema(description = "备注")
//    @ExcelProperty("备注")
    private String comment;

    @Schema(description = "规格型号")
//    @ExcelProperty("规格型号")
    private String specModel;

    @Schema(description = "阶段更新时间")
//    @ExcelProperty("阶段更新时间")
    private String stageUpdatedAt;

//    @Schema(description = "创建人")
//    @ExcelProperty("创建人")
//    private String createdBy;

//    @Schema(description = "创建时间")
//    @ExcelProperty("创建时间")
//    private String createdAt;

    @Schema(description = "修改人")
//    @ExcelProperty("修改人")
    private String updatedBy;

    @Schema(description = "修改时间")
//    @ExcelProperty("修改时间")
    private String updatedAt;

    @Schema(description = "产品")
//    @ExcelProperty("产品")
    private String product;

    @Schema(description = "业务类型", example = "2")
//    @ExcelProperty("业务类型")
    private String bizType;

    @Schema(description = "预估年需求量")
    @ExcelProperty("预估年需求量")
    private String estimatedAnnualDemand;

    @Schema(description = "需求数量")
    @ExcelProperty("需求数量")
    private String requiredQty;

    @Schema(description = "竞品现状", example = "2")
    @ExcelProperty("竞品现状")
    private String competitorCurrentStatus;

    @Schema(description = "立项目的或原因", example = "不香")
    @ExcelProperty("立项目的或原因")
    private String purposeOrReason;

    @Schema(description = "立项产品类型", example = "1")
    @ExcelProperty("立项产品类型")
    private String productType;

    @Schema(description = "研发反馈立项输出内容")
    @ExcelProperty("研发反馈立项输出内容")
    private String rndFeedbackOutputContent;

    @Schema(description = "期望立项输出内容")
    @ExcelProperty("期望立项输出内容")
    private String expectedOutputContent;

    @Schema(description = "期望时间")
    @ExcelProperty("期望时间")
    private String expectedTime;

    @Schema(description = "应用领域")
    @ExcelProperty("应用领域")
    private String applicationField;

    @Schema(description = "项目等级(CRM)")
    @ExcelProperty("项目等级(CRM)")
    private String orgProjectLevel;

    @Schema(description = "项目等级(设计)")
    @ExcelProperty("项目等级(设计)")
    private String projectLevel;

    @Schema(description = "项目等级(NPI)")
    @ExcelProperty("项目等级NPI")
    private String npiProjectLevel;

    @Schema(description = "赢单率")
//    @ExcelProperty("赢单率")
    private String winRate;

    @Schema(description = "赢单原因", example = "不香")
//    @ExcelProperty("赢单原因")
    private String winReason;

    @Schema(description = "赢单描述")
//    @ExcelProperty("赢单描述")
    private String winReasonDesc;

    @Schema(description = "输单阶段")
//    @ExcelProperty("输单阶段")
    private String loseStage;

    @Schema(description = "输单原因", example = "不香")
//    @ExcelProperty("输单原因")
    private String loseReason;

    @Schema(description = "输单描述")
//    @ExcelProperty("输单描述")
    private String loseReasonDesc;

    @Schema(description = "阶段分类")
//    @ExcelProperty("阶段分类")
    private String stageCategory;

    @Schema(description = "锁定状态", example = "2")
//    @ExcelProperty("锁定状态")
    private String lockStatus;

    @Schema(description = "销售线索")
//    @ExcelProperty("销售线索")
    private String salesLead;

    @Schema(description = "客户使用方式")
    @ExcelProperty("客户使用方式")
    private String customerUsageMethod;

    @Schema(description = "客户概况")
    @ExcelProperty("客户概况")
    private String customerProfile;

    @Schema(description = "客户备注")
    @ExcelProperty("客户备注")
    private String customerComment;

    @Schema(description = "客户要求(NA 95%)")
    @ExcelProperty("客户要求(NA 95%)")
    private String customerReqNa;

    @Schema(description = "客户要求(光斑要求：(匀化/非匀化光纤))")
    @ExcelProperty("客户要求(光斑要求：(匀化/非匀化光纤))")
    private String customerReqLightSpot;

    @Schema(description = "客户要求(光电效率)")
    @ExcelProperty("客户要求(光电效率)")
    private String customerReqPhoEffic;

    @Schema(description = "客户要求(光纤直径：（纤芯/包层）)")
    @ExcelProperty("客户要求(光纤直径：（纤芯/包层）)")
    private String customerReqFiberDiameter;

    @Schema(description = "客户要求(光纤长度)")
    @ExcelProperty("客户要求(光纤长度)")
    private String customerReqFiberLength;

    @Schema(description = "客户要求(功率)")
    @ExcelProperty("客户要求(功率)")
    private String customerReqPower;

    @Schema(description = "客户要求(半高度)")
    @ExcelProperty("客户要求(半高度)")
    private String customerReqHalfHeight;

    @Schema(description = "客户要求(外观尺寸)")
    @ExcelProperty("客户要求(外观尺寸)")
    private String customerReqDimensions;

    @Schema(description = "客户要求(是否锁波:（主光路&单路）)")
    @ExcelProperty("客户要求(是否锁波:（主光路&单路）)")
    private String customerReqWaveLocked;

    @Schema(description = "客户要求(波长)")
    @ExcelProperty("客户要求(波长)")
    private String customerReqWaveLength;

    @Schema(description = "客户要求(电压)")
    @ExcelProperty("客户要求(电压)")
    private String customerReqVoltage;

    @Schema(description = "客户要求(电流)")
    @ExcelProperty("客户要求(电流)")
    private String customerReqCurrent;

    @Schema(description = "客户要求(输出方式)", example = "2")
    @ExcelProperty("客户要求(输出方式)")
    private String customerReqOutputType;

    @Schema(description = "客户要求(重量)")
    @ExcelProperty("客户要求(重量)")
    private String customerReqWeight;

    @Schema(description = "客户要求(锁波电流/温度范围)")
    @ExcelProperty("客户要求(锁波电流/温度范围)")
    private String customerReqTempRange;

    @Schema(description = "客户要求(防反射波段)")
    @ExcelProperty("客户要求(防反射波段)")
    private String customerEvalAntiRefBand;


    @Schema(description = "技术评估(NA 95%)")
    @ExcelProperty("技术评估(NA 95%)")
    private String techEvalReqNa;

    @Schema(description = "技术评估(光斑要求：(匀化/非匀化光纤))")
    @ExcelProperty("技术评估(光斑要求：(匀化/非匀化光纤))")
    private String techEvalLightSpot;

    @Schema(description = "技术评估(光电效率)")
    @ExcelProperty("技术评估(光电效率)")
    private String techEvalPhoEffic;

    @Schema(description = "技术评估(光纤直径：（纤芯/包层）)")
    @ExcelProperty("技术评估(光纤直径：（纤芯/包层）)")
    private String techEvalFiberDiameter;

    @Schema(description = "技术评估(光纤长度)")
    @ExcelProperty("技术评估(光纤长度)")
    private String techEvalFiberLength;

    @Schema(description = "技术评估(功率)")
    @ExcelProperty("技术评估(功率)")
    private String techEvalPower;

    @Schema(description = "技术评估(半高度)")
    @ExcelProperty("技术评估(半高度)")
    private String techEvalHalfHeight;

    @Schema(description = "技术评估(外观尺寸)")
    @ExcelProperty("技术评估(外观尺寸)")
    private String techEvalDimensions;

    @Schema(description = "技术评估(是否锁波:（主光路&单路）)")
    @ExcelProperty("技术评估(是否锁波:（主光路&单路）)")
    private String techEvalWaveLocked;

    @Schema(description = "技术评估(波长)")
    @ExcelProperty("技术评估(波长)")
    private String techEvalWaveLength;

    @Schema(description = "技术评估(电压)")
    @ExcelProperty("技术评估(电压)")
    private String techEvalVoltage;

    @Schema(description = "技术评估(电流)")
    @ExcelProperty("技术评估(电流)")
    private String techEvalCurrent;

    @Schema(description = "技术评估(输出方式)", example = "1")
    @ExcelProperty("技术评估(输出方式)")
    private String techEvalOutputType;

    @Schema(description = "技术评估(重量)")
    @ExcelProperty("技术评估(重量)")
    private String techEvalWeight;

    @Schema(description = "技术评估(锁波电流/温度范围)")
    @ExcelProperty("技术评估(锁波电流/温度范围)")
    private String techEvalTempRange;

    @Schema(description = "技术评估(防反射波段)")
    @ExcelProperty("技术评估(防反射波段)")
    private String techEvalAntiRefBand;

    @Schema(description = "光学发布人ID", example = "5412")
//    @ExcelProperty("光学发布人ID")
    private String opticalPublisherId;

    @Schema(description = "光学发布人名称", example = "李四")
    @ExcelProperty("光学发布人名称")
    private String opticalPublisherName;

    @Schema(description = "光学发布时间")
    @ExcelProperty("光学发布时间")
    private LocalDateTime opticalPublishTime;

    @Schema(description = "光学接单人ID", example = "13782")
//    @ExcelProperty("光学接单人ID")
    private String opticalReceiverId;

    @Schema(description = "光学接单人名称", example = "王五")
    @ExcelProperty("光学接单人名称")
    private String opticalReceiverName;

    @Schema(description = "光学接单时间")
    @ExcelProperty("光学接单时间")
    private LocalDateTime opticalReceiveTime;

    @Schema(description = "光学研发状态", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @ExcelProperty(value = "光学研发状态",converter = DictConvert.class)
    @DictFormat(DictTypeConstants.ERP_SALE_OPPORTUNITY_RD_STATUS)
    private Integer opticalRdStatus;

    @Schema(description = "光学研发结束时间")
    @ExcelProperty("光学研发结束时间")
    private LocalDateTime opticalRdEndTime;

    @Schema(description = "机械发布人ID", example = "13575")
//    @ExcelProperty("机械发布人ID")
    private String mechanicalPublisherId;

    @Schema(description = "机械发布人名称", example = "赵六")
    @ExcelProperty("机械发布人名称")
    private String mechanicalPublisherName;

    @Schema(description = "机械发布时间")
    @ExcelProperty("机械发布时间")
    private LocalDateTime mechanicalPublishTime;

    @Schema(description = "机械接单人ID", example = "17808")
//    @ExcelProperty("机械接单人ID")
    private String mechanicalReceiverId;

    @Schema(description = "机械接单人名称", example = "芋艿")
    @ExcelProperty("机械接单人名称")
    private String mechanicalReceiverName;

    @Schema(description = "机械发布时间")
    @ExcelProperty("机械发布时间")
    private LocalDateTime mechanicalReceiveTime;

    @Schema(description = "机械研发状态", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @ExcelProperty(value = "机械研发状态",converter = DictConvert.class)
    @DictFormat(DictTypeConstants.ERP_SALE_OPPORTUNITY_RD_STATUS)
    private Integer mechanicalRdStatus;

    @Schema(description = "机械研发结束时间")
    @ExcelProperty("机械研发结束时间")
    private LocalDateTime mechanicalRdEndTime;

    @Schema(description = "规格型号", example = "项目")
    @ExcelProperty("规格型号")
    private String customSpecModel;

    @Schema(description = "壳体名称", example = "XXASAS11")
    @ExcelProperty("壳体名称")
    private String shellName;

    @Schema(description = "数据源类型（0-CRM同步,1-本系统手动录入）", example = "1")
//    @ExcelProperty("数据源类型（0-CRM同步,1-本系统手动录入）")
    private Integer sourceType;

    @Schema(description = "项目负责人ID", example = "13782")
    private String projectMgrId;

    @Schema(description = "项目负责人", example = "王五")
    @ExcelProperty("项目负责人")
    private String projectMgrName;

    @Schema(description = "NPI研发状态", example = "1")
    @ExcelProperty(value = "NPI研发状态",converter = DictConvert.class)
    @DictFormat(DictTypeConstants.ERP_SALE_OPPORTUNITY_RD_STATUS)
    private Integer npiRdStatus;

    @Schema(description = "NPI研发结束时间")
    @ExcelProperty("NPI研发结束时间")
    private LocalDateTime npiRdEndTime;

    @Schema(description = "研发范围", example = "1")
    @ExcelProperty(value = "研发范围",converter = DictConvert.class)
    @DictFormat(DictTypeConstants.ERP_SALE_OPPORTUNITY_RD_SCOPE)
    private Integer rdScope;

    @Schema(description = "终止状态", example = "1")
    @ExcelProperty(value = "终止状态",converter = DictConvert.class)
    @DictFormat(DictTypeConstants.ERP_SALE_OPPORTUNITY_TERMINATION_STATUS)
    private Integer terminationStatus;

    @Schema(description = "终止时间")
    @ExcelProperty("终止时间")
    private LocalDateTime terminationTime;

    @Schema(description = "终止原因", example = "项目终止")
    @ExcelProperty("终止原因")
    private String terminationReason;

    @Schema(description = "终止人ID", example = "13782")
    private String terminateUserId;

    @Schema(description = "终止人名称", example = "王五")
    @ExcelProperty("终止人名称")
    private String terminateUserName;

    @Schema(description = "状态（0-启用，1-禁用）", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
//    @ExcelProperty("状态（0-启用，1-禁用）")
    private Integer status;

    @Schema(description = "备注", example = "随便")
//    @ExcelProperty("备注")
    private String remark;

    @Schema(description = "创建人")
    @ExcelProperty("创建人")
    private String createdBy;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private String createdAt;

    @Schema(description = "同步时间")
    @ExcelProperty("同步时间")
    private LocalDateTime createTime;

    @Schema(description = "附件")
    private List<SaleOpportunityAttachmentRespVO> attachments;

    @Schema(description = "项目研发反馈附件")
    private List<SaleOpportunityAttachmentRespVO> rdFeedbackAttachments;

    @Schema(description = "光学研发附件")
    private List<SaleOpportunityAttachmentRespVO> opticalRdAttachments;

    @Schema(description = "机械研发反馈附件")
    private List<SaleOpportunityAttachmentRespVO> mechanicalRdAttachments;

    @Schema(description = "NPI研发反馈附件")
    private List<SaleOpportunityAttachmentRespVO> npiRdAttachments;

    @Schema(description = "项目研发阶段(光学)")
    private List<SaleOpportunityRdStageRespVO> opticalRdStages;

    @Schema(description = "项目研发阶段(机械)")
    private List<SaleOpportunityRdStageRespVO> mechanicalRdStages;

    @Schema(description = "项目NPI研发信息")
    private SaleOpportunityNpiInfoRespVO npiInfo;

}