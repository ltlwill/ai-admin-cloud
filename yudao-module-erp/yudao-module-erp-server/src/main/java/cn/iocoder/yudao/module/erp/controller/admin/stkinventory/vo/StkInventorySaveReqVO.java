package cn.iocoder.yudao.module.erp.controller.admin.stkinventory.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import jakarta.validation.constraints.*;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 即时库存新增/修改 Request VO")
@Data
public class StkInventorySaveReqVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "19600")
    private String fid;

    @Schema(description = "库存组织", requiredMode = Schema.RequiredMode.REQUIRED, example = "10132")
    @NotNull(message = "库存组织不能为空")
    private Integer fstockorgid;

    @Schema(description = "保管者类型", requiredMode = Schema.RequiredMode.REQUIRED, example = "32352")
    @NotEmpty(message = "保管者类型不能为空")
    private String fkeepertypeid;

    @Schema(description = "保管者编码", requiredMode = Schema.RequiredMode.REQUIRED, example = "1463")
    @NotNull(message = "保管者编码不能为空")
    private Integer fkeeperid;

    @Schema(description = "货主类型", requiredMode = Schema.RequiredMode.REQUIRED, example = "25913")
    @NotEmpty(message = "货主类型不能为空")
    private String fownertypeid;

    @Schema(description = "货主编码", requiredMode = Schema.RequiredMode.REQUIRED, example = "14125")
    @NotNull(message = "货主编码不能为空")
    private Integer fownerid;

    @Schema(description = "仓库编码", requiredMode = Schema.RequiredMode.REQUIRED, example = "2300")
    @NotNull(message = "仓库编码不能为空")
    private Integer fstockid;

    @Schema(description = "仓位", requiredMode = Schema.RequiredMode.REQUIRED, example = "27082")
    @NotNull(message = "仓位不能为空")
    private Integer fstocklocid;

    @Schema(description = "辅助属性", requiredMode = Schema.RequiredMode.REQUIRED, example = "28640")
    @NotNull(message = "辅助属性不能为空")
    private Integer fauxpropid;

    @Schema(description = "库存状态", requiredMode = Schema.RequiredMode.REQUIRED, example = "4412")
    @NotNull(message = "库存状态不能为空")
    private Integer fstockstatusid;

    @Schema(description = "批号", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "批号不能为空")
    private Integer flot;

    @Schema(description = "BOM版本", requiredMode = Schema.RequiredMode.REQUIRED, example = "21960")
    @NotNull(message = "BOM版本不能为空")
    private Integer fbomid;

    @Schema(description = "计划跟踪号", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "计划跟踪号不能为空")
    private String fmtono;

    @Schema(description = "项目编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "项目编号不能为空")
    private String fprojectno;

    @Schema(description = "生产日期")
    private LocalDateTime fproducedate;

    @Schema(description = "有效期至")
    private LocalDateTime fexpirydate;

    @Schema(description = "基本单位", requiredMode = Schema.RequiredMode.REQUIRED, example = "18047")
    @NotNull(message = "基本单位不能为空")
    private Integer fbaseunitid;

    @Schema(description = "库存量(基本单位)", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "库存量(基本单位)不能为空")
    private Double fbaseqty;

    @Schema(description = "预留量(基本单位)", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "预留量(基本单位)不能为空")
    private Double fbaselockqty;

    @Schema(description = "库存量(库存辅单位)", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "库存量(库存辅单位)不能为空")
    private Double fsecqty;

    @Schema(description = "预留量(辅单位)", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "预留量(辅单位)不能为空")
    private Double fseclockqty;

    @Schema(description = "库存主单位", requiredMode = Schema.RequiredMode.REQUIRED, example = "13976")
    @NotNull(message = "库存主单位不能为空")
    private Integer fstockunitid;

    @Schema(description = "物料编码", requiredMode = Schema.RequiredMode.REQUIRED, example = "19495")
    @NotNull(message = "物料编码不能为空")
    private Integer fmaterialid;

    @Schema(description = "库存量(主单位)", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "库存量(主单位)不能为空")
    private Double fqty;

    @Schema(description = "预留量(主单位)", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "预留量(主单位)不能为空")
    private Double flockqty;

    @Schema(description = "库存辅单位", requiredMode = Schema.RequiredMode.REQUIRED, example = "25443")
    @NotNull(message = "库存辅单位不能为空")
    private Integer fsecunitid;

    @Schema(description = "待分配", requiredMode = Schema.RequiredMode.REQUIRED, example = "7350")
    @NotEmpty(message = "待分配不能为空")
    private String fobjecttypeid;

    @Schema(description = "可用量(基本单位)", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "可用量(基本单位)不能为空")
    private Double fbaseavbqty;

    @Schema(description = "可用量(主单位)", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "可用量(主单位)不能为空")
    private Double favbqty;

    @Schema(description = "可用量(库存辅单位)", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "可用量(库存辅单位)不能为空")
    private Double fsecavbqty;

    @Schema(description = "最后更新日期", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "最后更新日期不能为空")
    private LocalDateTime fupdatetime;

    @Schema(description = "待分配", example = "29583")
    private String fcombineid;

    @Schema(description = "待分配", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "待分配不能为空")
    private String fiseffectived;

    @Schema(description = "最后修改日期", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "最后修改日期不能为空")
    private LocalDateTime flastmodify;

}