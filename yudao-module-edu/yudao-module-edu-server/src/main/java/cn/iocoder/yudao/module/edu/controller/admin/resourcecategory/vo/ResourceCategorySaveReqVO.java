package cn.iocoder.yudao.module.edu.controller.admin.resourcecategory.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import jakarta.validation.constraints.*;

@Schema(description = "管理后台 - EDU培训教育资源分类新增/修改 Request VO")
@Data
public class ResourceCategorySaveReqVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "3659")
    private Long id;

    @Schema(description = "父ID(0-顶级)", requiredMode = Schema.RequiredMode.REQUIRED, example = "9412")
    @NotNull(message = "父ID(0-顶级)不能为空")
    private Long parentId;

    @Schema(description = "名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "李四")
    @NotEmpty(message = "名称不能为空")
    private String name;

    @Schema(description = "资源类型(0:课程中心资源,1:培训中心资源,2:测练中心资源,3:调研管理资源)", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @NotNull(message = "资源类型(0:课程中心资源,1:培训中心资源,2:测练中心资源,3:调研管理资源)不能为空")
    private Integer type;

    @Schema(description = "权重", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    private Integer weight;

    @Schema(description = "状态（0-启用，1-禁用）", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
//    @NotNull(message = "状态（0-启用，1-禁用）不能为空")
    private Integer status;

    @Schema(description = "备注", example = "你说的对")
    private String remark;

}