package cn.iocoder.yudao.module.erp.controller.admin.productionplanorderschedule.vo;

import cn.iocoder.yudao.framework.common.pojo.SortablePageParam;
import cn.iocoder.yudao.framework.common.pojo.SortingField;
import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 生产计划单排产分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ProductionPlanOrderSchedulePageReqVO extends SortablePageParam {

    @Schema(description = "计划单表ID", example = "12905")
    private Long planOrderId;

    @Schema(description = "生产计划单编号")
    private String productionPlanNo;

    @Schema(description = "订单编号")
    private String orderNo;

    @Schema(description = "物料编码")
    private String materialCode;

    @Schema(description = "物料名称", example = "芋艿")
    private String materialName;

    @Schema(description = "规格型号描述")
    private String specModel;

    @Schema(description = "排产数量")
    private BigDecimal scheduledQty;

    @Schema(description = "齐套数量")
    private BigDecimal kittedQty;

    @Schema(description = "上线时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private String[] onlineTime;

    @Schema(description = "产出时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private String[] outputTime;

    @Schema(description = "封存状态(0-未封存,1-已封存)", example = "1")
    private Integer sealedStatus;

    @Schema(description = "车间ID")
    private Long workshopId;

    @Schema(description = "产线ID")
    private Long produceLineId;

    @Schema(description = "状态（0-启用，1-禁用）", example = "2")
    private Integer status;

    @Schema(description = "备注", example = "你说的对")
    private String remark;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}