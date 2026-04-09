package cn.iocoder.yudao.module.erp.controller.admin.saleopportunitylevel.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

@Schema(description = "管理后台 - 项目等级新增/修改 Request VO")
@Data
public class SaleOpportunityLevelSaveReqVO {

    @Schema(description = "等级id", requiredMode = Schema.RequiredMode.REQUIRED, example = "1667")
    private Integer id;

    @Schema(description = "等级名", example = "赵六")
    private String rankName;

    @Schema(description = "分数")
    private BigDecimal score;

    @Schema(description = "备注", example = "随便")
    private String remark;

    @Schema(description = "状态（0-启用，1-禁用）", example = "2")
    private Integer status;

}