package cn.iocoder.yudao.module.erp.controller.admin.productionplanorder.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

@Schema(description = "管理后台 - 未交订单 Response VO")
@Data
@ExcelIgnoreUnannotated
public class BackOrderVO {

    @Schema(description = "未出订单ID")
    private String entryId;

    @Schema(description = "未交订单")
    private BigDecimal backOrder;
}