package cn.iocoder.yudao.module.erp.controller.admin.productionplanorderkit.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 生产计划单齐套 Response VO")
@Data
@ExcelIgnoreUnannotated
public class ProductionPlanOrderKitRespVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "15760")
    @ExcelProperty("主键ID")
    private Long id;

    @Schema(description = "计划单表ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "6409")
    @ExcelProperty("计划单表ID")
    private Long planOrderId;

    @Schema(description = "生产计划单编号")
    @ExcelProperty("生产计划单编号")
    private String productionPlanNo;

    @Schema(description = "订单编号")
    @ExcelProperty("订单编号")
    private String orderNo;

    @Schema(description = "物料编码", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("物料编码")
    private String materialCode;

    @Schema(description = "物料名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "王五")
    @ExcelProperty("物料名称")
    private String materialName;

    @Schema(description = "规格型号描述")
    @ExcelProperty("规格型号描述")
    private String specModel;

    @Schema(description = "齐套数量")
    @ExcelProperty("齐套数量")
    private BigDecimal kittedQty;

    @Schema(description = "上线时间")
    @ExcelProperty("上线时间")
    private String kittedTime;

    @Schema(description = "状态（0-启用，1-禁用）", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @ExcelProperty("状态（0-启用，1-禁用）")
    private Integer status;

    @Schema(description = "备注", example = "你猜")
    @ExcelProperty("备注")
    private String remark;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}