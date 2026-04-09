package cn.iocoder.yudao.module.erp.controller.admin.producecapacitydetail.vo;

import lombok.*;

import java.math.BigDecimal;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 生产产能明细分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ProduceCapacityDetailPageReqVO extends PageParam {

    @Schema(description = "车间ID", example = "3408")
    private Long workShopId;

    @Schema(description = "产线ID", example = "31056")
    private Long produceLineId;

    @Schema(description = "所属年份")
    private String year;

    @Schema(description = "所属月份")
    private String month;

    @Schema(description = "日(每月第几天)")
    private String day;

    @Schema(description = "日期")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private String[] fullDate;

    @Schema(description = "产能")
    private BigDecimal produceCapacity;

    @Schema(description = "状态（0-启用，1-禁用）", example = "2")
    private Integer status;

    @Schema(description = "备注", example = "随便")
    private String remark;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    @Schema(description = "最小年")
    private String minYear;

    @Schema(description = "最小月")
    private String minMonth;

    @Schema(description = "最小日")
    private String minFullDate;

}