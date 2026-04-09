package cn.iocoder.yudao.module.system.controller.admin.saleorder.vo;

import lombok.*;

import java.time.LocalDate;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 销售订单主分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class SaleOrderPageReqVO extends PageParam {

    @Schema(description = "系统编号（唯一）")
    private String serialNo;

    @Schema(description = "关联的生产计划单编号")
    private String productionPlanNo;

    @Schema(description = "内部订单编号（唯一）")
    private String orderNo;

    @Schema(description = "客户名称", example = "张三")
    private String customerName;

    @Schema(description = "客户代码（关联客户表）")
    private String customerCode;

    @Schema(description = "客户原始订单号")
    private String customerOrderNo;

    @Schema(description = "下单类型：1-样品 2-量产 3-补单", example = "1")
    private Integer orderType;

    @Schema(description = "物料编码（关联物料表）")
    private String materialCode;

    @Schema(description = "物料名称", example = "张三")
    private String materialName;

    @Schema(description = "规格型号描述")
    private String specModel;

    @Schema(description = "计量单位（如：Pcs、个）")
    private String unit;

    @Schema(description = "出货特殊要求备注")
    private String shipmentNotes;

    @Schema(description = "客户订单数量")
    private Integer orderQty;

    @Schema(description = "计划下单数量")
    private Integer planQty;

    @Schema(description = "剩余待交付数量")
    private Integer remainingQty;

    @Schema(description = "客户预估提货日期")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDate[] estimatedDeliveryDate;

    @Schema(description = "计划下单日期")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDate[] planDate;

    @Schema(description = "审批状态：0-待提交 1-审核中 2-已通过 3-已拒绝", example = "1")
    private Integer approvalStatus;

    @Schema(description = "通用备注信息")
    private String generalNotes;

}