package cn.iocoder.yudao.module.erp.controller.admin.productionplanorder.vo;

import cn.iocoder.yudao.module.erp.controller.admin.productionplanorderschedule.vo.ProductionPlanOrderScheduleRespVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.util.List;

@Schema(description = "管理后台 - 销售订单主新增/修改 Request VO")
@Data
public class ProductionPlanOrderSaveReqVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "17187")
    private Long id;

    @Schema(description = "系统编号（唯一）", requiredMode = Schema.RequiredMode.REQUIRED)
//    @NotEmpty(message = "系统编号（唯一）不能为空")
    private String serialNo;

    @Schema(description = "关联的生产计划单编号")
    private String productionPlanNo;

    @Schema(description = "内部订单编号（唯一）")
    private String orderNo;

    @Schema(description = "客户名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "张三")
//    @NotEmpty(message = "客户名称不能为空")
    private String customerName;

    @Schema(description = "客户代码（关联客户表）", requiredMode = Schema.RequiredMode.REQUIRED)
//    @NotEmpty(message = "客户代码（关联客户表）不能为空")
    private String customerCode;

    @Schema(description = "客户原始订单号")
    private String customerOrderNo;

    @Schema(description = "下单类型：1-样品 2-量产 3-补单", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
//    @NotNull(message = "下单类型：1-样品 2-量产 3-补单不能为空")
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
//    @NotEmpty(message = "计量单位（如：Pcs、个）不能为空")
    private String unit;

    @Schema(description = "出货特殊要求备注")
    private String shipmentNotes;

    @Schema(description = "客户订单数量", requiredMode = Schema.RequiredMode.REQUIRED)
//    @NotNull(message = "客户订单数量不能为空")
    private Integer orderQty;

    @Schema(description = "计划下单数量", requiredMode = Schema.RequiredMode.REQUIRED)
//    @NotNull(message = "计划下单数量不能为空")
    private Integer planQty;

    @Schema(description = "剩余待交付数量")
    private BigDecimal remainingQty;

    @Schema(description = "客户预估提货日期")
    private String estimatedDeliveryDate;

    @Schema(description = "计划下单日期")
    private String planDate;

    @Schema(description = "审批状态：0-待提交 1-审核中 2-已通过 3-已拒绝", example = "1")
    private Integer approvalStatus;

    @Schema(description = "通用备注信息")
    private String generalNotes;

    @Schema(description = "订单状态")
    private Integer orderStatus;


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

    @Schema(description = " 产线ID")
    private Long produceLineId;

    @Schema(description = " 手动库存", example = "999")
    private BigDecimal manualStock;

    @Schema(description = "是否排产(0-不排产,1-排产)", example = "1")
    private Integer scheduleState;

    @Schema(description = "排产明细")
    private List<ProductionPlanOrderScheduleRespVO> scheduleDetail;

}