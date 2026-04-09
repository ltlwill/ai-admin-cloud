package cn.iocoder.yudao.module.erp.controller.admin.projectrdtimeconfig.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 项目研发时间配置分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ProjectRdTimeConfigPageReqVO extends PageParam {

    @Schema(description = "项目阶段", example = "李四")
    private String stageName;

    @Schema(description = "耗时天数")
    private BigDecimal days;

    @Schema(description = "责任人ID", example = "1756")
    private String responsibleUserId;

    @Schema(description = "责任人名称", example = "赵六")
    private String responsibleUserName;

    @Schema(description = "状态（0-启用，1-禁用）", example = "2")
    private Integer status;

    @Schema(description = "备注", example = "随便")
    private String remark;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}