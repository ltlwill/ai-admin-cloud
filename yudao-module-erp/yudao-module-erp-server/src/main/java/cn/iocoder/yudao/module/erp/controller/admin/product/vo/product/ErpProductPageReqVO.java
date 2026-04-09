package cn.iocoder.yudao.module.erp.controller.admin.product.vo.product;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - ERP 产品分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ErpProductPageReqVO extends PageParam {

    @Schema(description = "物料名称", example = "芋艿")
    private String name;

    @Schema(description = "产品条码")
    private String barCode;

    @Schema(description = "产品分类编号", example = "3407")
    private Long categoryId;

    @Schema(description = "单位编号", example = "32662")
    private Integer unitId;

    @Schema(description = "产品状态", example = "1")
    private Integer status;

    @Schema(description = "规格型号")
    private String standard;

    @Schema(description = "产品备注", example = "你猜")
    private String remark;

    @Schema(description = "保质期天数")
    private Integer expiryDay;

    @Schema(description = "基础重量（kg）")
    private BigDecimal weight;

    @Schema(description = "采购价格，单位：元", example = "4850")
    private BigDecimal purchasePrice;

    @Schema(description = "销售价格，单位：元", example = "28267")
    private BigDecimal salePrice;

    @Schema(description = "最低价格，单位：元", example = "31445")
    private BigDecimal minPrice;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    @Schema(description = "物料编码")
    private String materialCode;

    @Schema(description = "芯片路数")
    private Integer chipChannels;

    @Schema(description = "壳体类型", example = "1")
    private String shellType;

    @Schema(description = "车间")
    private String workshop;

    @Schema(description = "芯片类型", example = "1")
    private String chipType;

    @Schema(description = "系列")
    private String series;

    @Schema(description = "产品系列")
    private String productSeries;

    @Schema(description = "物料名称")
    private String materialName; // 物料名称

    @Schema(description = "物料版本")
    private String materialVersion; // 物料版本

    @Schema(description = "规格型号")
    private String specModel; // 规格型号

    @Schema(description = "数据状态")
    private String dataStatus; // 数据状态

    @Schema(description = "禁用状态")
    private String disableStatus; // 禁用状态

    @Schema(description = "物料属性")
    private String materialProps; // 物料属性

    @Schema(description = "基本单位")
    private String unit; // 基本单位

    @Schema(description = "是否使用")
    private String used; // 是否使用

    @Schema(description = "是否已同步")
    private String synced; // 是否已同步

    @Schema(description = "分组ID")
    private String groupId; // 分组ID

    @Schema(description = "分组名称")
    private String groupName; // 分组名称

    @Schema(description = "父分组ID")
    private String parentGroupId; // 父分组ID

    @Schema(description = "父分组名称")
    private String parentGroupName; // 父分组名称

    @Schema(description = "最小库存")
    private BigDecimal minStock; // 最小库存

    @Schema(description = "最大库存")
    private BigDecimal maxStock; // 最大库存

    @Schema(description = "安全库存")
    private BigDecimal safetyStock; // 安全库存

    @Schema(description = "产线")
    private String productLine; // 产线

}