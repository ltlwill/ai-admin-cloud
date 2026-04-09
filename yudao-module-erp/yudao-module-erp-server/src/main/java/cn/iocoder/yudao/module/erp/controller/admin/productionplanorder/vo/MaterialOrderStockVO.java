package cn.iocoder.yudao.module.erp.controller.admin.productionplanorder.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - 生产计划主 Response VO")
@Data
@ExcelIgnoreUnannotated
public class MaterialOrderStockVO {

    @Schema(description = "物料编码（关联物料表）", requiredMode = Schema.RequiredMode.REQUIRED)
    private String materialCode;

    @Schema(description = "在途数量", requiredMode = Schema.RequiredMode.REQUIRED)
    private BigDecimal wipQty;

    @Schema(description = "库存数量")
    private BigDecimal stock;
}