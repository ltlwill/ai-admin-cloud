package cn.iocoder.yudao.module.erp.controller.admin.productionorder.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 生产列 Response VO")
@Data
@ExcelIgnoreUnannotated
public class ProductionOrderRespVO {

    @Schema(description = "ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "15310")
    @ExcelProperty("ID")
    private Integer id;

    @Schema(description = "单据编号（XH250804014）")
    @ExcelProperty("单据编号（XH250804014）")
    private String no;

    @Schema(description = "单据日期（2025/9/1）")
    @ExcelProperty("单据日期（2025/9/1）")
    private String orderTime;

    @Schema(description = "单据状态（0-创建，1-审核中，2-已审核）", example = "2")
    @ExcelProperty("单据状态（0-创建，1-审核中，2-已审核）")
    private String approvalStatus;

    @Schema(description = "备注（这是一个测试信息）")
    @ExcelProperty("备注（这是一个测试信息）")
    private String summary;

    @Schema(description = "金蝶创建人（张三）")
    @ExcelProperty("金蝶创建人（张三）")
    private String kingCreator;

    @Schema(description = "物料编码（D01AA1184）")
    @ExcelProperty("物料编码（D01AA1184）")
    private String materialCode;

    @Schema(description = "物料名称（10W 915泵源 L1壳体 1 -105μm光纤（R））", example = "王五")
    @ExcelProperty("物料名称（10W 915泵源 L1壳体 1 -105μm光纤（R））")
    private String materialName;

    @Schema(description = "规格型号（915L10105-R）")
    @ExcelProperty("规格型号（915L10105-R）")
    private String specModel;

    @Schema(description = "生产车间（N9XX/小泵）")
    @ExcelProperty("生产车间（N9XX/小泵）")
    private String workshop;

    @Schema(description = "生产线（器件-蓝光）")
    @ExcelProperty("生产线（器件-蓝光）")
    private String productLine;

    @Schema(description = "单位（如：Pcs、个）")
    @ExcelProperty("单位（如：Pcs、个）")
    private String unit;

    @Schema(description = "数量（111）")
    @ExcelProperty("数量（111）")
    private String quantity;

    @Schema(description = "业务状态（0-开工，1-完工，2-计划确认，3-结案）", example = "2")
    @ExcelProperty("业务状态（0-开工，1-完工，2-计划确认，3-结案）")
    private String businessStatus;

    @Schema(description = "下达日期（2025/9/1）")
    @ExcelProperty("下达日期（2025/9/1）")
    private String releasedDate;

    @Schema(description = "计划开工日期（2025/9/1）")
    @ExcelProperty("计划开工日期（2025/9/1）")
    private String planWorkDate;

    @Schema(description = "未入库数量（100）")
    @ExcelProperty("未入库数量（100）")
    private String notInStockQty;

    @Schema(description = "合格品入库数量（500）")
    @ExcelProperty("合格品入库数量（500）")
    private String inStockQty;

    @Schema(description = "领料状态（0-未领料，1-部分领料，2-全部领料）", example = "2")
    @ExcelProperty("领料状态（0-未领料，1-部分领料，2-全部领料）")
    private String materialStatus;

    @Schema(description = "PLM生命周期（0-量产，1-试产，2-归档）")
    @ExcelProperty("PLM生命周期（0-量产，1-试产，2-归档）")
    private String plmLifecycle;

}