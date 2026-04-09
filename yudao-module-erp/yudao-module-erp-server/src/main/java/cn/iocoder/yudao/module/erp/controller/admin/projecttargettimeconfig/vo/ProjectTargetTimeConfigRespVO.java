package cn.iocoder.yudao.module.erp.controller.admin.projecttargettimeconfig.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 项目价值评估目标时间配置 Response VO")
@Data
@ExcelIgnoreUnannotated
public class ProjectTargetTimeConfigRespVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "19745")
//    @ExcelProperty("主键")
    private Long id;

    @Schema(description = "项目阶段", requiredMode = Schema.RequiredMode.REQUIRED, example = "芋艿")
    @ExcelProperty("项目阶段")
    private String stageName;

    @Schema(description = "耗时天数")
    @ExcelProperty("耗时天数")
    private BigDecimal days;

    @Schema(description = "状态（0-启用，1-禁用）", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
//    @ExcelProperty("状态（0-启用，1-禁用）")
    private Integer status;

    @Schema(description = "备注", example = "你猜")
    @ExcelProperty("备注")
    private String remark;

    @Schema(description = "创建时间")
//    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}