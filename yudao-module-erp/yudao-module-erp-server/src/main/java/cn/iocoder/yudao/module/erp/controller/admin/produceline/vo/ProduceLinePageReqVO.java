package cn.iocoder.yudao.module.erp.controller.admin.produceline.vo;

import lombok.*;

import java.math.BigDecimal;

import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 产线管理分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ProduceLinePageReqVO extends PageParam {

    @Schema(description = "产线编号", example = "1001")
    private Long id;

    @Schema(description = "产线编号", example = "CX1111")
    private String code;

    @Schema(description = "产线名称", example = "张三")
    private String name;

    @Schema(description = "车间编号(即erp_shop_floor表ID)", example = "21343")
    private Long shopFloorId;

    @Schema(description = "状态（0-启用，1-禁用）", example = "1")
    private Integer status;

    @Schema(description = "备注", example = "随便")
    private String remark;

    @Schema(description = "生产周期(天)")
    private BigDecimal productionCycle;

    @Schema(description = "最小产能(个)", example = "333")
    private BigDecimal minCapacityQty;

    @Schema(description = "最大产能(个)", example = "333")
    private BigDecimal maxCapacityQty;

    @Schema(description = "MES产线编号", example = "X21243")
    private String mesWorkLineCode;

    @Schema(description = "每日壳体数量", example = "333")
    private BigDecimal dailyShellTypeQty;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}