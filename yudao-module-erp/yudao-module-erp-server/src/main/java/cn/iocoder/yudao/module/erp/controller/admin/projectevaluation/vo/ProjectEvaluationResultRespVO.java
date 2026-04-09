package cn.iocoder.yudao.module.erp.controller.admin.projectevaluation.vo;

import cn.iocoder.yudao.framework.common.util.date.DateUtils;
import cn.iocoder.yudao.module.erp.controller.admin.projectevaluationattachment.vo.ProjectEvaluationAttachmentRespVO;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "管理后台 - 项目价值评估结果 Response VO")
@Data
@ExcelIgnoreUnannotated
public class ProjectEvaluationResultRespVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "31941")
    @ExcelProperty("主键")
    private Long id;

    @Schema(description = "项目编号")
    @ExcelProperty("项目编号")
    private String code;

    @Schema(description = "项目名称", example = "王五")
    @ExcelProperty("项目名称")
    private String name;

    @Schema(description = "预计签约金额")
    @ExcelProperty("预计签约金额")
    private BigDecimal money;

    @Schema(description = "预计签约金额货币类型(元、美元)")
    @ExcelProperty("预计签约金额货币类型(元、美元)")
    private String currency;

    @Schema(description = "客户编码")
    @ExcelProperty("客户编码")
    private String customerCode;

    @Schema(description = "客户名称", example = "李四")
    @ExcelProperty("客户名称")
    private String customerName;

    @Schema(description = "立项创建时间")
    @ExcelProperty("立项创建时间")
    private String initiationCreateAt;

    @Schema(description = "立项提交时间")
    @ExcelProperty("立项提交时间")
    private String initiationSubmitAt;

    @Schema(description = "立项审核时间")
    @ExcelProperty("立项审核时间")
    private String initiationApproveAt;

    @Schema(description = "CRM项目等级")
//    @ExcelProperty("CRM项目等级")
    private String crmProjectLevel;

    @Schema(description = "项目等级", example = "1")
    @ExcelProperty("项目等级")
    private String projectLevel;

    @Schema(description = "立项产品类型", example = "1")
    @ExcelProperty("立项产品类型")
    private String productType;

    @Schema(description = "状态（0-启用，1-禁用）", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @ExcelProperty("状态（0-启用，1-禁用）")
    private Integer status;

    @Schema(description = "预计签约日期")
    @ExcelProperty("预计签约日期")
    private String closeDate;

    @Schema(description = "创建人")
    @ExcelProperty("创建人")
    private String createdBy;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private String createdAt;

    @Schema(description = "项目备注")
    @ExcelProperty("项目备注")
    private String comment;

    @Schema(description = "客户备注")
    @ExcelProperty("客户备注")
    private String customerComment;

    @Schema(description = "立项时间")
    @ExcelProperty("立项时间")
    private LocalDateTime initiationTime;

    @Schema(description = "立项备注")
    @ExcelProperty("立项备注")
    private String initiationComment;

    @Schema(description = "业务负责人ID", example = "12075")
    @ExcelProperty("业务负责人ID")
    private String businessLeaderId;

    @Schema(description = "业务负责人名称", example = "芋艿")
    @ExcelProperty("业务负责人名称")
    private String businessLeaderName;

    @Schema(description = "项目管理人ID", example = "15480")
    @ExcelProperty("项目管理人ID")
    private String projectManagerId;

    @Schema(description = "项目管理人名称", example = "王五")
    @ExcelProperty("项目管理人名称")
    private String projectManagerName;

    @Schema(description = "高级研发人ID", example = "22517")
    @ExcelProperty("高级研发人ID")
    private String seniorRdId;

    @Schema(description = "研发技术总工", example = "张三")
    @ExcelProperty("研发技术总工")
    private String seniorRdName;

    @Schema(description = "高级研发完成时间")
    @ExcelProperty("高级研发完成时间")
    private LocalDateTime seniorRdCompleteTime;

    @Schema(description = "高级研发备注")
    @ExcelProperty("高级研发备注")
    private String seniorRdComment;

    @Schema(description = "光学设计人ID", example = "25409")
    @ExcelProperty("光学设计人ID")
    private String designerId;

    @Schema(description = "光学设计人名称", example = "芋艿")
    @ExcelProperty("光学设计人名称")
    private String designerName;

    @Schema(description = "光学设计完成日")
    @ExcelProperty("光学设计完成日")
    private LocalDateTime optDesignCompleteTime;

    @Schema(description = "规格书完成人ID")
    @ExcelProperty("规格书完成人ID")
    private String specDocUserId;

    @Schema(description = "规格书完成人名称")
    @ExcelProperty("规格书完成人名称")
    private String specDocUserName;

    @Schema(description = "规格书完成时间")
    @ExcelProperty("规格书完成日")
    private LocalDateTime specDocCompleteTime;

    @Schema(description = "机械设计人ID", example = "25409")
    @ExcelProperty("机械设计人ID")
    private String mechDesignerId;

    @Schema(description = "机械设计人名称", example = "芋艿")
    @ExcelProperty("机械设计人名称")
    private String mechDesignerName;

    @Schema(description = "机械设计完成日")
    @ExcelProperty("机械设计完成日")
    private LocalDateTime mechDesignCompleteTime;

    @Schema(description = "报告完成日")
    @ExcelProperty("报告完成日")
    @JsonFormat(pattern = DateUtils.FORMAT_YEAR_MONTH_DAY, timezone = "GMT+8")
    private LocalDate mechReportCompleteTime;

    @Schema(description = "设计完成时间(设计图完成日)")
    @ExcelProperty("设计完成时间(设计图完成日)")
    private LocalDateTime designCompleteTime;

    @Schema(description = "设计备注")
    @ExcelProperty("设计备注")
    private String designRdComment;

    @Schema(description = "α样品制作人ID", example = "21939")
    @ExcelProperty("α样品制作人ID")
    private String sampleProducerId;

    @Schema(description = "样品制作人名称", example = "李四")
    @ExcelProperty("样品制作人名称")
    private String sampleProducerName;

    @Schema(description = "样品制作完成时间(α样品完成日)")
    @ExcelProperty("样品制作完成时间(α样品完成日)")
    private LocalDateTime sampleProduceCompleteTime;

    @Schema(description = "样品制作备注")
    @ExcelProperty("样品制作备注")
    private String sampleProduceComment;

    @Schema(description = "销售人ID", example = "10310")
    @ExcelProperty("销售人ID")
    private String sellerId;

    @Schema(description = "销售人名称", example = "张三")
    @ExcelProperty("销售人名称")
    private String sellerName;

    @Schema(description = "销售完成时间(客户论证完成日)")
    @ExcelProperty("销售完成时间(客户论证完成日)")
    private LocalDateTime sellCompleteTime;

    @Schema(description = "销售备注")
    @ExcelProperty("销售备注")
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

    @Schema(description = "电子设计人ID", example = "10310")
    private String electronicUserId;

    @Schema(description = "电子设计人名称", example = "张三")
    private String electronicUserName;

    @Schema(description = "电子设计完成日")
    private LocalDateTime electronicCompleteTime;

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

    @Schema(description = "开单人ID")
    private String orderCreatorId;

    @Schema(description = "开单人名称")
    private String orderCreatorName;

    @Schema(description = "开单时间")
    private LocalDateTime orderCreateTime;

    @Schema(description = "大批量订单负责人ID", example = "10310")
    private String bigOrderUserId;

    @Schema(description = "大批量订单负责人名称", example = "张三")
    private String bigOrderUserName;

    @Schema(description = "大批量订单完成日")
    private LocalDateTime bigOrderCompleteTime;

    @Schema(description = "项目状态", example = "1")
    private Integer stage;

    @Schema(description = "备注", example = "随便")
    @ExcelProperty("备注")
    private String remark;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @Schema(description = "DP1A-ADP0B达成率")
    private BigDecimal dp1aDp0bRate;

    @Schema(description = "DP1A-ADP0B工作天数")
    private BigDecimal dp1aDp0bWorkDays;

    @Schema(description = "DP1A-ADP0B达成率")
    @ExcelProperty("DP1A-ADP0达成率")
    private String dp1aDp0bRateFmt;

    @Schema(description = "DP1B-DP1A达成率")
    private BigDecimal dp1bDp1aRate;

    @Schema(description = "DP1B-DP1A工作天数")
    private BigDecimal dp1bDp1aWorkDays;

    @Schema(description = "DP1B-DP1A达成率")
    @ExcelProperty("DP1B-DP1A达成率")
    private String dp1bDp1aRateFmt;

    @Schema(description = "DP2A-DP1B达成率")
    private BigDecimal dp2aDp1bRate;

    @Schema(description = "DP2A-DP1B工作天数")
    private BigDecimal dp2aDp1bWorkDays;

    @ExcelProperty("DP2A-DP1B达成率")
    private String dp2aDp1bRateFmt;

    @Schema(description = "项目达成率")
    private BigDecimal targetRate;

    @Schema(description = "项目达成率工作天数")
    private BigDecimal targetRateWorkDays;

    @ExcelProperty("项目达成率")
    private String targetRateFmt;

    @Schema(description = "PLM项目编号", example = "123")
    private String plmCode;

    @Schema(description = "规格型号")
    private String specModel;

    @Schema(description = "壳体名称")
    private String shellName;

    @Schema(description = "数据来源", example = "1")
    private Integer sourceType;

    @Schema(description = "项目价值评估基础附件")
    private List<ProjectEvaluationAttachmentRespVO> basicAttachments;

    @Schema(description = "项目价值评估立项附件")
    private List<ProjectEvaluationAttachmentRespVO> initiationAttachments;

    @Schema(description = "项目价值评估设计附件")
    private List<ProjectEvaluationAttachmentRespVO> designAttachments;

    @Schema(description = "项目价值评估α样品附件")
    private List<ProjectEvaluationAttachmentRespVO> sampleAttachments;

    @Schema(description = "项目价值评估销售附件")
    private List<ProjectEvaluationAttachmentRespVO> saleAttachments;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class CalcResult{
        private BigDecimal result;
        private String resultFmt;
        private BigDecimal workDays;
    }

}