package cn.iocoder.yudao.module.erp.controller.admin.stkinventory.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 即时库存分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class StkInventoryPageReqVO extends PageParam {

    @Schema(description = "主键ID", example = "19600")
    private String fid;

    @Schema(description = "库存组织", example = "10132")
    private Integer fstockorgid;

    @Schema(description = "保管者类型", example = "32352")
    private String fkeepertypeid;

    @Schema(description = "保管者编码", example = "1463")
    private Integer fkeeperid;

    @Schema(description = "货主类型", example = "25913")
    private String fownertypeid;

    @Schema(description = "货主编码", example = "14125")
    private Integer fownerid;

    @Schema(description = "仓库编码", example = "2300")
    private Integer fstockid;

    @Schema(description = "仓位", example = "27082")
    private Integer fstocklocid;

    @Schema(description = "辅助属性", example = "28640")
    private Integer fauxpropid;

    @Schema(description = "库存状态", example = "4412")
    private Integer fstockstatusid;

    @Schema(description = "批号")
    private Integer flot;

    @Schema(description = "BOM版本", example = "21960")
    private Integer fbomid;

    @Schema(description = "计划跟踪号")
    private String fmtono;

    @Schema(description = "项目编号")
    private String fprojectno;

    @Schema(description = "生产日期")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] fproducedate;

    @Schema(description = "有效期至")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] fexpirydate;

    @Schema(description = "基本单位", example = "18047")
    private Integer fbaseunitid;

    @Schema(description = "库存量(基本单位)")
    private Double fbaseqty;

    @Schema(description = "预留量(基本单位)")
    private Double fbaselockqty;

    @Schema(description = "库存量(库存辅单位)")
    private Double fsecqty;

    @Schema(description = "预留量(辅单位)")
    private Double fseclockqty;

    @Schema(description = "库存主单位", example = "13976")
    private Integer fstockunitid;

    @Schema(description = "物料编码", example = "19495")
    private Integer fmaterialid;

    @Schema(description = "库存量(主单位)")
    private Double fqty;

    @Schema(description = "预留量(主单位)")
    private Double flockqty;

    @Schema(description = "库存辅单位", example = "25443")
    private Integer fsecunitid;

    @Schema(description = "待分配", example = "7350")
    private String fobjecttypeid;

    @Schema(description = "可用量(基本单位)")
    private Double fbaseavbqty;

    @Schema(description = "可用量(主单位)")
    private Double favbqty;

    @Schema(description = "可用量(库存辅单位)")
    private Double fsecavbqty;

    @Schema(description = "最后更新日期")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] fupdatetime;

    @Schema(description = "待分配", example = "29583")
    private String fcombineid;

    @Schema(description = "待分配")
    private String fiseffectived;

    @Schema(description = "最后修改日期")
    private LocalDateTime flastmodify;

    @Schema(description = "物料编码", requiredMode = Schema.RequiredMode.REQUIRED, example = "19495")
    @ExcelProperty("物料编码")
    private String fnumber;
}