package cn.iocoder.yudao.module.erp.controller.admin.schedule.vo;

import lombok.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY;
import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - ERP排产计划分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ErpScheduleOrderPageReqVO extends PageParam {

    @Schema(description = "工单号")
    private String workNo;

    @Schema(description = "生产计划单号", example = "20250603003")
    private String productionPlanNo;

    @Schema(description = "工单类型：1-普通工单 2-特殊工单", example = "1")
    private Integer orderType;

    @Schema(description = "产品代码")
    private String materialCode;

    @Schema(description = "产品名称", example = "芋艿")
    private String materialName;

    @Schema(description = "规格型号")
    private String specModel;

    @Schema(description = "车间id", example = "19817")
    private Long workshopId;

    @Schema(description = "产线id", example = "19817")
    private Long produceLineId;

    @Schema(description = "数量")
    private Integer scheduleQty;

    @Schema(description = "开工日期")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY)
    private String[] startWorkDate;

    @Schema(description = "完工日期")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY)
    private String[] completeWorkDate;

    @Schema(description = "备注", example = "你猜")
    private String remark;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    @Schema(description = "客户预估提货日期")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private String[] estimatedDeliveryDate;

    @Schema(description = "壳体类型")
    private String shellType;

}