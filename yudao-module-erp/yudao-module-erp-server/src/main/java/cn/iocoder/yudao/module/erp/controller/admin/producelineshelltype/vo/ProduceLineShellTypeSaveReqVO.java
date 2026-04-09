package cn.iocoder.yudao.module.erp.controller.admin.producelineshelltype.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import jakarta.validation.constraints.*;

@Schema(description = "管理后台 - 产线壳体关系新增/修改 Request VO")
@Data
public class ProduceLineShellTypeSaveReqVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "14146")
    private Long id;

    @Schema(description = "壳体", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotEmpty(message = "壳体不能为空")
    private String shellType;

    @Schema(description = "车间ID", example = "1180")
    @NotNull(message = "车间不能为空")
    private Long workShopId;

    @Schema(description = "产线ID", example = "20937")
    @NotNull(message = "产线不能为空")
    private Long produceLineId;

    @Schema(description = "产线编码")
    private String produceLineCode;

    @Schema(description = "状态（0-启用，1-禁用）", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
//    @NotNull(message = "状态（0-启用，1-禁用）不能为空")
    private Integer status;

    @Schema(description = "备注", example = "你说的对")
    private String remark;

}