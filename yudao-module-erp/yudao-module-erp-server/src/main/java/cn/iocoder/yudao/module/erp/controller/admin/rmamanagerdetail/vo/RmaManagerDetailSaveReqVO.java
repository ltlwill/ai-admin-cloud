package cn.iocoder.yudao.module.erp.controller.admin.rmamanagerdetail.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import jakarta.validation.constraints.*;

@Schema(description = "管理后台 - RMA退货管理明细新增/修改 Request VO")
@Data
public class RmaManagerDetailSaveReqVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "18053")
    private Integer id;

    @Schema(description = "用户id", requiredMode = Schema.RequiredMode.REQUIRED, example = "16000")
    @NotNull(message = "用户id不能为空")
    private Integer userId;

    @Schema(description = "用户别名", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "用户别名不能为空")
    private String userAlias;

    @Schema(description = "退货类型", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "退货类型不能为空")
    private Integer returnType;

    @Schema(description = "产品类型", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @NotNull(message = "产品类型不能为空")
    private Integer productType;

}