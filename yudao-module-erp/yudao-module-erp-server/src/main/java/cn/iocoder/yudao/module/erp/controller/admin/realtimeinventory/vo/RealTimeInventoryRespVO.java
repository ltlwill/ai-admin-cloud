package cn.iocoder.yudao.module.erp.controller.admin.realtimeinventory.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 即时库存 Response VO")
@Data
@ExcelIgnoreUnannotated
public class RealTimeInventoryRespVO {

    @Schema(description = "ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "20986")
    @ExcelProperty("ID")
    private Integer id;

    @Schema(description = "物料编码", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("物料编码")
    private String materialCode;

    @Schema(description = "物料名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "赵六")
    @ExcelProperty("物料名称")
    private String materialName;

    @Schema(description = "规格型号")
    @ExcelProperty("规格型号")
    private String specModel;

    @Schema(description = "仓库名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "芋艿")
    @ExcelProperty("仓库名称")
    private String warehouseName;

    @Schema(description = "批号")
    @ExcelProperty("批号")
    private String batchNo;

    @Schema(description = "库存主单位")
    @ExcelProperty("库存主单位")
    private String inventoryMainUnit;

    @Schema(description = "库存数量", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("库存数量")
    private String inventoryQuantity;

    @Schema(description = "库存组织")
    @ExcelProperty("库存组织")
    private String inventoryOrganization;

}