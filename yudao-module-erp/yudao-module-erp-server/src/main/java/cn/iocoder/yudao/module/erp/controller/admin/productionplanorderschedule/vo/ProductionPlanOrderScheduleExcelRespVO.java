package cn.iocoder.yudao.module.erp.controller.admin.productionplanorderschedule.vo;

import cn.iocoder.yudao.module.erp.controller.admin.product.vo.product.ErpProductRespVO;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Schema(description = "管理后台 - 生产计划单排产Excel导出 Response VO")
@Data
@Builder
@ExcelIgnoreUnannotated
public class ProductionPlanOrderScheduleExcelRespVO {

    @Schema(description = "成品料号")
    @ExcelProperty("成品料号")
    private String materialCode;

    @Schema(description = "订单号")
    @ExcelProperty("订单号")
    private String orderNo;

    @Schema(description = "规格")
    @ExcelProperty("规格")
    private String specModel;

    @Schema(description = " WIP", example = "999")
    @ExcelProperty("WIP")
    @ColumnWidth(10)
    private Integer wipQty;

    @Schema(description = "排产数量")
    @ExcelProperty("排产数量")
    private BigDecimal scheduledQty;

    @Schema(description = "汇总")
    @ExcelProperty("汇总")
    private BigDecimal wipAndScheduledQty;

    @Schema(description = "单芯片路数")
    @ExcelProperty("单芯片路数")
    private Integer chipChannels;

    @Schema(description = "总路数")
    @ExcelProperty("总路数")
    private Integer totalChipChannels;

    @Schema(description = "产线")
    @ExcelProperty("产线")
    private String productLine;

    @Schema(description = "上线时间")
    @ExcelProperty("上线时间")
    private String onlineTime;

    @Schema(description = "产出时间")
    @ExcelProperty("产出时间")
    private String outputTime;

    @Schema(description = "基础物料信息")
    private ErpProductRespVO erpProduct;

    @Schema(description = "是否汇总")
    private boolean isSummary;

}