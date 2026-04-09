package cn.iocoder.yudao.module.erp.controller.admin.producecapacitydetail.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.math.BigDecimal;
import java.util.*;
import jakarta.validation.constraints.*;

@Schema(description = "管理后台 - 生产产能明细新增/修改 Request VO")
@Data
public class ProduceCapacityDetailSaveReqVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "31333")
    private Long id;

    @Schema(description = "车间ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "3408")
    @NotNull(message = "车间ID不能为空")
    private Long workShopId;

    @Schema(description = "产线ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "31056")
    @NotNull(message = "产线ID不能为空")
    private Long produceLineId;

    @Schema(description = "所属年份")
    private String year;

    @Schema(description = "所属月份")
    private String month;

    @Schema(description = "日(每月第几天)")
    private String day;

    @Schema(description = "日期")
    private String fullDate;

    @Schema(description = "产能")
    private BigDecimal produceCapacity;

    @Schema(description = "状态（0-启用，1-禁用）", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @NotNull(message = "状态（0-启用，1-禁用）不能为空")
    private Integer status;

    @Schema(description = "备注", example = "随便")
    private String remark;

}