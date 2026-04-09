package cn.iocoder.yudao.module.erp.controller.admin.rmacustomerinfo.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import jakarta.validation.constraints.*;

@Schema(description = "管理后台 - RMA客户信息新增/修改 Request VO")
@Data
public class RmaCustomerInfoSaveReqVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "12423")
    private Long id;

    @Schema(description = "客户编码", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "客户编码不能为空")
    private String code;

    @Schema(description = "客户名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "李四")
    @NotEmpty(message = "客户名称不能为空")
    private String name;

    @Schema(description = "客户账号", requiredMode = Schema.RequiredMode.REQUIRED, example = "8886")
    @NotEmpty(message = "客户账号不能为空")
    private String account;

    @Schema(description = "客户密码")
    private String password;

    @Schema(description = "销售负责人ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "18394")
    @NotEmpty(message = "销售负责人ID不能为空")
    private String salerId;

    @Schema(description = "销售负责人名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "王五")
    @NotEmpty(message = "销售负责人名称不能为空")
    private String salerName;

    @Schema(description = "状态（0-启用，1-禁用）", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "状态（0-启用，1-禁用）不能为空")
    private Integer status;

    @Schema(description = "备注", example = "你猜")
    private String remark;

}