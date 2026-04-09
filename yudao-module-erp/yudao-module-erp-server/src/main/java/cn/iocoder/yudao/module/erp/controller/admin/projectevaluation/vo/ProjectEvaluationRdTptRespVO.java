package cn.iocoder.yudao.module.erp.controller.admin.projectevaluation.vo;

import cn.iocoder.yudao.framework.common.util.date.DateUtils;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - 项目价值评估 研发TPT VO")
@Data
@ExcelIgnoreUnannotated
public class ProjectEvaluationRdTptRespVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "31941")
    @ExcelProperty("主键")
    private Long id;

    @Schema(description = "项目编号")
    @ExcelProperty("项目编号")
    private String code;

    @Schema(description = "项目名称", example = "王五")
    @ExcelProperty("项目名称")
    private String name;

    @Schema(description = "数据来源(0-CRM同步,1-本系统手动录入)", example = "1")
    private Integer sourceType;

    @Schema(description = "PLM项目编号", example = "123")
    private String plmCode;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @Schema(description = "耗时(天)", example = "2")
    private BigDecimal spendDays;

    @Schema(description = "耗时描述", example = "测试")
    private String spendDaysDesc;

    @Schema(description = "延期比例", example = "10")
    private BigDecimal spendDaysLateRate;

    @Schema(description = "负责人", example = "张三")
    private String responsibleUserName;

    @Schema(description = "类型(0-正常,1-延期,2-超长延期)", example = "1")
    private Integer tptType;

    @Schema(description = "标准耗时(天)", example = "2")
    private BigDecimal standardSpendDays;

}