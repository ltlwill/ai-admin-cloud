package cn.iocoder.yudao.module.erp.controller.admin.stkinventory.vo;

import cn.iocoder.yudao.framework.common.util.number.DoubleToIntegerSerializer;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 即时库存 Response VO")
@Data
@ExcelIgnoreUnannotated
public class StkInventoryRespVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "19600")
    @ExcelProperty("主键ID")
    private String fid;

    @Schema(description = "库存组织", requiredMode = Schema.RequiredMode.REQUIRED, example = "10132")
    @ExcelProperty("库存组织")
    private Integer fstockorgid;

    @Schema(description = "保管者类型", requiredMode = Schema.RequiredMode.REQUIRED, example = "32352")
    @ExcelProperty("保管者类型")
    private String fkeepertypeid;

    @Schema(description = "保管者编码", requiredMode = Schema.RequiredMode.REQUIRED, example = "1463")
    @ExcelProperty("保管者编码")
    private Integer fkeeperid;

    @Schema(description = "货主类型", requiredMode = Schema.RequiredMode.REQUIRED, example = "25913")
    @ExcelProperty("货主类型")
    private String fownertypeid;

    @Schema(description = "货主编码", requiredMode = Schema.RequiredMode.REQUIRED, example = "14125")
    @ExcelProperty("货主编码")
    private Integer fownerid;

    @Schema(description = "仓库编码", requiredMode = Schema.RequiredMode.REQUIRED, example = "2300")
    @ExcelProperty("仓库编码")
    private Integer fstockid;

    @Schema(description = "仓位", requiredMode = Schema.RequiredMode.REQUIRED, example = "27082")
    @ExcelProperty("仓位")
    private Integer fstocklocid;

    @Schema(description = "辅助属性", requiredMode = Schema.RequiredMode.REQUIRED, example = "28640")
    @ExcelProperty("辅助属性")
    private Integer fauxpropid;

    @Schema(description = "库存状态", requiredMode = Schema.RequiredMode.REQUIRED, example = "4412")
    @ExcelProperty("库存状态")
    private Integer fstockstatusid;

    @Schema(description = "批号", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("批号")
    private Integer flot;

    @Schema(description = "BOM版本", requiredMode = Schema.RequiredMode.REQUIRED, example = "21960")
    @ExcelProperty("BOM版本")
    private Integer fbomid;

    @Schema(description = "计划跟踪号", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("计划跟踪号")
    private String fmtono;

    @Schema(description = "项目编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("项目编号")
    private String fprojectno;

    @Schema(description = "生产日期")
    @ExcelProperty("生产日期")
    private String fproducedate;

    @Schema(description = "有效期至")
    @ExcelProperty("有效期至")
    private String fexpirydate;

    @Schema(description = "基本单位", requiredMode = Schema.RequiredMode.REQUIRED, example = "18047")
    @ExcelProperty("基本单位")
    private Integer fbaseunitid;

    @Schema(description = "库存量(基本单位)", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("库存量(基本单位)")
    @JsonSerialize(using = DoubleToIntegerSerializer.class)
    private Double fbaseqty;

    @Schema(description = "预留量(基本单位)", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("预留量(基本单位)")
    private Double fbaselockqty;

    @Schema(description = "库存量(库存辅单位)", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("库存量(库存辅单位)")
    private Double fsecqty;

    @Schema(description = "预留量(辅单位)", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("预留量(辅单位)")
    private Double fseclockqty;

    @Schema(description = "库存主单位", requiredMode = Schema.RequiredMode.REQUIRED, example = "13976")
    @ExcelProperty("库存主单位")
    private Integer fstockunitid;

    @Schema(description = "物料编码", requiredMode = Schema.RequiredMode.REQUIRED, example = "19495")
    @ExcelProperty("物料编码")
    private Integer fmaterialid;

    @Schema(description = "库存量(主单位)", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("库存量(主单位)")
    private Double fqty;

    @Schema(description = "预留量(主单位)", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("预留量(主单位)")
    private Double flockqty;

    @Schema(description = "库存辅单位", requiredMode = Schema.RequiredMode.REQUIRED, example = "25443")
    @ExcelProperty("库存辅单位")
    private Integer fsecunitid;

    @Schema(description = "待分配", requiredMode = Schema.RequiredMode.REQUIRED, example = "7350")
    @ExcelProperty("待分配")
    private String fobjecttypeid;

    @Schema(description = "可用量(基本单位)", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("可用量(基本单位)")
    private Double fbaseavbqty;

    @Schema(description = "可用量(主单位)", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("可用量(主单位)")
    private Double favbqty;

    @Schema(description = "可用量(库存辅单位)", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("可用量(库存辅单位)")
    private Double fsecavbqty;

    @Schema(description = "最后更新日期", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("最后更新日期")
    private String fupdatetime;

    @Schema(description = "待分配", example = "29583")
    @ExcelProperty("待分配")
    private String fcombineid;

    @Schema(description = "待分配", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("待分配")
    private String fiseffectived;

    @Schema(description = "最后修改日期", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("最后修改日期")
    private String flastmodify;

    @Schema(description = "物料编码", requiredMode = Schema.RequiredMode.REQUIRED, example = "19495")
    @ExcelProperty("物料编码")
    private String fnumber;

}