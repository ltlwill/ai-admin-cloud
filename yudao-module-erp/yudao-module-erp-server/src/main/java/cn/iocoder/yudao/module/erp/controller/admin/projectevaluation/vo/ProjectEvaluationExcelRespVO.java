package cn.iocoder.yudao.module.erp.controller.admin.projectevaluation.vo;

import cn.iocoder.yudao.framework.excel.core.annotations.DictFormat;
import cn.iocoder.yudao.framework.excel.core.convert.DictConvert;
import cn.iocoder.yudao.module.erp.enums.DictTypeConstants;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - 项目价值评估 Excel导出 Response VO")
@Data
@ExcelIgnoreUnannotated
public class ProjectEvaluationExcelRespVO {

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

//    @Schema(description = "PLM", example = "王五")
//    @ExcelProperty("PLM")
//    private String plmUserName;

    @Schema(description = "PM", example = "王五")
    @ExcelProperty("PM")
    private String projectManagerName;

    @Schema(description = "立项日期")
    @ExcelProperty("立项日期")
    private LocalDateTime initiationTime;

    @Schema(description = "光学设计", example = "测试")
    @ExcelProperty("光学设计")
    private String designerName;

    @Schema(description = "光学设计完成日")
    @ExcelProperty("光学设计完成日")
    private LocalDateTime optDesignCompleteTime;

//    @Schema(description = "规格书完成人ID")
//    private String specDocUserId;

    @Schema(description = "规格书")
    @ExcelProperty("规格书")
    private String specDocUserName;

    @Schema(description = "规格书完成日")
    @ExcelProperty("规格书完成日")
    private LocalDateTime specDocCompleteTime;

    @Schema(description = "机械设计", example = "测试")
    @ExcelProperty("机械设计")
    private String mechDesignerName;

    @Schema(description = "机械设计完成日")
    @ExcelProperty("机械设计完成日")
    private LocalDateTime mechDesignCompleteTime;

    @Schema(description = "报告完成日")
    @ExcelProperty("报告完成日")
    private LocalDate mechReportCompleteTime;

    @Schema(description = "软件设计", example = "测试")
    @ExcelProperty("软件设计")
    private String softwareUserName;

    @Schema(description = "软件设计完成日")
    @ExcelProperty("软件设计完成日")
    private LocalDateTime softwareCompleteTime;

    @Schema(description = "电子设计", example = "测试")
    @ExcelProperty("电子设计")
    private String electronicUserName;

    @Schema(description = "电子设计完成日")
    @ExcelProperty("电子设计完成日")
    private LocalDateTime electronicCompleteTime;

//    @Schema(description = "设计完成日")
//    @ExcelProperty("设计完成日")
//    private LocalDateTime designCompleteTime;

    @Schema(description = "物料齐套")
    @ExcelProperty("物料齐套")
    private String materialSetPersonName;

    @Schema(description = "物料齐套日")
    @ExcelProperty("物料齐套日")
    private LocalDateTime materialSetTime;

    @Schema(description = "开单")
    @ExcelProperty("开单")
    private String orderCreatorName;

    @Schema(description = "开单日")
    @ExcelProperty("开单日")
    private LocalDateTime orderCreateTime;

    @Schema(description = "α样品制作", example = "李四")
    @ExcelProperty("α样品制作")
    private String sampleProducerName;

    @Schema(description = "α样品完成日")
    @ExcelProperty("α样品完成日")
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
    @ExcelProperty("客户小订单完成日")
    private LocalDateTime sellCompleteTime;

    @Schema(description = "大批量订单负责人ID", example = "10310")
    private String bigOrderUserId;

    @Schema(description = "大批量", example = "张三")
    @ExcelProperty("大批量")
    private String bigOrderUserName;

    @Schema(description = "大批量完成日")
    @ExcelProperty("大批量完成日")
    private LocalDateTime bigOrderCompleteTime;

    @Schema(description = "大客户编码")
    @ExcelProperty("大客户编码")
    private String customerCode;

    @Schema(description = "项目状态")
    @ExcelProperty(value="项目状态", converter = DictConvert.class)
    @DictFormat(DictTypeConstants.ERP_PROJECT_EVALUATION_STATUS)
    private Integer stage;

}