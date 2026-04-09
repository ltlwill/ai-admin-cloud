package cn.iocoder.yudao.module.erp.controller.admin.saleopportunityscore.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 工程师项目分数排名分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class SaleOpportunityScorePageReqVO extends PageParam {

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

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}