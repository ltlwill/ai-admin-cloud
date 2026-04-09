package cn.iocoder.yudao.module.erp.controller.admin.producelineprocedure.vo;

import lombok.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 产线工序关系分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ProduceLineProcedurePageReqVO extends PageParam {

    @Schema(description = "车间ID", example = "24072")
    private Long shopFloorId;

    @Schema(description = "车间名称", example = "张三")
    private String shopFloorName;

    @Schema(description = "产线ID", example = "6609")
    private Long produceLineId;

    @Schema(description = "产线名称", example = "张三")
    private String produceLineName;

    @Schema(description = "工序ID", example = "1441")
    private Long workingProcedureId;

    @Schema(description = "工序名称", example = "赵六")
    private String workingProcedureName;

    @Schema(description = "工序分组名")
    private String groupName;

    @Schema(description = "设备数量")
    private Integer deviceQty;

    @Schema(description = "单路工时（S）")
    private BigDecimal singleWorkingHours;

    @Schema(description = "小时产量（路）")
    private BigDecimal hourProduceCircuit;

    @Schema(description = "小时产量（个）")
    private BigDecimal hourProduceQty;

    @Schema(description = "班次时长（H）")
    private BigDecimal shiftHourDuration;

    @Schema(description = "良品率")
    private BigDecimal yieldRate;

    @Schema(description = "稼动率/生产效率")
    private BigDecimal productionEfficiency;

    @Schema(description = "设备日产能(路)")
    private BigDecimal dayProduceCircuit;

    @Schema(description = "设备日产能（个）")
    private BigDecimal dayProduceQty;

    @Schema(description = "设备月产能（路，28D）")
    private BigDecimal monthProduceCircuit;

    @Schema(description = "设备月产能（个，28D）")
    private BigDecimal monthProduceQty;

    @Schema(description = "统计维度（0-按个，1-按路）", example = "1")
    private Integer statisticType;

    @Schema(description = "状态（0-启用，1-禁用）", example = "1")
    private Integer status;

    @Schema(description = "备注", example = "你说的对")
    private String remark;

    @Schema(description = "顺序")
    private Integer sortOrder;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}