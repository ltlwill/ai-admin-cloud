package cn.iocoder.yudao.module.erp.controller.admin.productionplanorder.vo;

import cn.iocoder.yudao.module.erp.controller.admin.product.vo.product.ErpProductRespVO;
import cn.iocoder.yudao.module.erp.controller.admin.productionplanorderschedule.vo.ProductionPlanOrderScheduleRespVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 销售订单主 Response VO")
@Data
@ExcelIgnoreUnannotated
public class ProductionPlanOrderRespVO {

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
//    @ExcelProperty("剩余待交付数量")
    private Integer remainingQty;

    @Schema(description = "剩余未出数量")
    @ExcelProperty("剩余未出数量")
    private BigDecimal remainOutQty;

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

    @Schema(description = "车间ID")
    private Long shopFloorId;

    @Schema(description = "车间名称")
    private String shopFloorName;

    @Schema(description = "产线ID")
    private Long produceLineId;

    @Schema(description = "产线编号")
    private String produceLineCode;

    @Schema(description = "产线名称")
    private String produceLineName;

    @Schema(description = "开工日期")
    @ExcelProperty("开工日期")
    private String startWorkDate;

    @Schema(description = "完工日期")
    @ExcelProperty("完工日期")
    private String completeWorkDate;

    @Schema(description = "下单时间", example = "2025/10/01")
//    @NotNull(message = "下单时间不能为空")
    private String orderTime;

    @Schema(description = "销售员", example = "王五")
    private String saleUserName;

    @Schema(description = "业务终止状态：0-业务终止 1-正常", example = "1")
    private Integer status;

    @Schema(description = "关闭状态(0-已关闭,1-正常)", example = "1")
    private Integer closeStatus;

    @Schema(description = "销售数量", example = "200")
    private BigDecimal totalCount;

    @Schema(description = "合计产品价格，单位：元", example = "200")
    private BigDecimal totalProductPrice;

    @Schema(description = "合计税额，单位：元", example = "200")
    private BigDecimal totalTaxPrice;

    @Schema(description = "摘要", example = "飒飒飒")
    private String summary;

    @Schema(description = "累计出库数量", example = "200")
    private BigDecimal outCount;

    @Schema(description = "累计退货数量", example = "200")
    private BigDecimal returnCount;

    @Schema(description = "金蝶创建人", example = "啊啊")
    private String kingCreator;

    @Schema(description = "销售合同编号", example = "xxc1212")
    private String saleContractNo;

    @Schema(description = "产品线", example = "蓝光")
    private String productLine;

    @Schema(description = "客户物料编码", example = "XX221212")
    private String customerMaterialCode;

    @Schema(description = "客户物料名称", example = "测试")
    private String customerMaterialName;

    @Schema(description = "即时库存", example = "111")
    private BigDecimal realTimeStock;

    @Schema(description = "单价", example = "999")
    private BigDecimal unitPrice;

    @Schema(description = "要货日期", example = "2025/10/01")
    private String requestedDeliveryDate;

    @Schema(description = "要货日期", example = "2025-11-11")
    private String requestedGoodDate;

    @Schema(description = "计划交货日期", example = "2025/10/07")
    private String planDeliveryDate;

    @Schema(description = "要货数量", example = "999")
    private BigDecimal requestedDeliveryQty;

    @Schema(description = "优先级", example = "3")
    private Integer priority;

    @Schema(description = "排产数量", example = "999")
    private BigDecimal scheduledQty;

    @Schema(description = "待排产数量", example = "999")
    private BigDecimal waitScheduledQty;

    @Schema(description = "总需求数量", example = "999")
    private BigDecimal totalRequestedDeliveryQty;

    @Schema(description = " 齐套数量", example = "999")
    private BigDecimal kittedQty;

    @Schema(description = " 上线时间", example = "2025/10/07")
    private String onlineTime;

    @Schema(description = " 产出时间", example = "2025/10/07")
    private String outputTime;

    @Schema(description = "数据类型(0-ERP同步,1-手动录入)", example = "1")
    private Short dataType;

    @Schema(description = "车间ID")
    private Long workshopId;

    @Schema(description = "车间名称")
    private String workshopName;

    @Schema(description = " wip数量", example = "999")
    private Integer wipQty;

    @Schema(description = "订单wip数量", example = "999")
    private BigDecimal orderWipQty;

    @Schema(description = " 手动库存", example = "999")
    private BigDecimal manualStock;

    @Schema(description = "是否排产(0-不排产,1-排产)", example = "1")
    private Integer scheduleState;

    @Schema(description = "录入ID")
    private String entryid;

    @Schema(description = "基础物料信息")
    private ErpProductRespVO erpProduct;

    @Schema(description = "排产明细")
    private List<ProductionPlanOrderScheduleRespVO> scheduleDetail;
}