package cn.iocoder.yudao.module.system.controller.admin.materials.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import jakarta.validation.constraints.*;

@Schema(description = "管理后台 - 系统物料新增/修改 Request VO")
@Data
public class MaterialsSaveReqVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "24029")
    private Integer id;

    @Schema(description = "物料编码", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "物料编码不能为空")
    private String materialCode;

    @Schema(description = "物料名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "张三")
    @NotEmpty(message = "物料名称不能为空")
    private String materialName;

    @Schema(description = "规格型号")
    private String specification;

    @Schema(description = "芯片路数")
    private Integer chipChannels;

    @Schema(description = "壳体类型", example = "2")
    private String shellType;

    @Schema(description = "产品系列")
    private String productSeries;

    @Schema(description = "车间")
    private String workshop;

    @Schema(description = "芯片类型", example = "2")
    private String chipType;

    @Schema(description = "系列")
    private String series;

}