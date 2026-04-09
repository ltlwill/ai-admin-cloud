package cn.iocoder.yudao.module.erp.controller.admin.saleopportunityrdstage.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 销售机会项目研发阶段信息分页 Request VO")
@Data
@Builder
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class SaleOpportunityRdStagePageReqVO extends PageParam {

    @Schema(description = "销售机会ID", example = "303")
    private Long opportunityId;

    @Schema(description = "研发人ID", example = "5153")
    private String developerId;

    @Schema(description = "研发人员名称", example = "张三")
    private String developerName;

    @Schema(description = "研发类型(0-光学研发,1-机械研发)", example = "2")
    private Integer rdType;

    @Schema(description = "研发阶段(0-dp0,1-dp1,2-dp2,3-dp3,4-dp4)")
    private Integer rdStage;

    @Schema(description = "研发状态(0-未开始,1-研发中,2-已完成)", example = "1")
    private Integer rdStatus;

    @Schema(description = "研发描述")
    private String rdDesc;

    @Schema(description = "研发开始时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] startTime;

    @Schema(description = "研发结束时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] endTime;

    @Schema(description = "审批人ID", example = "31615")
    private String approverId;

    @Schema(description = "审批人名称", example = "王五")
    private String approverName;

    @Schema(description = "审批时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] approveTime;

    @Schema(description = "审批状态(0-未审批,1-审批通过,2-审批不通过)", example = "1")
    private Integer approveStatus;

    @Schema(description = "审批意见")
    private String approveComment;

    @Schema(description = "状态（0-启用，1-禁用）", example = "2")
    private Integer status;

    @Schema(description = "备注", example = "你猜")
    private String remark;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}