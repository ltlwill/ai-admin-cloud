package cn.iocoder.yudao.module.erp.controller.admin.projectevaluation.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - 项目价值评估结果Excel导出 Response VO")
@Data
@ExcelIgnoreUnannotated
public class ProjectEvaluationResultExcelRespVO {

    @Schema(description = "项目编号")
    @ExcelProperty("项目编号")
    private String code;

    @Schema(description = "项目名称", example = "王五")
    @ExcelProperty("项目名称")
    private String name;

    @Schema(description = "型号")
    @ExcelProperty("型号")
    private String specModel;

    @Schema(description = "业务板块", example = "1")
    @ExcelProperty(value = "业务板块")
    private String productType;

    @Schema(description = "价值等级")
    @ExcelProperty("价值等级")
    private String crmProjectLevel;

    @Schema(description = "CRM创建时间")
    @ExcelProperty("CRM创建时间")
    private String createdAt;

    @Schema(description = "同步时间")
    @ExcelProperty("同步时间")
    private LocalDateTime createTime;

    @Schema(description = "业务负责人", example = "芋艿")
    @ExcelProperty("业务负责人")
    private String businessLeaderName;

    @Schema(description = "研发技术总工", example = "张三")
    @ExcelProperty("研发技术总工")
    private String seniorRdName;

    @Schema(description = "PLM", example = "王五")
//    @ExcelProperty("PLM")
    private String plmUserName;

    @Schema(description = "PM", example = "王五")
    @ExcelProperty("PM")
    private String projectManagerName;

    @Schema(description = "立项日期")
//    @ExcelProperty("立项日期")
    private LocalDateTime initiationTime;

    @Schema(description = "光学设计人", example = "测试")
    @ExcelProperty("光学设计人")
    private String designerName;

    @Schema(description = "规格书")
    @ExcelProperty("规格书")
    private String specDocUserName;

    @Schema(description = "机械设计人", example = "测试")
    @ExcelProperty("机械设计人")
    private String mechDesignerName;

    @Schema(description = "软件设计", example = "测试")
    @ExcelProperty("软件设计")
    private String softwareUserName;

    @Schema(description = "软件设计完成日")
//    @ExcelProperty("软件设计完成日")
    private LocalDateTime softwareCompleteTime;

    @Schema(description = "电子设计", example = "测试")
    @ExcelProperty("电子设计")
    private String electronicUserName;

    @Schema(description = "电子设计完成日")
//    @ExcelProperty("电子设计完成日")
    private LocalDateTime electronicCompleteTime;

//    @Schema(description = "设计图成日")
//    @ExcelProperty("设计图完成日")
//    private LocalDateTime designCompleteTime;

    @Schema(description = "α样品制作", example = "李四")
    @ExcelProperty("α样品制作")
    private String sampleProducerName;

    @Schema(description = "物料齐套")
    @ExcelProperty("物料齐套")
    private String materialSetPersonName;

    @Schema(description = "开单")
    @ExcelProperty("开单")
    private String orderCreatorName;

    @Schema(description = "α样品完成日")
//    @ExcelProperty("α样品完成日")
    private LocalDateTime sampleProduceCompleteTime;

    @Schema(description = "销售人员", example = "张三")
    @ExcelProperty("销售人员")
    private String sellerName;

    @Schema(description = "PMC人员", example = "张三")
    @ExcelProperty("PMC人员")
    private String pmcUserName;

//    @Schema(description = "小批量订单负责人", example = "张三")
//    @ExcelProperty("小批量订单负责人")
//    private String littleOrderUserName;

    @Schema(description = "客户小订单完成日")
//    @ExcelProperty("客户论证完成日")
    private LocalDateTime sellCompleteTime;

    @Schema(description = "大批量", example = "张三")
    @ExcelProperty("大批量")
    private String bigOrderUserName;

    @Schema(description = "大批量订单完成日")
    private LocalDateTime bigOrderCompleteTime;

    @Schema(description = "大客户编码")
//    @ExcelProperty("大客户编码")
    private String customerCode;

    @Schema(description = "DP1A-ADP0B达成率")
    private BigDecimal dp1aDp0bRate;

    @Schema(description = "DP1A-ADP0B工作天数")
    private BigDecimal dp1aDp0bWorkDays;

    @Schema(description = "DP1A-ADP0B达成率")
    @ExcelProperty("DP1A-ADP0")
    @ColumnWidth(20)
    private String dp1aDp0bRateFmt;

    @Schema(description = "DP1B-DP1A达成率")
    private BigDecimal dp1bDp1aRate;

    @Schema(description = "DP1B-DP1A工作天数")
    private BigDecimal dp1bDp1aWorkDays;

    @Schema(description = "DP1B-DP1A达成率")
    @ExcelProperty("DP1B-DP1A")
    @ColumnWidth(20)
    private String dp1bDp1aRateFmt;

    @Schema(description = "DP2A-DP1B达成率")
    private BigDecimal dp2aDp1bRate;

    @Schema(description = "DP2A-DP1B工作天数")
    private BigDecimal dp2aDp1bWorkDays;

    @Schema(description = "DP2A-DP1B达成率")
    @ExcelProperty("DP2A-DP1B")
    @ColumnWidth(20)
    private String dp2aDp1bRateFmt;

    @Schema(description = "项目达成率")
    private BigDecimal targetRate;

    @Schema(description = "项目达成率工作天数")
    private BigDecimal targetRateWorkDays;

    @Schema(description = "项目达成率")
    @ExcelProperty("项目达成率")
    private String targetRateFmt;
}