package cn.iocoder.yudao.module.erp.controller.admin.productionplanorder.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Schema(description = "管理后台 - 销售订单 VO")
@Data
public class ProductionPlanOrderScheduleCalcVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "17187")
    private Integer id;

    @Schema(description = "系统编号（唯一）", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "系统编号（唯一）不能为空")
    private String serialNo;

    @Schema(description = "关联的生产计划单编号")
    private String productionPlanNo;

    @Schema(description = "内部订单编号（唯一）")
    private String orderNo;

    @Schema(description = "客户名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "张三")
    @NotEmpty(message = "客户名称不能为空")
    private String customerName;

    @Schema(description = "客户代码（关联客户表）", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "客户代码（关联客户表）不能为空")
    private String customerCode;

    @Schema(description = "客户原始订单号")
    private String customerOrderNo;

    @Schema(description = "下单类型：1-样品 2-量产 3-补单", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "下单类型：1-样品 2-量产 3-补单不能为空")
    private Integer orderType;

    @Schema(description = "物料编码（关联物料表）", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "物料编码（关联物料表）不能为空")
    private String materialCode;

    @Schema(description = "物料名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "芋艿")
    @NotEmpty(message = "物料名称不能为空")
    private String materialName;

    @Schema(description = "规格型号描述")
    private String specModel;

    @Schema(description = "计量单位（如：Pcs、个）", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "计量单位（如：Pcs、个）不能为空")
    private String unit;

    @Schema(description = "出货特殊要求备注")
    private String shipmentNotes;

    @Schema(description = "客户订单数量", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "客户订单数量不能为空")
    private Integer orderQty;

    @Schema(description = "计划下单数量", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "计划下单数量不能为空")
    private Integer planQty;

    @Schema(description = "剩余待交付数量")
    private Integer remainingQty;

    @Schema(description = "客户预估提货日期")
    private String estimatedDeliveryDate;

    @Schema(description = "计划下单日期")
    private String planDate;

    @Schema(description = "审批状态：0-待提交 1-审核中 2-已通过 3-已拒绝", example = "1")
    private Integer approvalStatus;

    @Schema(description = "通用备注信息")
    private String generalNotes;

    @Schema(description = "来源物料编码")
    private String sourceMaterialCode;

    @Schema(description = "来源物料名称")
    private String sourceMaterialName;

    @Schema(description = "芯片路数")
    private Integer chipChannels;

    @Schema(description = "壳体类型")
    private String shellType;

    @Schema(description = "车间")
    private String workShop;

    @Schema(description = "芯片类型")
    private String chipType;

    @Schema(description = "系列")
    private String series;

    @Schema(description = "产品系列")
    private String productSeries;

    @Schema(description = "信息")
    private String message;

    @Schema(description = "车间ID", example = "10895")
    private Long shopFloorId;

    @Schema(description = "车间名称", example = "芋艿")
    private String shopFloorName;

    @Schema(description = "产线ID", example = "30282")
    private Long produceLineId;

    @Schema(description = "产线名称", example = "CWZZZ")
    private String produceLineName;

}