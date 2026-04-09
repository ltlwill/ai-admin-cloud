package cn.iocoder.yudao.module.erp.controller.admin.rmaapplyreturn.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - RMA客退申请 Response VO")
@Data
@ExcelIgnoreUnannotated
public class RmaApplyReturnRespVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "10100")
    @ExcelProperty("主键")
    private Integer id;

    @Schema(description = "crm的rma编号(唯一)", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("crm的rma编号(唯一)")
    private String crmRmaNo;

    @Schema(description = "客户名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "王五")
    @ExcelProperty("客户名称")
    private String customerName;

    @Schema(description = "客户编码", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("客户编码")
    private String customerCode;

    @Schema(description = "销售员")
    @ExcelProperty("销售员")
    private String salesPerson;

    @Schema(description = "po编号")
    @ExcelProperty("po编号")
    private String poCode;

    @Schema(description = "规格型号", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("规格型号")
    private String specificationModel;

    @Schema(description = "规格名称", example = "芋艿")
    @ExcelProperty("规格名称")
    private String specificationName;

    @Schema(description = "退货数量", example = "10786")
    @ExcelProperty("退货数量")
    private Integer returnCount;

    @Schema(description = "产品料号", example = "D01AA859")
    private String materialCode;

    @Schema(description = "产品类型", example = "1")
    @ExcelProperty("产品类型")
    private String materialType;

    @Schema(description = "申请时间")
    @ExcelProperty("申请时间")
    private LocalDateTime applyTime;

    @Schema(description = "退货时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("退货时间")
    private String returnTime;

    @Schema(description = "快递单号")
    @ExcelProperty("快递单号")
    private String trackNumber;

    @Schema(description = "item")
    @ExcelProperty("item")
    private String item;

    @Schema(description = "客退类型", example = "1")
    @ExcelProperty("客退类型")
    private String customerReturnType;

    @Schema(description = "仓位类型")
    @ExcelProperty("仓位类型")
    private String storageLocation;

    @Schema(description = "处理方法")
    @ExcelProperty("处理方法")
    private String handleMethod;

    @Schema(description = "是否过保：Y：过保修期，N：没过保修期", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("是否过保：Y：过保修期，N：没过保修期")
    private String isExpired;

    @Schema(description = "是否需要分析报告: Y:需要，N：不需要", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("是否需要分析报告: Y:需要，N：不需要")
    private String isAnalysisReport;

    @Schema(description = "客户反馈失效现象", example = "你猜")
    @ExcelProperty("客户反馈失效现象")
    private String failureDescription;

    @Schema(description = "是否有效：Y有效，N无效", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("是否有效：Y有效，N无效")
    private String isVaild;

    @Schema(description = "创建用户")
    @ExcelProperty("创建用户")
    private String createUser;

    @Schema(description = "更新用户")
    @ExcelProperty("更新用户")
    private String updateUser;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @Schema(description = "审核状态, 0:待申请,1:未审核，2：审核通过，3：审核失败")
    @ExcelProperty("审核状态, 0:待申请,1:未审核，2：审核通过，3：审核失败")
    private Integer verify;

    @Schema(description = "审核员ID")
    @ExcelProperty("审核员ID")
    private Integer verifyPeopleId;

    @Schema(description = "审核人员")
    @ExcelProperty("审核人员")
    private String verifyPeople;

    @Schema(description = "审核时间")
    @ExcelProperty("审核时间")
    private LocalDateTime verifyTime;

    @Schema(description = "审核意见")
    @ExcelProperty("审核意见")
    private String verifyComment;

    @Schema(description = "结单人员")
    @ExcelProperty("结单人员")
    private String closePeople;

    @Schema(description = "原因分析")
    @ExcelProperty("原因分析")
    private String reasonAnalysis;

    @Schema(description = "纠正措施")
    @ExcelProperty("纠正措施")
    private String correctiveAction;

    @Schema(description = "工单状态", example = "2")
    @ExcelProperty("工单状态")
    private Integer orderStatus;


    @Schema(description = "客户配置ID")
    private Long customerCfgId;

    @Schema(description = "销售负责人ID")
    private String salesLeaderId;

    @Schema(description = "销售负责人名称")
    @ExcelProperty("销售负责人名称")
    private String salesLeaderName;

    @Schema(description = "分析配置ID")
    private Long analysisCfgId;

    @Schema(description = "技术负责人ID")
    private String techLeaderId;

    @Schema(description = "技术负责人名称")
    @ExcelProperty("技术负责人名称")
    private String techLeaderName;

}