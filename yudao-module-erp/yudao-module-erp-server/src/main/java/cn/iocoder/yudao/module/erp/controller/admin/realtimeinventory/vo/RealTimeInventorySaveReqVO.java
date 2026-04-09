package cn.iocoder.yudao.module.erp.controller.admin.realtimeinventory.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import jakarta.validation.constraints.*;

@Schema(description = "管理后台 - 即时库存新增/修改 Request VO")
@Data
public class RealTimeInventorySaveReqVO {

    @Schema(description = "ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "20986")
    private Integer id;

    @Schema(description = "物料编码", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "物料编码不能为空")
    private String materialCode;

    @Schema(description = "物料名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "赵六")
    @NotEmpty(message = "物料名称不能为空")
    private String materialName;

    @Schema(description = "规格型号")
    private String specModel;

    @Schema(description = "仓库名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "芋艿")
    @NotEmpty(message = "仓库名称不能为空")
    private String warehouseName;

    @Schema(description = "批号")
    private String batchNo;

    @Schema(description = "库存主单位")
    private String inventoryMainUnit;

    @Schema(description = "库存数量", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "库存数量不能为空")
    private String inventoryQuantity;

    @Schema(description = "库存组织")
    private String inventoryOrganization;

}