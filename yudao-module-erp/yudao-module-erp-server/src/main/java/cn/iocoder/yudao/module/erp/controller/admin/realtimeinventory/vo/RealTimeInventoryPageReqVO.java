package cn.iocoder.yudao.module.erp.controller.admin.realtimeinventory.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;

@Schema(description = "管理后台 - 即时库存分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class RealTimeInventoryPageReqVO extends PageParam {

    @Schema(description = "物料编码")
    private String materialCode;

    @Schema(description = "物料名称", example = "赵六")
    private String materialName;

    @Schema(description = "规格型号")
    private String specModel;

    @Schema(description = "仓库名称", example = "芋艿")
    private String warehouseName;

    @Schema(description = "批号")
    private String batchNo;

    @Schema(description = "库存主单位")
    private String inventoryMainUnit;

    @Schema(description = "库存数量")
    private String inventoryQuantity;

    @Schema(description = "库存组织")
    private String inventoryOrganization;

}