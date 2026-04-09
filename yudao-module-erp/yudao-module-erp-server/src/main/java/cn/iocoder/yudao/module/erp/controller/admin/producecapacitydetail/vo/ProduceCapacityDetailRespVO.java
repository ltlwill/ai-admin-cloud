package cn.iocoder.yudao.module.erp.controller.admin.producecapacitydetail.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.math.BigDecimal;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 生产产能明细 Response VO")
@Data
@ExcelIgnoreUnannotated
public class ProduceCapacityDetailRespVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "31333")
    @ExcelProperty("主键")
    private Long id;

    @Schema(description = "车间ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "3408")
    @ExcelProperty("车间ID")
    private Long workShopId;

    @Schema(description = "产线ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "31056")
    @ExcelProperty("产线ID")
    private Long produceLineId;

    @Schema(description = "所属年份")
    @ExcelProperty("所属年份")
    private String year;

    @Schema(description = "所属月份")
    @ExcelProperty("所属月份")
    private String month;

    @Schema(description = "日(每月第几天)")
    @ExcelProperty("日(每月第几天)")
    private String day;

    @Schema(description = "日期")
    @ExcelProperty("日期")
    private String fullDate;

    @Schema(description = "产能")
    @ExcelProperty("产能")
    private BigDecimal produceCapacity;

    @Schema(description = "状态（0-启用，1-禁用）", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @ExcelProperty("状态（0-启用，1-禁用）")
    private Integer status;

    @Schema(description = "备注", example = "随便")
    @ExcelProperty("备注")
    private String remark;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}