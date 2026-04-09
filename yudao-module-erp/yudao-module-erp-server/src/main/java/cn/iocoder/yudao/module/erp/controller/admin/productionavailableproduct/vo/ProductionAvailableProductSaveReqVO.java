package cn.iocoder.yudao.module.erp.controller.admin.productionavailableproduct.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import jakarta.validation.constraints.*;

@Schema(description = "管理后台 - 生产线可生产产品新增/修改 Request VO")
@Data
public class ProductionAvailableProductSaveReqVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "4073")
    private Long id;

    @Schema(description = "物料编码", example = "26001")
    @NotEmpty(message = "物料编码不能为空")
    private String materialCode;

    @Schema(description = "产品型号", requiredMode = Schema.RequiredMode.REQUIRED, example = "李四")
//    @NotEmpty(message = "产品型号不能为空")
    private String modelName;

    @Schema(description = "车间ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "7713")
    @NotNull(message = "车间ID不能为空")
    private Long shopFloorId;

    @Schema(description = "产线ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "25905")
    @NotNull(message = "产线ID不能为空")
    private Long produceLineId;

    @Schema(description = "产线编号", example = "26001")
    private String produceLineCode;

    @Schema(description = "状态（0-启用，1-禁用）", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "状态（0-启用，1-禁用）不能为空")
    private Integer status;

    @Schema(description = "备注", example = "随便")
    private String remark;

}