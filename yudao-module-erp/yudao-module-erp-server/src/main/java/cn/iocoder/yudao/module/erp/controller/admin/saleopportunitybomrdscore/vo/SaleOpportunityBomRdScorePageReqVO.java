package cn.iocoder.yudao.module.erp.controller.admin.saleopportunitybomrdscore.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 销售机会项目BOM研发积分分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class SaleOpportunityBomRdScorePageReqVO extends PageParam {

    @Schema(description = "研发人ID", example = "17518")
    private String developerId;

    @Schema(description = "研发人名称", example = "王五")
    private String developerName;

    @Schema(description = "所属年份")
    private String year;

    @Schema(description = "所属月份")
    private String month;

    @Schema(description = "完整月份(如2025-09)")
    private String fullMonth;

    @Schema(description = "分数")
    private BigDecimal score;

    @Schema(description = "状态（0-启用，1-禁用）", example = "2")
    private Integer status;

    @Schema(description = "备注", example = "随便")
    private String remark;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}