package cn.iocoder.yudao.module.erp.controller.admin.rmareturndetail.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

@Schema(description = "管理后台 - RMA客退明细新增/修改 Request VO")
@Data
public class RmaReturnDetailSaveReqVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "18261")
    private Long id;

    @Schema(description = "单据编号")
    private String billNo;

    @Schema(description = "销售员")
    private String salesStaff;

    @Schema(description = "客户")
    private String customer;

    @Schema(description = "仓位")
    private String storageLocation;

    @Schema(description = "规格型号")
    private String specModel;

    @Schema(description = "SN")
    private String sn;

    @Schema(description = "RMA号")
    private String rmaNo;

    @Schema(description = "外观现象")
    private String appearancePhenomenon;

    @Schema(description = "客户反馈失效现象")
    private String customerFeedbackFailure;

    @Schema(description = "失效类别")
    private String failureCategory;

    @Schema(description = "是否需要RMA分析报告")
    private String needRmaAnalysis;

    @Schema(description = "出货特殊要求")
    private String shippingSpecialRequirements;

    @Schema(description = "客退产品类型", example = "1")
    private String returnedProductType;

    @Schema(description = "客退日期")
    private String returnDate;

    @Schema(description = "出库日期")
    private String shipmentDate;

    @Schema(description = "是否需要优先分析")
    private String needPriorityAnalysis;

    @Schema(description = "快递单号")
    private String trackingNumber;

    @Schema(description = "客户名称", example = "芋艿")
    private String customerName;

    @Schema(description = "产线")
    private String productionLine;

    @Schema(description = "是否已提交给工程")
    private String submittedToEngineering;

    @Schema(description = "工程接收日期")
    private String engineeringReceivedDate;

    @Schema(description = "平整度复测")
    private String flatnessRetestResult;

    @Schema(description = "绝缘测试")
    private String insulationTestResult;

    @Schema(description = "检漏")
    private String leakageTestResult;

    @Schema(description = "死芯片复测")
    private String deadChipRetestResult;

    @Schema(description = "目前位置")
    private String currentLocation;

    @Schema(description = "责任方")
    private String responsibleParty;

    @Schema(description = "失效类型", example = "1")
    private String failureType;

    @Schema(description = "具体原因分析")
    private String specificCauseAnalysis;

    @Schema(description = "处理方法")
    private String handlingMethod;

    @Schema(description = "状态（0-启用，1-禁用）", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
//    @NotNull(message = "状态（0-启用，1-禁用）不能为空")
    private Integer status;

    @Schema(description = "备注", example = "你说的对")
    private String remark;

}