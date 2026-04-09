package cn.iocoder.yudao.module.erp.controller.admin.productionorder.dto.order;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ErpProductionOrderDTO {

    @Schema(description = "单据编号", example = "XH250804014")
    @NotNull(message = "单据编号不能为空")
    private String no;

    @Schema(description = "单据日期", example = "2025/9/1")
    @NotNull(message = "单据日期不能为空")
    private String orderTime;

    @Schema(description = "单据状态", example = "0-创建，1-审核中，2-已审核")
    private String approvalStatus;

    @Schema(description = "备注", example = "这是一个测试信息")
    private String summary;

    @Schema(description = "金蝶创建人", example = "张三")
    private String kingCreator;

    @Schema(description = "物料编码", example = "D01AA1184")
    @NotNull(message = "物料编码不能为空")
    private String materialCode;

    @Schema(description = "物料名称", example = "10W 915泵源 L1壳体 1 -105μm光纤（R）")
    @NotNull(message = "物料名称不能为空")
    private String materialName;

    @Schema(description = "规格型号", example = "915L10105-R")
    private String specModel;

    @Schema(description = "生产车间", example = "N9XX/小泵")
    @NotNull(message = "生产车间不能为空")
    private String workshop;

    @Schema(description = "生产线", example = "器件-蓝光")
    private String productLine;

    @Schema(description = "单位", example = "如：Pcs、个")
    @NotNull(message = "单位不能为空")
    private String unit;

    @Schema(description = "数量", example = "111")
    @NotNull(message = "数量不能为空")
    private String quantity;

    @Schema(description = "业务状态", example = "0-开工，1-完工，2-计划确认，3-结案")
    private String businessStatus;

    @Schema(description = "下达日期", example = "2025/9/1")
    private String releasedDate;

    @Schema(description = "计划开工日期", example = "2025/9/1")
    private String planWorkDate;

    @Schema(description = "未入库数量", example = "100")
    private String notInStockQty;

    @Schema(description = "合格品入库数量", example = "500")
    private String InStockQty;

    @Schema(description = "领料状态", example = "0-未领料，1-部分领料，2-全部领料")
    private String materialStatus;

    @Schema(description = "PLM生命周期", example = "0-量产，1-试产，2-归档")
    private String plmLifecycle;
}
