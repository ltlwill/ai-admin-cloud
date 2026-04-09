package cn.iocoder.yudao.module.erp.controller.admin.saleopportunityscore.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import jakarta.validation.constraints.*;

@Schema(description = "管理后台 - 工程师项目分数排名新增/修改 Request VO")
@Data
public class SaleOpportunityScoreSaveReqVO {

    @Schema(description = "排名", requiredMode = Schema.RequiredMode.REQUIRED, example = "11741")
    private Long id;

    @Schema(description = "用户ID", example = "1212")
    private String userId;

    @Schema(description = "姓名", requiredMode = Schema.RequiredMode.REQUIRED, example = "王五")
    @NotEmpty(message = "姓名不能为空")
    private String userName;

    @Schema(description = "研发分数", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "研发分数不能为空")
    private String score;

    @Schema(description = "BOM分数", requiredMode = Schema.RequiredMode.REQUIRED)
    private String bomScore;

    @Schema(description = "总分数", requiredMode = Schema.RequiredMode.REQUIRED)
    private String totalScore;

}