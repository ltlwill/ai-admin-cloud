package cn.iocoder.yudao.module.erp.controller.admin.jindie.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.math.BigDecimal;

@Data
@ToString(callSuper = true)
@Builder
@ExcelIgnoreUnannotated
public class RealTimeStockRespVO {

    @Schema(description = "物料编码")
    @ExcelProperty("物料编码")
    private String materialCode;

    @Schema(description = "即时库存数量")
    @ExcelProperty("即时库存数量")
    private BigDecimal inventoryQty;
}
