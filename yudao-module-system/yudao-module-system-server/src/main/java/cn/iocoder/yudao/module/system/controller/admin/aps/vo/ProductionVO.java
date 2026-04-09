package cn.iocoder.yudao.module.system.controller.admin.aps.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;
import java.util.Map;

@Data
@Builder
public class ProductionVO {

    // 基础信息
    @Schema(description = "产品系列", requiredMode = Schema.RequiredMode.REQUIRED)
    private String productSeries;    // 产品系列
    @Schema(description = "车间", requiredMode = Schema.RequiredMode.REQUIRED)
    private String workshop;         // 车间
    @Schema(description = "芯片类型", requiredMode = Schema.RequiredMode.REQUIRED)
    private String chipType;         // 芯片类型

    @Schema(description = "成品料号", requiredMode = Schema.RequiredMode.REQUIRED)
    private String materialNumber;   // 成品料号

    @Schema(description = "规格型号", requiredMode = Schema.RequiredMode.REQUIRED)
    private String specification;   // 规格
    @Schema(description = "系列", requiredMode = Schema.RequiredMode.REQUIRED)
    private String series;           // 系列
    @Schema(description = "客户", requiredMode = Schema.RequiredMode.REQUIRED)
    private String customer;         // 客户
    @Schema(description = "壳体", requiredMode = Schema.RequiredMode.REQUIRED)
    private String housing;          // 壳体

    // 芯片信息
    @Schema(description = "芯片路数", requiredMode = Schema.RequiredMode.REQUIRED)
    private Integer chipCircuitCount; // 芯片路数
    @Schema(description = "芯片总数", requiredMode = Schema.RequiredMode.REQUIRED)
    private Integer totalChips;       // 芯片总数
    @Schema(description = "交货日期", requiredMode = Schema.RequiredMode.REQUIRED)
    private String deliveryDate;   //交货日期


    // 库存与订单
    @Schema(description = "未交订单", requiredMode = Schema.RequiredMode.REQUIRED)
    private Integer pendingOrder;     // 未交订单
    @Schema(description = "出货目标", requiredMode = Schema.RequiredMode.REQUIRED)
    private Integer shippingTarget;   // 出货目标
    @Schema(description = "已出货", requiredMode = Schema.RequiredMode.REQUIRED)
    private Integer shippedQuantity;  // 已出货
    @Schema(description = "库存", requiredMode = Schema.RequiredMode.REQUIRED)
    private Integer inventory;        // 库存
    @Schema(description = "WIP", requiredMode = Schema.RequiredMode.REQUIRED)
    private Integer wip;              // 在制品
    @Schema(description = "待投料", requiredMode = Schema.RequiredMode.REQUIRED)
    private Integer toBeFed;          // 待投料

    // 生产信息
    @Schema(description = "芯片档位", requiredMode = Schema.RequiredMode.REQUIRED)
    private String chipGrade;        // 芯片档位
    @Schema(description = "瓶颈环节", requiredMode = Schema.RequiredMode.REQUIRED)
    private String bottleneck;       // 瓶颈环节
    @Schema(description = "工单类型", requiredMode = Schema.RequiredMode.REQUIRED)
    private String workOrderType;    // 工单类型

    // 日期维度数据（假设存储每日产量）
//    private Integer currentMonth01;
//    private Integer currentMonth02;
//    private Integer currentMonth03;
//    private Integer currentMonth04;
//    private Integer currentMonth05;
//    private Integer currentMonth06;
//    private Integer currentMonth07;
//    private Integer currentMonth08;
//    private Integer currentMonth09;
//    private Integer currentMonth10;
//    private Integer currentMonth11;
//    private Integer currentMonth12;
//    private Integer currentMonth13;
//    private Integer currentMonth14;
//    private Integer currentMonth15;
//    private Integer currentMonth16;
//    private Integer currentMonth17;
//    private Integer currentMonth18;
//    private Integer currentMonth19;
//    private Integer currentMonth20;
//    private Integer currentMonth21;
//    private Integer currentMonth22;
//    private Integer currentMonth23;
//    private Integer currentMonth24;
//    private Integer currentMonth25;
//    private Integer currentMonth26;
//    private Integer currentMonth27;
//    private Integer currentMonth28;
//    private Integer currentMonth29;
//    private Integer currentMonth30;
//    private Integer currentMonth31;
//
//    //=== 下个月每日字段（nextMonth01 ~ nextMonth31） ===
//    private Integer nextMonth01;
//    private Integer nextMonth02;
//    private Integer nextMonth03;
//    private Integer nextMonth04;
//    private Integer nextMonth05;
//    private Integer nextMonth06;
//    private Integer nextMonth07;
//    private Integer nextMonth08;
//    private Integer nextMonth09;
//    private Integer nextMonth10;
//    private Integer nextMonth11;
//    private Integer nextMonth12;
//    private Integer nextMonth13;
//    private Integer nextMonth14;
//    private Integer nextMonth15;
//    private Integer nextMonth16;
//    private Integer nextMonth17;
//    private Integer nextMonth18;
//    private Integer nextMonth19;
//    private Integer nextMonth20;
//    private Integer nextMonth21;
//    private Integer nextMonth22;
//    private Integer nextMonth23;
//    private Integer nextMonth24;
//    private Integer nextMonth25;
//    private Integer nextMonth26;
//    private Integer nextMonth27;
//    private Integer nextMonth28;
//    private Integer nextMonth29;
//    private Integer nextMonth30;
//    private Integer nextMonth31;
    //当前月每天的生产数量
    @Schema(description = "当前月每天的生产数量", requiredMode = Schema.RequiredMode.REQUIRED)
    private Map<LocalDate, Integer> currentMonthProduction;
    //下个月每天的生产数量
    @Schema(description = "下个月每天的生产数量", requiredMode = Schema.RequiredMode.REQUIRED)
    private Map<LocalDate, Integer> nextMonthProduction;

    // 其他getter/setter...

    // 可选：添加日期映射（如果需要动态日期处理）
    // private Map<String, Integer> dailyProduction = new HashMap<>();
}
