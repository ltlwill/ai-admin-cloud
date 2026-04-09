package cn.iocoder.yudao.module.system.controller.admin.saleorder.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.time.LocalDate;
import java.util.*;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 销售订单主 Response VO")
@Data
@ExcelIgnoreUnannotated
public class SaleOrderRespVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "24638")
    @ExcelProperty("主键ID")
    private Integer id;

    @Schema(description = "系统编号（唯一）", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("系统编号（唯一）")
    private String serialNo;

    @Schema(description = "关联的生产计划单编号")
    @ExcelProperty("关联的生产计划单编号")
    private String productionPlanNo;

    @Schema(description = "内部订单编号（唯一）", requiredMode = Schema.RequiredMode.REQUIRED)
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

    @Schema(description = "物料名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "张三")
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
    private LocalDate estimatedDeliveryDate;

    @Schema(description = "计划下单日期", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("计划下单日期")
    private LocalDate planDate;

    @Schema(description = "审批状态：0-待提交 1-审核中 2-已通过 3-已拒绝", example = "1")
    @ExcelProperty("审批状态：0-待提交 1-审核中 2-已通过 3-已拒绝")
    private Integer approvalStatus;

    @Schema(description = "通用备注信息")
    @ExcelProperty("通用备注信息")
    private String generalNotes;

}