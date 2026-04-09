package cn.iocoder.yudao.module.system.controller.admin.demandorder.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import jakarta.validation.constraints.*;

@Schema(description = "管理后台 - 需求订单新增/修改 Request VO")
@Data
public class DemandOrderSaveReqVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "24663")
    private Long id;

    @Schema(description = "订单编号")
    @NotEmpty(message = "订单交期不能为空")
    private String orderNo;

    @Schema(description = "物料名称")
    @NotEmpty(message = "订单交期不能为空")
    private String materialName;

    @Schema(description = "物料编码")
    @NotEmpty(message = "订单交期不能为空")
    private String materialCode;

    @Schema(description = "客户名称")
    private String customerName;

    @Schema(description = "客户编码")
    private String customerCode;

    @Schema(description = "订单交期", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "订单交期不能为空")
    private String orderDeliveryDate;

    @Schema(description = "产品数量")
    private Integer productQty;

    @Schema(description = "实际库存")
    private Integer realInventoryQty;

    @Schema(description = "订单状态", example = "1")
    private Integer orderStatus;

    @Schema(description = "计划开始时间")
    private String planStartTime;

    @Schema(description = "计划结束时间")
    private String planEndTime;

    @Schema(description = "交期差异天数")
    private Integer deliveryDiffDays;

    @Schema(description = "订单进度")
    private Double orderProgress;

    @Schema(description = "订单优先级")
    private Integer orderPriority;

    @Schema(description = "数据来源")
    private String dataSource;

}