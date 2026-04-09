package cn.iocoder.yudao.module.erp.controller.admin.producelineprocedure.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 产线工序关系 Response VO")
@Data
@ExcelIgnoreUnannotated
public class ProduceLineProcedureRespVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "31125")
    @ExcelProperty("主键")
    private Long id;

    @Schema(description = "车间ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "24072")
    @ExcelProperty("车间ID")
    private Long shopFloorId;

    @Schema(description = "车间名称", example = "张三")
    @ExcelProperty("车间名称")
    private String shopFloorName;

    @Schema(description = "产线ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "6609")
    @ExcelProperty("产线ID")
    private Long produceLineId;

    @Schema(description = "产线名称", example = "张三")
    @ExcelProperty("产线名称")
    private String produceLineName;

    @Schema(description = "工序ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "1441")
    @ExcelProperty("工序ID")
    private Long workingProcedureId;

    @Schema(description = "工序名称", example = "赵六")
    @ExcelProperty("工序名称")
    private String workingProcedureName;

    @Schema(description = "工序分组编号",example = "1111")
    @ExcelProperty("工序分组名")
    private String groupName;

    @Schema(description = "设备数量")
    @ExcelProperty("设备数量")
    private Integer deviceQty;

    @Schema(description = "单路工时（S）")
    @ExcelProperty("单路工时（S）")
    private BigDecimal singleWorkingHours;

    @Schema(description = "小时产量（路）")
    @ExcelProperty("小时产量（路）")
    private BigDecimal hourProduceCircuit;

    @Schema(description = "小时产量（个）")
    @ExcelProperty("小时产量（个）")
    private BigDecimal hourProduceQty;

    @Schema(description = "班次时长（H）")
    @ExcelProperty("班次时长（H）")
    private BigDecimal shiftHourDuration;

    @Schema(description = "良品率")
    @ExcelProperty("良品率")
    private BigDecimal yieldRate;

    @Schema(description = "稼动率/生产效率")
    @ExcelProperty("稼动率/生产效率")
    private BigDecimal productionEfficiency;

    @Schema(description = "设备日产能(路)")
    @ExcelProperty("设备日产能(路)")
    private BigDecimal dayProduceCircuit;

    @Schema(description = "设备日产能（个）")
    @ExcelProperty("设备日产能（个）")
    private BigDecimal dayProduceQty;

    @Schema(description = "设备月产能（路，28D）")
    @ExcelProperty("设备月产能（路，28D）")
    private BigDecimal monthProduceCircuit;

    @Schema(description = "设备月产能（个，28D）")
    @ExcelProperty("设备月产能（个，28D）")
    private BigDecimal monthProduceQty;

    @Schema(description = "统计维度（0-按个，1-按路）", example = "1")
    @ExcelProperty("统计维度（0-按个，1-按路）")
    private Integer statisticType;

    @Schema(description = "状态（0-启用，1-禁用）", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @ExcelProperty("状态（0-启用，1-禁用）")
    private Integer status;

    @Schema(description = "备注", example = "你说的对")
    @ExcelProperty("备注")
    private String remark;

    @Schema(description = "顺序")
    @ExcelProperty("顺序")
    private Integer sortOrder;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}