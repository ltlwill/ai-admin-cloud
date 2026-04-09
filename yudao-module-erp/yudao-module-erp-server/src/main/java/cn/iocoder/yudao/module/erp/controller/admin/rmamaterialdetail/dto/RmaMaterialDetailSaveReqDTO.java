package cn.iocoder.yudao.module.erp.controller.admin.rmamaterialdetail.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

@Schema(description = "管理后台 - RMA退货申请明细新增/修改 Request VO")
@Data
public class RmaMaterialDetailSaveReqDTO {

    @Schema(description = "id编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "13022")
    private Integer id;

    @Schema(description = "sn号", requiredMode = Schema.RequiredMode.REQUIRED)
//    @NotEmpty(message = "SN号不能为空")
    private String rcardNo;

    @Schema(description = "RMA编号", requiredMode = Schema.RequiredMode.REQUIRED)
    //@NotEmpty(message = "crm的rma编号不能为空")
    private String crmRmaNo;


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

}