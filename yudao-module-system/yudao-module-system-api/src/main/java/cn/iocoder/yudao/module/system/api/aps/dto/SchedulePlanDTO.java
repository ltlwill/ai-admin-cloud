package cn.iocoder.yudao.module.system.api.aps.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@Schema(description = "排产计划DTO")
public class SchedulePlanDTO {

    @Schema(description = "交货日期，例如：2025-05-30", example = "2025-05-30")
    private String deliveryDate;

//    @ApiModelProperty(value = "每日总产能，单位路", example = "35000")
//    private Integer capacity;

    @Schema(description = "成品料号", example = "98765")
    private String materialNumber;

    @Schema(description = "规格型号", example = "970D")
    private String specification;

    @Schema(description = "下单数量", example = "30")
    private Integer planCapacity;

    @Schema(description = "芯片路数", example = "20")
    private Integer chipCircuitCount;

    @Schema(description = "壳体", example = "30PZE")
    private String housing;
}
