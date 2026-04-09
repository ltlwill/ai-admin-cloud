package cn.iocoder.yudao.module.erp.controller.admin.saleopportunitybomrdscore.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 销售机会项目BOM研发积分 Response VO")
@Data
@ExcelIgnoreUnannotated
public class SaleOpportunityBomRdScoreRespVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "7662")
    @ExcelProperty("主键ID")
    private Long id;

    @Schema(description = "研发人ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "17518")
    @ExcelProperty("研发人ID")
    private String developerId;

    @Schema(description = "研发人名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "王五")
    @ExcelProperty("研发人名称")
    private String developerName;

    @Schema(description = "所属年份", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("所属年份")
    private String year;

    @Schema(description = "所属月份", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("所属月份")
    private String month;

    @Schema(description = "完整月份(如2025-09)", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("完整月份(如2025-09)")
    private String fullMonth;

    @Schema(description = "分数")
    @ExcelProperty("分数")
    private BigDecimal score;

    @Schema(description = "状态（0-启用，1-禁用）", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @ExcelProperty("状态（0-启用，1-禁用）")
    private Integer status;

    @Schema(description = "备注", example = "随便")
    @ExcelProperty("备注")
    private String remark;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}