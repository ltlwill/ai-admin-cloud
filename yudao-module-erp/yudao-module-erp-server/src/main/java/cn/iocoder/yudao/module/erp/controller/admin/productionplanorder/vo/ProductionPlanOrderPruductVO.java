package cn.iocoder.yudao.module.erp.controller.admin.productionplanorder.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - 生产计划主 Response VO")
@Data
@ExcelIgnoreUnannotated
public class ProductionPlanOrderPruductVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "17187")
    @ExcelProperty("主键ID")
    private Long id;

    @Schema(description = "系统编号（唯一）", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("系统编号（唯一）")
    private String serialNo;

    @Schema(description = "关联的生产计划单编号")
    @ExcelProperty("关联的生产计划单编号")
    private String productionPlanNo;

    @Schema(description = "内部订单编号（唯一）")
    @ExcelProperty("内部订单编号（唯一）")
    private String orderNo;

    @Schema(description = "客户名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "张三")
    @ExcelProperty("客户名称")
    private String customerName;

    @Schema(description = "客户代码（关联客户表）", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("客户代码（关联客户表）")
    private String customerCode;

    @Schema(description = "客户原始订单号")
    @ExcelProperty("客户原始订单号")
    private String customerOrderNo;

    @Schema(description = "下单类型：1-样品 2-量产 3-补单", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @ExcelProperty("下单类型：1-样品 2-量产 3-补单")
    private Integer orderType;

    @Schema(description = "物料编码（关联物料表）", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("物料编码（关联物料表）")
    private String materialCode;

    @Schema(description = "物料名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "芋艿")
    @ExcelProperty("物料名称")
    private String materialName;

    @Schema(description = "规格型号描述")
    @ExcelProperty("规格型号描述")
    private String specModel;

    @Schema(description = "计量单位（如：Pcs、个）", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("计量单位（如：Pcs、个）")
    private String unit;

    @Schema(description = "出货特殊要求备注")
    @ExcelProperty("出货特殊要求备注")
    private String shipmentNotes;

    @Schema(description = "客户订单数量", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("客户订单数量")
    private Integer orderQty;

    @Schema(description = "计划下单数量", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("计划下单数量")
    private Integer planQty;

    @Schema(description = "剩余待交付数量")
    @ExcelProperty("剩余待交付数量")
    private Integer remainingQty;

    @Schema(description = "客户预估提货日期")
    @ExcelProperty("客户预估提货日期")
    private String estimatedDeliveryDate;

    @Schema(description = "计划下单日期")
    @ExcelProperty("计划下单日期")
    private String planDate;

    @Schema(description = "审批状态：0-待提交 1-审核中 2-已通过 3-已拒绝", example = "1")
    @ExcelProperty("审批状态：0-待提交 1-审核中 2-已通过 3-已拒绝")
    private Integer approvalStatus;

    @Schema(description = "通用备注信息")
    @ExcelProperty("通用备注信息")
    private String generalNotes;

    @Schema(description = "订单状态")
    @ExcelProperty("订单状态(0-未排产,1-已排产,2-生产中,3-已完成,4-已终止)")
    private Integer orderStatus;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @Schema(description = "芯片路数")
    @ExcelProperty("芯片路数")
    private Integer chipChannels;

    @Schema(description = "规格型号")
    @ExcelProperty("规格型号")
    private String standard;

    @Schema(description = "壳体类型", example = "1")
    @ExcelProperty("壳体类型")
    private String shellType;

    @Schema(description = "壳体类型精简", example = "23PQ")
    @ExcelProperty("壳体类型精简")
    private String shellTypeUnify;

    @Schema(description = "要货数量", example = "999")
    private Integer requestedDeliveryQty;

    @Schema(description = "已排产数量(即已封存的排产数量)", example = "999")
    private BigDecimal scheduledQty;

    @Schema(description = "客户期望交付日期")
    @ExcelProperty("客户期望交付日期")
    private String requestedDeliveryDate;

    @Schema(description = "优先级")
    @ExcelProperty("优先级")
    private Integer priority;

    @Schema(description = "生产线id")
    private Long produceLineId;

    @Schema(description = "手工库存")
    private BigDecimal manualStock;

    @Schema(description = "录入ID")
    private String entryid;

    @Schema(description = "要货日期")
    private String requestedGoodDate;
}