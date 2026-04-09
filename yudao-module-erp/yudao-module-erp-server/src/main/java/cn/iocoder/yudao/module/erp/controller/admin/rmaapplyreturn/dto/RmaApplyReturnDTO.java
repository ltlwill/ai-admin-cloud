/**
 * @author TianLong Liu
 * @date 2026-01-08 15:06:20
 * @description
 */

package cn.iocoder.yudao.module.erp.controller.admin.rmaapplyreturn.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import lombok.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;
import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

/**
 * @author TianLong Liu
 * @date 2026-01-08 15:06:20
 */

@Schema(description = "管理后台 - RMA客退申请DTO")
@Data
@Builder
@ToString(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
public class RmaApplyReturnDTO {

    @Schema(description = "编号(唯一)", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "编号(唯一)不能为空")
    private String crmRmaNo;

    @Schema(description = "客户名称", example = "XX激光技术有限公司")
    private String customerName;

    @Schema(description = "客户编码", example = "XHC0010")
//    @NotEmpty(message = "客户编码不能为空")
    private String customerCode;

    @Schema(description = "销售员", example = "王五")
    private String salesPerson;

    @Schema(description = "规格型号", requiredMode = Schema.RequiredMode.REQUIRED, example = "976D690220-L")
    @NotEmpty(message = "规格型号不能为空")
    private String specificationModel;

    @Schema(description = "退货数量", example = "100")
    private Integer returnCount;

    @Schema(description = "产品料号", example = "D01AA859")
    private String materialCode;

    @Schema(description = "产品类型", example = "器件-9XX")
    private String materialType;

    @Schema(description = "申请时间", example = "2025-12-30 16:58")
    private String applyTime;

    @Schema(description = "退货时间", requiredMode = Schema.RequiredMode.REQUIRED, example = "2025-12-30 16:58")
//    @NotNull(message = "退货时间不能为空")
    private String returnTime;

    @Schema(description = "客退类型", example = "虚仓：对账时不扣款")
    private String customerReturnType;

    @Schema(description = "仓位类型", example = "虚仓")
    private String storageLocation;

    @Schema(description = "处理方法", example = "维修")
    private String handleMethod;

    @Schema(description = "是否过保：Y：过保修期，N：没过保修期", requiredMode = Schema.RequiredMode.REQUIRED)
//    @NotEmpty(message = "是否过保：Y：过保修期，N：没过保修期不能为空")
    private String isExpired;

    @Schema(description = "是否需要分析报告: Y:需要，N：不需要", requiredMode = Schema.RequiredMode.REQUIRED)
//    @NotEmpty(message = "是否需要分析报告: Y:需要，N：不需要不能为空")
    private String isAnalysisReport;

    @Schema(description = "客户反馈失效现象", example = "输出功率异常：功率不稳定、功率下降")
    private String failureDescription;

}
