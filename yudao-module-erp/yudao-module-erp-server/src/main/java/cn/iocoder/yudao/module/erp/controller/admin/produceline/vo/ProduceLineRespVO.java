package cn.iocoder.yudao.module.erp.controller.admin.produceline.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 产线管理 Response VO")
@Data
@ExcelIgnoreUnannotated
public class ProduceLineRespVO {

    @Schema(description = "编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "25372")
    @ExcelProperty("编号")
    private Long id;

    @Schema(description = "产线编号", example = "CX1111")
    @ExcelProperty("产线编号")
    private String code;

    @Schema(description = "产线名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "张三")
    @ExcelProperty("产线名称")
    private String name;

    @Schema(description = "车间编号(即erp_shop_floor表ID)", requiredMode = Schema.RequiredMode.REQUIRED, example = "21343")
    @ExcelProperty("车间编号(即erp_shop_floor表ID)")
    private Long shopFloorId;

    @Schema(description = "状态（0-启用，1-禁用）", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @ExcelProperty("状态（0-启用，1-禁用）")
    private Integer status;

    @Schema(description = "备注", example = "随便")
    @ExcelProperty("备注")
    private String remark;

    @Schema(description = "生产周期(天)")
    @ExcelProperty("生产周期(天)")
    private BigDecimal productionCycle;

    @Schema(description = "最小产能(个)", example = "333")
    @ExcelProperty("最小产能(个)")
    private BigDecimal minCapacityQty;

    @Schema(description = "最大产能(个)", example = "333")
    @ExcelProperty("最大产能(个)")
    private BigDecimal maxCapacityQty;

    @Schema(description = "MES产线编号", example = "X21243")
    @ExcelProperty("MES产线编号")
    private String mesWorkLineCode;

    @Schema(description = "每日壳体数量", example = "333")
    @ExcelProperty("每日壳体数量")
    private BigDecimal dailyShellTypeQty;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}