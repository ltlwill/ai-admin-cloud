package cn.iocoder.yudao.module.erp.controller.admin.rmamaterialdetail.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - RMA退货申请明细 Response VO")
@Data
@ExcelIgnoreUnannotated
public class RmaMaterialDetailRespVO {

    @Schema(description = "id编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "13022")
    @ExcelProperty("id编号")
    private Integer id;

    @Schema(description = "sn号", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("sn号")
    private String rcardNo;

    @Schema(description = "crm的rma编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("crm的rma编号")
    private String crmRmaNo;

    @Schema(description = "是否接受：Y已接收，N未收到", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("是否接受：Y已接收，N未收到")
    private String isAccept;

    @Schema(description = "接收意见")
    @ExcelProperty("接收意见")
    private String acceptOpinion;

    @Schema(description = "接收时间")
    @ExcelProperty("接收时间")
    private LocalDateTime acceptTime;

    @Schema(description = "异常原因", requiredMode = Schema.RequiredMode.REQUIRED, example = "不香")
    @ExcelProperty("异常原因")
    private String exceptionReason;

    @Schema(description = "责任判断标准", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("责任判断标准")
    private String determinationStandards;

    @Schema(description = "平整度复测")
    @ExcelProperty("平整度复测")
    private String flatnessRetest;

    @Schema(description = "绝缘测试")
    @ExcelProperty("绝缘测试")
    private Integer insulationTest;

    @Schema(description = "捡漏")
    @ExcelProperty("捡漏")
    private Integer detectMiss;

    @Schema(description = "判定结果")
    @ExcelProperty("判定结果")
    private String determinateResult;

    @Schema(description = "处理方式", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @ExcelProperty("处理方式")
    private Integer handleType;

    @Schema(description = "主要的原因", example = "不对")
    @ExcelProperty("主要的原因")
    private String mainReason;

    @Schema(description = "处理方法")
    @ExcelProperty("处理方法")
    private String handleMethod;

    @Schema(description = "处理时间")
    @ExcelProperty("处理时间")
    private LocalDateTime handleTime;

    @Schema(description = "完成时间")
    @ExcelProperty("完成时间")
    private LocalDateTime completeTime;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;


    @Schema(description = "生产维修")
    @ExcelProperty("生产维修")
    private String produceRepair;

    @Schema(description = "品质状态：Y已接收，N未收到")
    private String qualityStatus;

    @Schema(description = "生产状态：Y已接收，N未收到")
    private String produceStatus;

    @Schema(description = "仓库状态：Y已接收，N未收到")
    private String warehouseStatus;


    @Schema(description = "产品SN号")
    private String productSn;

    @Schema(description = "失效工站")
    private String failedWorkstation;

    @Schema(description = "客户物料号")
    private String customerMaterialNo;

    @Schema(description = "客户物料描述")
    private String customerMaterialDesc;

    @Schema(description = "客户机器SN")
    private String customerMachineSn;

    @Schema(description = "问题检索")
    private String problemSearchKey;

    @Schema(description = "问题描述")
    private String problemDesc;

    @Schema(description = "是否过保(Y：过保修期，N：没过保修期)")
    private String isExpired;

    @Schema(description = "仓位类型(虚仓,实仓)")
    private String storageLocation;

}