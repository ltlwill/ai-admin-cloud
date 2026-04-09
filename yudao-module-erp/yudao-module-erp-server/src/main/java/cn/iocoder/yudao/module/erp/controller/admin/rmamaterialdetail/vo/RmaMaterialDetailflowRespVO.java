package cn.iocoder.yudao.module.erp.controller.admin.rmamaterialdetail.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - RMA退货申请明细 Response VO")
@Data
@ExcelIgnoreUnannotated
public class RmaMaterialDetailflowRespVO {


    //跟单人员
    @Schema(description = "id编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "13022")
    @ExcelProperty("id编号")
    private Integer id;

    @Schema(description = "sn号", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("sn号")
    private String rcardNo;

    @Schema(description = "crm的rma编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("crm的rma编号")
    private String crmRmaNo;

    @Schema(description = "客户问题描述")
    @ExcelProperty("客户问题描述")
    private String issueDescription;



    //仓库录入
    @Schema(description = "接收意见")
    @ExcelProperty("接收意见")
    private String acceptOpinion;

    @Schema(description = "是否接受：Y已接收，N未收到", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("是否接受：Y已接收，N未收到")
    private String isAccept;

    @Schema(description = "接收时间")
    @ExcelProperty("接收时间")
    private LocalDateTime acceptTime;

    @Schema(description = "异常原因", requiredMode = Schema.RequiredMode.REQUIRED, example = "不香")
    @ExcelProperty("异常原因")
    private String exceptionReason;


    @Schema(description = "产品处理")
    @ExcelProperty("产品处理")
    private Integer handleType;
    //仓库接收
    @Schema(description = "品质状态", requiredMode = Schema.RequiredMode.REQUIRED, example = "已接收")
    @ExcelProperty("品质状态")
    private String qualityStatus;

    @Schema(description = "产品意见", example = "不对")
    @ExcelProperty("产品意见")
    private String mainReason;                      //品质录入

    @Schema(description = "处理时间")
    @ExcelProperty("处理时间")
    private LocalDateTime handleTime;

    @Schema(description = "处理方法")
    @ExcelProperty("处理方法")
    private String handleMethod;


    //生产
    @Schema(description = "生产状态")
    @ExcelProperty("生产状态")
    private String produceStatus;

    @Schema(description = "生产工序")
    @ExcelProperty("生产工序")
    private String produceStep;

    @Schema(description = "生产维修")
    @ExcelProperty("生产维修")
    private String produceRepair;

    @Schema(description = "完成时间")
    @ExcelProperty("完成时间")
    private LocalDateTime completeTime;




    //仓库
    @Schema(description = "仓库状态")
    @ExcelProperty("仓库状态")
    private String warehouseStatus;


    @Schema(description = "产品SN号")
    @ExcelProperty("产品SN号")
    private String productSn;

    @Schema(description = "失效工站")
    @ExcelProperty("失效工站")
    private String failedWorkstation;

    @Schema(description = "客户物料号")
    @ExcelProperty("客户物料号")
    private String customerMaterialNo;

    @Schema(description = "客户物料描述")
    @ExcelProperty("客户物料描述")
    private String customerMaterialDesc;

    @Schema(description = "客户机器SN")
    @ExcelProperty("客户机器SN")
    private String customerMachineSn;

    @Schema(description = "问题检索")
    @ExcelProperty("问题检索")
    private String problemSearchKey;

    @Schema(description = "问题描述")
    @ExcelProperty("问题描述")
    private String problemDesc;

    @Schema(description = "是否过保(Y：过保修期，N：没过保修期)")
    @ExcelProperty("是否过保(Y：过保修期，N：没过保修期)")
    private String isExpired;

    @Schema(description = "仓位类型(虚仓,实仓)")
    @ExcelProperty("仓位类型(虚仓,实仓)")
    private String storageLocation;


}