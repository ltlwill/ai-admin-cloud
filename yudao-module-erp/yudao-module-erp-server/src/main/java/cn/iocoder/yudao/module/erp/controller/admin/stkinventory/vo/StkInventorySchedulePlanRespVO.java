package cn.iocoder.yudao.module.erp.controller.admin.stkinventory.vo;

import cn.iocoder.yudao.framework.common.util.number.DoubleToIntegerSerializer;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - 即时库存 Response VO")
@Data
@ExcelIgnoreUnannotated
public class StkInventorySchedulePlanRespVO {

    @Schema(description = "物料编码", requiredMode = Schema.RequiredMode.REQUIRED, example = "19495")
    @ExcelProperty("物料编码")
    private String fnumber;

    @Schema(description = "库存量(主单位)", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("库存量(主单位)")
    @JsonSerialize(using = DoubleToIntegerSerializer.class)
    private Integer fbaseqty;

}