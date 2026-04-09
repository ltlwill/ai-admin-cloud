package cn.iocoder.yudao.module.erp.controller.admin.material.vo;

import io.swagger.v3.oas.annotations.media.Schema;

public class MaterialVO {
    @Schema(description = "ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "28684")
    private Long id;
    @Schema(description = "姓名", requiredMode = Schema.RequiredMode.REQUIRED, example = "test")
    private String name;
}
