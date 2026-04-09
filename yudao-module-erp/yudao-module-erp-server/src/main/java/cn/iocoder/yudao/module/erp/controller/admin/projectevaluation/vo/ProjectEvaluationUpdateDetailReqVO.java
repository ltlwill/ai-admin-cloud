package cn.iocoder.yudao.module.erp.controller.admin.projectevaluation.vo;

import cn.iocoder.yudao.framework.common.util.date.DateUtils;
import cn.iocoder.yudao.module.erp.controller.admin.projectevaluationattachment.vo.ProjectEvaluationAttachmentRespVO;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "管理后台 - 项目价值评估部分更新 Request VO")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProjectEvaluationUpdateDetailReqVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "31941")
    @NotNull(message = "ID不能为空")
    private Long id;

    @Schema(description = "立项时间")
    private LocalDateTime initiationTime;

    private boolean setDefaultInitiationTime;

    @Schema(description = "立项备注")
    private String initiationComment;

    @Schema(description = "业务负责人ID", example = "12075")
    private String businessLeaderId;

    @Schema(description = "业务负责人名称", example = "芋艿")
    private String businessLeaderName;

    @Schema(description = "项目管理人ID", example = "15480")
    private String projectManagerId;

    @Schema(description = "项目管理人名称", example = "王五")
    private String projectManagerName;

    @Schema(description = "高级研发人ID", example = "22517")
    private String seniorRdId;

    @Schema(description = "高级研发人名称", example = "张三")
    private String seniorRdName;

    @Schema(description = "高级研发完成时间")
    private LocalDateTime seniorRdCompleteTime;

    private boolean setDefaultSeniorRdCompleteTime;

    @Schema(description = "高级研发备注")
    private String seniorRdComment;

    @Schema(description = "光学设计人ID", example = "25409")
    private String designerId;

    @Schema(description = "光学设计人名称", example = "芋艿")
    private String designerName;

    @Schema(description = "光学设计完成日")
    private LocalDateTime optDesignCompleteTime;

    private boolean setDefaultOptDesignCompleteTime;

    @Schema(description = "规格书完成人ID")
    private String specDocUserId;

    @Schema(description = "规格书完成人名称")
    private String specDocUserName;

    @Schema(description = "规格书完成日")
    private LocalDateTime specDocCompleteTime;

    private boolean setDefaultSpecDocCompleteTime;

    @Schema(description = "机械设计人ID", example = "25409")
    private String mechDesignerId;

    @Schema(description = "机械设计人名称", example = "芋艿")
    private String mechDesignerName;

    @Schema(description = "机械设计完成日")
    private LocalDateTime mechDesignCompleteTime;

    private boolean setDefaultMechDesignCompleteTime;

    @Schema(description = "报告完成日")
    @JsonFormat(pattern = DateUtils.FORMAT_YEAR_MONTH_DAY, timezone = "GMT+8")
    private LocalDate mechReportCompleteTime;

    @Schema(description = "设计完成时间(设计图完成日)")
    private LocalDateTime designCompleteTime;

    private boolean setDefaultDesignCompleteTime;

    @Schema(description = "设计备注")
    private String designRdComment;

    @Schema(description = "样品制作人ID", example = "21939")
    private String sampleProducerId;

    @Schema(description = "样品制作人名称", example = "李四")
    private String sampleProducerName;

    @Schema(description = "样品制作完成时间(α样品完成日)")
    private LocalDateTime sampleProduceCompleteTime;

    private boolean setDefaultSampleProduceCompleteTime;

    @Schema(description = "样品制作备注")
    private String sampleProduceComment;

    @Schema(description = "销售人ID", example = "10310")
    private String sellerId;

    @Schema(description = "销售人名称", example = "张三")
    private String sellerName;

    @Schema(description = "销售完成时间(客户论证完成日)")
    private LocalDateTime sellCompleteTime;

    private boolean setDefaultSellCompleteTime;

    @Schema(description = "销售备注")
    private String sellComment;

    @Schema(description = "PLM用户ID", example = "10310")
    private String plmUserId;

    @Schema(description = "PLM用户名称", example = "张三")
    private String plmUserName;

    @Schema(description = "软件设计人ID", example = "10310")
    private String softwareUserId;

    @Schema(description = "软件设计人名称", example = "张三")
    private String softwareUserName;

    @Schema(description = "软件设计完成日")
    private LocalDateTime softwareCompleteTime;

    private boolean setDefaultSoftwareCompleteTime;

    @Schema(description = "电子设计人ID", example = "10310")
    private String electronicUserId;

    @Schema(description = "电子设计人名称", example = "张三")
    private String electronicUserName;

    @Schema(description = "电子设计完成日")
    private LocalDateTime electronicCompleteTime;

    private boolean setDefaultElectronicCompleteTime;

    @Schema(description = "PMC人ID", example = "10310")
    private String pmcUserId;

    @Schema(description = "PMC人名称", example = "张三")
    private String pmcUserName;

    @Schema(description = "小批量订单负责人ID", example = "10310")
    private String littleOrderUserId;

    @Schema(description = "小批量订单负责人名称", example = "张三")
    private String littleOrderUserName;

    @Schema(description = "物料齐套人ID")
    private String materialSetPersonId;

    @Schema(description = "物料齐套名称")
    private String materialSetPersonName;

    @Schema(description = "物料齐套时间")
    private LocalDateTime materialSetTime;

    private boolean setDefaultMaterialSetTime;

    @Schema(description = "开单人ID")
    private String orderCreatorId;

    @Schema(description = "开单人名称")
    private String orderCreatorName;

    @Schema(description = "开单时间")
    private LocalDateTime orderCreateTime;

    private boolean setDefaultOrderCreateTime;

    @Schema(description = "大批量订单负责人ID", example = "10310")
    private String bigOrderUserId;

    @Schema(description = "大批量订单负责人名称", example = "张三")
    private String bigOrderUserName;

    @Schema(description = "大批量订单完成日")
    private LocalDateTime bigOrderCompleteTime;

    private boolean setDefaultBigOrderCompleteTime;

    @Schema(description = "项目状态", example = "1")
    private Integer stage;

    @Schema(description = "基础附件")
    private List<ProjectEvaluationAttachmentRespVO> basicAttachments;

    @Schema(description = "立项附件")
    private List<ProjectEvaluationAttachmentRespVO> initiationAttachments;

    @Schema(description = "设计附件")
    private List<ProjectEvaluationAttachmentRespVO> designAttachments;

    @Schema(description = "α样品附件")
    private List<ProjectEvaluationAttachmentRespVO> sampleAttachments;

    @Schema(description = "销售附件")
    private List<ProjectEvaluationAttachmentRespVO> saleAttachments;

    @Schema(description = "光学附件")
    private List<ProjectEvaluationAttachmentRespVO> optDesignAttachments;

    @Schema(description = "机械附件")
    private List<ProjectEvaluationAttachmentRespVO> mechDesignAttachments;

}