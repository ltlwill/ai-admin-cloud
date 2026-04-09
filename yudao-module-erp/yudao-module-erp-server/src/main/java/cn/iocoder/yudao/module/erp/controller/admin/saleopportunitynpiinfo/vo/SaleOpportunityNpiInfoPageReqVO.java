package cn.iocoder.yudao.module.erp.controller.admin.saleopportunitynpiinfo.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 销售机会项目NPI研发信息分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class SaleOpportunityNpiInfoPageReqVO extends PageParam {

    @Schema(description = "销售机会ID", example = "28223")
    private Long opportunityId;

    @Schema(description = "发布人ID", example = "29994")
    private String publisherId;

    @Schema(description = "发布人名称", example = "李四")
    private String publisherName;

    @Schema(description = "审批时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] publishTime;

    @Schema(description = "发布描述")
    private String publishDesc;

    @Schema(description = "发布审批人ID", example = "31059")
//    @ExcelProperty("发布审批人ID")
    private String pubApproverId;

    @Schema(description = "发布审批人名称", example = "芋艿")
    private String pubApproverName;

    @Schema(description = "发布审批时间")
    private LocalDateTime[] pubApproveTime;

    @Schema(description = "发布审批状态(0-未审批,1-审批通过,2-审批不通过)", example = "1")
    private Integer pubApproveStatus;

    @Schema(description = "发布审批意见")
    private String pubApproveComment;

    @Schema(description = "研发人ID", example = "571")
    private String developerId;

    @Schema(description = "研发人员名称", example = "张三")
    private String developerName;

    @Schema(description = "研发接单时间")
    private LocalDateTime rdAcceptTime;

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

    @Schema(description = "审批人ID", example = "31059")
    private String rdApproverId;

    @Schema(description = "审批人名称", example = "芋艿")
    private String rdApproverName;

    @Schema(description = "审批时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] rdApproveTime;

    @Schema(description = "审批状态(0-未审批,1-审批通过,2-审批不通过)", example = "2")
    private Integer rdApproveStatus;

    @Schema(description = "审批意见")
    private String rdApproveComment;

    @Schema(description = "状态（0-启用，1-禁用）", example = "1")
    private Integer status;

    @Schema(description = "备注", example = "你说的对")
    private String remark;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}