package cn.iocoder.yudao.module.erp.controller.admin.stock.vo.stock;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;

@Schema(description = "管理后台 - ERP 产品库存新增/修改 Request VO")
@Data
public class ErpStockSaveReqVO {

    @Schema(description = "编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1310")
    private Long id;

    @Schema(description = "产品编号", example = "6767")
    private Long productId;

    @Schema(description = "仓库编号", example = "7485")
    private Long warehouseId;

    @Schema(description = "库存数量", requiredMode = Schema.RequiredMode.REQUIRED, example = "2884")
    @NotNull(message = "库存数量不能为空")
    private BigDecimal count;

    @Schema(description = "仓库名称", example = "王五")
    private String warehouseName;

    @Schema(description = "物料编码", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "物料编码不能为空")
    private String materialCode;

}