package cn.iocoder.yudao.module.erp.controller.admin.stock.vo.stock;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - ERP 产品库存分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ErpStockPageReqVO extends PageParam {

    @Schema(description = "产品编号", example = "6767")
    private Long productId;

    @Schema(description = "仓库编号", example = "7485")
    private Long warehouseId;

    @Schema(description = "库存数量", example = "2884")
    private BigDecimal count;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    @Schema(description = "仓库名称", example = "王五")
    private String warehouseName;

    @Schema(description = "物料编码")
    private String materialCode;

}