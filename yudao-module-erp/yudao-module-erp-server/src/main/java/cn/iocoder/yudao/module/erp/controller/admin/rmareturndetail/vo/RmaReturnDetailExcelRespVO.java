package cn.iocoder.yudao.module.erp.controller.admin.rmareturndetail.vo;

import cn.iocoder.yudao.framework.excel.core.convert.StringToDateConverter;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - RMA客退明细 Response VO")
@Data
@ExcelIgnoreUnannotated
@NoArgsConstructor
@AllArgsConstructor
public class RmaReturnDetailExcelRespVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "18261")
    @ExcelProperty("主键")
    private Long id;

    @Schema(description = "单据编号")
    @ExcelProperty("单据编号")
    private String billNo;

    @Schema(description = "销售员")
    @ExcelProperty("销售员")
    private String salesStaff;

    @Schema(description = "客户")
    @ExcelProperty("客户")
    private String customer;

    @Schema(description = "仓位")
    @ExcelProperty("仓位")
    private String storageLocation;

    @Schema(description = "规格型号")
    @ExcelProperty("规格型号")
    private String specModel;

    @Schema(description = "SN")
    @ExcelProperty("SN")
    private String sn;

    @Schema(description = "RMA号")
    @ExcelProperty("RMA号")
    private String rmaNo;

    @Schema(description = "外观现象")
    @ExcelProperty("外观现象")
    private String appearancePhenomenon;

    @Schema(description = "客户反馈失效现象")
    @ExcelProperty("客户反馈失效现象")
    private String customerFeedbackFailure;

    @Schema(description = "失效类别")
    @ExcelProperty("失效类别")
    private String failureCategory;

    @Schema(description = "是否需要RMA分析报告")
    @ExcelProperty("是否需要RMA分析报告")
    private String needRmaAnalysis;

    @Schema(description = "出货特殊要求")
    @ExcelProperty("出货特殊要求")
    private String shippingSpecialRequirements;

    @Schema(description = "客退产品类型", example = "1")
    @ExcelProperty("客退产品类型")
    private String returnedProductType;

    @Schema(description = "客退日期")
    @ExcelProperty(value="客退日期", format = "yyyy/MM/dd")
    private LocalDate returnDate;

    @Schema(description = "出库日期")
    @ExcelProperty(value="出库日期", format = "yyyy/MM/dd")
    private LocalDate shipmentDate;

    @Schema(description = "是否需要优先分析")
    @ExcelProperty("是否需要优先分析")
    private String needPriorityAnalysis;

    @Schema(description = "快递单号")
    @ExcelProperty("快递单号")
    private String trackingNumber;

    @Schema(description = "客户名称", example = "芋艿")
    @ExcelProperty("客户名称")
    private String customerName;

    @Schema(description = "产线")
    @ExcelProperty("产线")
    private String productionLine;

    @Schema(description = "是否已提交给工程")
    @ExcelProperty(value="是否已提交给工程", format = "yyyy/MM/dd")
    private LocalDate submittedToEngineering;

    @Schema(description = "工程接收日期")
    @ExcelProperty(value="工程接收日期", format = "yyyy/MM/dd")
    private LocalDate engineeringReceivedDate;

    @Schema(description = "平整度复测")
    @ExcelProperty("平整度复测")
    private String flatnessRetestResult;

    @Schema(description = "绝缘测试")
    @ExcelProperty("绝缘测试")
    private String insulationTestResult;

    @Schema(description = "检漏")
    @ExcelProperty("检漏")
    private String leakageTestResult;

    @Schema(description = "死芯片复测")
    @ExcelProperty("死芯片复测")
    private String deadChipRetestResult;

    @Schema(description = "目前位置")
    @ExcelProperty("目前位置")
    private String currentLocation;

    @Schema(description = "责任方")
    @ExcelProperty("责任方")
    private String responsibleParty;

    @Schema(description = "失效类型", example = "1")
    @ExcelProperty("失效类型")
    private String failureType;

    @Schema(description = "具体原因分析")
    @ExcelProperty("具体原因分析")
    private String specificCauseAnalysis;

    @Schema(description = "处理方法")
    @ExcelProperty("处理方法")
    private String handlingMethod;

    @Schema(description = "状态（0-启用，1-禁用）", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @ExcelProperty("状态（0-启用，1-禁用）")
    private Integer status;

    @Schema(description = "备注", example = "你说的对")
    @ExcelProperty("备注")
    private String remark;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;


}