package cn.iocoder.yudao.module.erp.controller.admin.rmano.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import jakarta.validation.constraints.*;

@Schema(description = "管理后台 - RMA客退申请编号新增/修改 Request VO")
@Data
public class RmaNoSaveReqVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "13022")
    private Integer id;

    @Schema(description = "日期")
    private Integer day;

    @Schema(description = "序号")
    private Integer no;

    @Schema(description = "完整序号")
    private String fullNo;

    @Schema(description = "状态（0-启用，1-禁用）", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @NotNull(message = "状态（0-启用，1-禁用）不能为空")
    private Integer status;

    @Schema(description = "备注", example = "你猜")
    private String remark;

}