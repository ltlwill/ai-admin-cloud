package cn.iocoder.yudao.module.erp.controller.admin.shopfloor.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import jakarta.validation.constraints.*;

@Schema(description = "管理后台 - 车间管理新增/修改 Request VO")
@Data
public class ShopFloorSaveReqVO {

    @Schema(description = "车间编号（主键,起始值1000）", requiredMode = Schema.RequiredMode.REQUIRED, example = "3134")
    private Long id;

    @Schema(description = "车间名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "张三")
    @NotEmpty(message = "车间名称不能为空")
    private String name;

    @Schema(description = "状态（0-启用，1-禁用）", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @NotNull(message = "状态（0-启用，1-禁用）不能为空")
    private Integer status;

    @Schema(description = "备注", example = "你猜")
    private String remark;

}