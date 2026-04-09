package cn.iocoder.yudao.module.erp.controller.admin.jindie.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.ToString;

import java.math.BigDecimal;

@Data
@ToString(callSuper = true)
@Builder
@ExcelIgnoreUnannotated
public class ProductionOrderStockRespVO {

    @Schema(description = "主键")
    private String fid;

    @Schema(description = "单据编号")
    @ExcelProperty("单据编号")
    private String billNo;

    @Schema(description = "单据类型")
    @ExcelProperty("单据类型")
    private String billType;

    @Schema(description = "物料编码")
    @ExcelProperty("物料编码")
    private String materialCode;

    @Schema(description = "库存数量")
    @ExcelProperty("库存数量")
    private BigDecimal inventoryQty;

    @Schema(description = "未入库数量")
    @ExcelProperty("未入库数量")
    private BigDecimal notInventoryQty;

}
