package cn.iocoder.yudao.module.erp.controller.admin.saleopportunityscore.vo;

import com.alibaba.excel.annotation.write.style.ColumnWidth;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 工程师项目分数排名 Response VO")
@Data
@ExcelIgnoreUnannotated
public class SaleOpportunityScoreRespVO {

    @Schema(description = "排名", requiredMode = Schema.RequiredMode.REQUIRED, example = "11741")
    @ExcelProperty("排名")
    private Long ranking;

    @Schema(description = "用户ID", example = "1212")
    private String userId;

    @Schema(description = "姓名", requiredMode = Schema.RequiredMode.REQUIRED, example = "王五")
    @ExcelProperty("姓名")
    private String userName;

    @Schema(description = "研发分数", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("研发分数")
    private String score;

    @Schema(description = "BOM分数", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("BOM分数")
    @ColumnWidth(10)
    private String bomScore;

    @Schema(description = "总分数", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("总分数")
    private String totalScore;

    @Schema(description = "分类：1：光学工程师；2：机械工程师", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private Integer engineerType;

}