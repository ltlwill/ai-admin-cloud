package cn.iocoder.yudao.module.erp.controller.admin.productionavailableproduct.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 生产线可生产产品 Response VO")
@Data
@ExcelIgnoreUnannotated
public class ProductionAvailableProductRespVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "4073")
    @ExcelProperty("主键")
    private Long id;

    @Schema(description = "物料编码", example = "26001")
    @ExcelProperty("物料编码")
    private String materialCode;

    @Schema(description = "产品型号", requiredMode = Schema.RequiredMode.REQUIRED, example = "李四")
    @ExcelProperty("产品型号")
    private String modelName;

    @Schema(description = "车间ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "7713")
    @ExcelProperty("车间ID")
    private Long shopFloorId;

    @Schema(description = "产线ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "25905")
    @ExcelProperty("产线ID")
    private Long produceLineId;

    @Schema(description = "产线编号", example = "26001")
    @ExcelProperty("产线编号")
    private String produceLineCode;

    @Schema(description = "状态（0-启用，1-禁用）", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @ExcelProperty("状态（0-启用，1-禁用）")
    private Integer status;

    @Schema(description = "备注", example = "随便")
    @ExcelProperty("备注")
    private String remark;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}