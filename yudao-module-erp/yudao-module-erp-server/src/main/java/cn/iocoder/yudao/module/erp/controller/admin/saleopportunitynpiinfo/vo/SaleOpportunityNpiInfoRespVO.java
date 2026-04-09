package cn.iocoder.yudao.module.erp.controller.admin.saleopportunitynpiinfo.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 销售机会项目NPI研发信息 Response VO")
@Data
@ExcelIgnoreUnannotated
public class SaleOpportunityNpiInfoRespVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "13330")
    @ExcelProperty("主键")
    private Long id;

    @Schema(description = "销售机会ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "28223")
    @ExcelProperty("销售机会ID")
    private Long opportunityId;

    @Schema(description = "发布人ID", example = "29994")
    @ExcelProperty("发布人ID")
    private String publisherId;

    @Schema(description = "发布人名称", example = "李四")
    @ExcelProperty("发布人名称")
    private String publisherName;

    @Schema(description = "审批时间")
    @ExcelProperty("审批时间")
    private LocalDateTime publishTime;

    @Schema(description = "发布描述")
    @ExcelProperty("发布描述")
    private String publishDesc;

    @Schema(description = "发布审批人ID", example = "31059")
//    @ExcelProperty("发布审批人ID")
    private String pubApproverId;

    @Schema(description = "发布审批人名称", example = "芋艿")
    @ExcelProperty("发布审批人名称")
    private String pubApproverName;

    @Schema(description = "发布审批时间")
    @ExcelProperty("发布审批时间")
    private LocalDateTime pubApproveTime;

    @Schema(description = "发布审批状态(0-未审批,1-审批通过,2-审批不通过)", example = "1")
    @ExcelProperty("发布审批状态(0-未审批,1-审批通过,2-审批不通过)")
    private Integer pubApproveStatus;

    @Schema(description = "发布审批意见")
    @ExcelProperty("发布审批意见")
    private String pubApproveComment;

    @Schema(description = "研发人ID", example = "571")
    @ExcelProperty("研发人ID")
    private String developerId;

    @Schema(description = "研发人员名称", example = "张三")
    @ExcelProperty("研发人员名称")
    private String developerName;

    @Schema(description = "研发接单时间")
    @ExcelProperty("研发接单时间")
    private LocalDateTime rdAcceptTime;

    @Schema(description = "研发状态(0-未开始,1-研发中,2-已完成)", example = "1")
    @ExcelProperty("研发状态(0-未开始,1-研发中,2-已完成)")
    private Integer rdStatus;

    @Schema(description = "研发描述")
    @ExcelProperty("研发描述")
    private String rdDesc;

    @Schema(description = "研发开始时间")
    @ExcelProperty("研发开始时间")
    private LocalDateTime startTime;

    @Schema(description = "研发结束时间")
    @ExcelProperty("研发结束时间")
    private LocalDateTime endTime;

    @Schema(description = "审批人ID", example = "31059")
    @ExcelProperty("审批人ID")
    private String rdApproverId;

    @Schema(description = "审批人名称", example = "芋艿")
    @ExcelProperty("审批人名称")
    private String rdApproverName;

    @Schema(description = "审批时间")
    @ExcelProperty("审批时间")
    private LocalDateTime rdApproveTime;

    @Schema(description = "审批状态(0-未审批,1-审批通过,2-审批不通过)", example = "2")
    @ExcelProperty("审批状态(0-未审批,1-审批通过,2-审批不通过)")
    private Integer rdApproveStatus;

    @Schema(description = "审批意见")
    @ExcelProperty("审批意见")
    private String rdApproveComment;

    @Schema(description = "状态（0-启用，1-禁用）", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @ExcelProperty("状态（0-启用，1-禁用）")
    private Integer status;

    @Schema(description = "备注", example = "你说的对")
    @ExcelProperty("备注")
    private String remark;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}