package cn.iocoder.yudao.module.erp.controller.admin.rmamaterialdetail.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - RMA退货申请明细分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class RmaMaterialDetailPageReqVO extends PageParam {

    @Schema(description = "sn号")
    private String rcardNo;

    @Schema(description = "crm的rma编号")
    private String crmRmaNo;

    @Schema(description = "是否接受：Y已接收，N未收到")
    private String isAccept;

    @Schema(description = "接收意见")
    private String acceptOpinion;

    @Schema(description = "接收时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] acceptTime;

    @Schema(description = "异常原因", example = "不香")
    private String exceptionReason;

    @Schema(description = "责任判断标准")
    private String determinationStandards;

    @Schema(description = "平整度复测")
    private String flatnessRetest;

    @Schema(description = "绝缘测试")
    private Integer insulationTest;

    @Schema(description = "捡漏")
    private Integer detectMiss;

    @Schema(description = "判定结果")
    private String determinateResult;

    @Schema(description = "处理方式", example = "1")
    private Integer handleType;

    @Schema(description = "主要的原因", example = "不对")
    private String mainReason;

    @Schema(description = "处理方法")
    private String handleMethod;

    @Schema(description = "处理时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] handleTime;

    @Schema(description = "完成时间")
    private LocalDateTime completeTime;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    private Integer offset;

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