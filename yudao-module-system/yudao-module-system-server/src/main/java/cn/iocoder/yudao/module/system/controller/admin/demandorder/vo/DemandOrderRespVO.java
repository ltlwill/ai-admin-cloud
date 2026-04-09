package cn.iocoder.yudao.module.system.controller.admin.demandorder.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 需求订单 Response VO")
@Data
@ExcelIgnoreUnannotated
public class DemandOrderRespVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "24663")
    @ExcelProperty("主键ID")
    private Long id;

    @Schema(description = "订单编号")
    @ExcelProperty("订单编号")
    private String orderNo;

    @Schema(description = "物料名称")
    @ExcelProperty("物料名称")
    private String materialName;

    @Schema(description = "物料编码")
    @ExcelProperty("物料编码")
    private String materialCode;

    @Schema(description = "客户名称")
    @ExcelProperty("客户名称")
    private String customerName;

    @Schema(description = "客户编码")
    @ExcelProperty("客户编码")
    private String customerCode;

    @Schema(description = "订单交期", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("订单交期")
    private String orderDeliveryDate;

    @Schema(description = "产品数量")
    @ExcelProperty("产品数量")
    private Integer productQty;

    @Schema(description = "实际库存")
    @ExcelProperty("实际库存")
    private Integer realInventoryQty;

    @Schema(description = "订单状态", example = "1")
    @ExcelProperty("订单状态")
    private Integer orderStatus;

    @Schema(description = "计划开始时间")
    @ExcelProperty("计划开始时间")
    private String planStartTime;

    @Schema(description = "计划结束时间")
    @ExcelProperty("计划结束时间")
    private String planEndTime;

    @Schema(description = "交期差异天数")
    @ExcelProperty("交期差异天数")
    private Integer deliveryDiffDays;

    @Schema(description = "订单进度")
    @ExcelProperty("订单进度")
    private Double orderProgress;

    @Schema(description = "订单优先级")
    @ExcelProperty("订单优先级")
    private Integer orderPriority;

    @Schema(description = "数据来源")
    @ExcelProperty("数据来源")
    private String dataSource;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}