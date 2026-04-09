package cn.iocoder.yudao.module.erp.controller.admin.rmamaterialdetail.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import jakarta.validation.constraints.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - RMA退货申请明细新增/修改 Request VO")
@Data
public class RmaMaterialDetailSaveReqVO {

    @Schema(description = "id编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "13022")
    private Integer id;

    @Schema(description = "sn号", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "SN号不能为空")
    private String rcardNo;

    @Schema(description = "RMA编号", requiredMode = Schema.RequiredMode.REQUIRED)
    //@NotEmpty(message = "crm的rma编号不能为空")
    private String crmRmaNo;

    @Schema(description = "客户问题描述")
    private String issueDescription;

    @Schema(description = "是否接受：Y已接收，N未收到", requiredMode = Schema.RequiredMode.REQUIRED)
    private String isAccept;

    @Schema(description = "接收意见")
    private String acceptOpinion;

    @Schema(description = "接收时间")
    private LocalDateTime acceptTime;

    @Schema(description = "异常原因", requiredMode = Schema.RequiredMode.REQUIRED, example = "不香")
    private String exceptionReason;

    @Schema(description = "责任判断标准", requiredMode = Schema.RequiredMode.REQUIRED)
    private String determinationStandards;

    @Schema(description = "平整度复测")
    private String flatnessRetest;

    @Schema(description = "绝缘测试")
    private Integer insulationTest;

    @Schema(description = "捡漏")
    private Integer detectMiss;

    @Schema(description = "判定结果")
    private String determinateResult;

    @Schema(description = "处理方式", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private Integer handleType;

    @Schema(description = "主要的原因", example = "不对")
    private String mainReason;

    @Schema(description = "处理方法")
    private String handleMethod;

    @Schema(description = "处理时间")
    private LocalDateTime handleTime;

    @Schema(description = "完成时间")
    private LocalDateTime completeTime;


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
    @NotEmpty(message = "SN号不能为空")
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