package cn.iocoder.yudao.module.erp.controller.admin.saleopportunityscore.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH;

@Schema(description = "管理后台 - 工程师项目分数排名分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = false)
@ToString(callSuper = true)
public class SaleOpportunityScoreReqVO  {

    @Schema(description = "用户ID", example = "1212")
    private String userId;

    @Schema(description = "姓名", example = "王五")
    private String userName;

    @Schema(description = "研发分数", requiredMode = Schema.RequiredMode.REQUIRED)
    private String score;

    @Schema(description = "BOM分数", requiredMode = Schema.RequiredMode.REQUIRED)
    private String bomScore;

    @Schema(description = "总分数", requiredMode = Schema.RequiredMode.REQUIRED)
    private String totalScore;

    @Schema(description = "分类：1：光学工程师；2：机械工程师")
    private Integer engineerType;

    @Schema(description = "年份")
    private String statisticsYear;

    @Schema(description = "月份")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH)
    private String statisticsMonth;

}