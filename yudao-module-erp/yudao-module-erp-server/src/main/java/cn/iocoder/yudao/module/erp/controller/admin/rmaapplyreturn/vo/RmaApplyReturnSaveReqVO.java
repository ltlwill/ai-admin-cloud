package cn.iocoder.yudao.module.erp.controller.admin.rmaapplyreturn.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import jakarta.validation.constraints.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - RMA客退申请新增/修改 Request VO")
@Data
public class RmaApplyReturnSaveReqVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "10100")
    private Integer id;

    @Schema(description = "crm的rma编号(唯一)", requiredMode = Schema.RequiredMode.REQUIRED)
//    @NotEmpty(message = "crm的rma编号(唯一)不能为空")
    private String crmRmaNo;

    @Schema(description = "客户名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "王五")
    @NotEmpty(message = "客户名称不能为空")
    private String customerName;

    @Schema(description = "客户编码", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "客户编码不能为空")
    private String customerCode;

    @Schema(description = "销售员")
    private String salesPerson;

    @Schema(description = "po编号")
    private String poCode;

    @Schema(description = "规格型号", requiredMode = Schema.RequiredMode.REQUIRED)
//    @NotEmpty(message = "规格型号不能为空")
    private String specificationModel;

    @Schema(description = "规格名称", example = "芋艿")
    private String specificationName;

    @Schema(description = "退货数量", example = "10786")
    private Integer returnCount;

    @Schema(description = "产品料号", example = "D01AA859")
    private String materialCode;

    @Schema(description = "产品类型", example = "1")
    private String materialType;

    @Schema(description = "申请时间")
    private LocalDateTime applyTime;

    @Schema(description = "退货时间", requiredMode = Schema.RequiredMode.REQUIRED)
//    @NotNull(message = "退货时间不能为空")
    private String returnTime;

    @Schema(description = "快递单号")
    private String trackNumber;

    @Schema(description = "item")
    private String item;

    @Schema(description = "客退类型", example = "1")
    private String customerReturnType;

    @Schema(description = "仓位类型")
    private String storageLocation;

    @Schema(description = "处理方法")
    private String handleMethod;

    @Schema(description = "是否过保：Y：过保修期，N：没过保修期", requiredMode = Schema.RequiredMode.REQUIRED)
//    @NotEmpty(message = "是否过保不能为空")
    private String isExpired;

    @Schema(description = "是否需要分析报告: Y:需要，N：不需要", requiredMode = Schema.RequiredMode.REQUIRED)
//    @NotEmpty(message = "是否需要分析不能为空")
    private String isAnalysisReport;

    @Schema(description = "客户反馈失效现象", example = "你猜")
    private String failureDescription;

    @Schema(description = "创建用户")
    private String createUser;

    @Schema(description = "更新用户")
    private String updateUser;

    @Schema(description = "审核状态, 0:待申请,1:未审核，2：审核通过，3：审核失败")
    private Integer verify;

    @Schema(description = "审核员ID")
    private Integer verifyPeopleId;

    @Schema(description = "审核人员")
    private String verifyPeople;

    @Schema(description = "审核时间")
    private LocalDateTime verifyTime;

    @Schema(description = "审核意见")
    private String verifyComment;

    @Schema(description = "结单人员")
    private String closePeople;

    @Schema(description = "原因分析")
    private String reasonAnalysis;

    @Schema(description = "纠正措施")
    private String correctiveAction;

    @Schema(description = "工单状态", example = "2")
    private Integer orderStatus;


    @Schema(description = "客户配置ID")
    private Long customerCfgId;

    @Schema(description = "销售负责人ID")
    private String salesLeaderId;

    @Schema(description = "销售负责人名称")
    private String salesLeaderName;

    @Schema(description = "分析配置ID")
    private Long analysisCfgId;

    @Schema(description = "技术负责人ID")
    private String techLeaderId;

    @Schema(description = "技术负责人名称")
    private String techLeaderName;
}