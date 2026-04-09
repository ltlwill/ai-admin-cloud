package cn.iocoder.yudao.module.erp.controller.admin.rmaliabilitydetermination.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 责任判定分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class RmaLiabilityDeterminationPageReqVO extends PageParam {

    @Schema(description = "责任负责人")
    private String manager;

    @Schema(description = "异常类型", example = "不好")
    private String exceptionReason;

    @Schema(description = "责任判断标准")
    private String determinationStandards;

    @Schema(description = "判定结果")
    private String determinateResult;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}