package cn.iocoder.yudao.module.erp.controller.admin.productionavailableproduct.vo;

import lombok.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 生产线可生产产品分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ProductionAvailableProductPageReqVO extends PageParam {

    @Schema(description = "物料编码", example = "26001")
    private String materialCode;

    @Schema(description = "产品型号", example = "李四")
    private String modelName;

    @Schema(description = "车间ID", example = "7713")
    private Long shopFloorId;

    @Schema(description = "产线ID", example = "25905")
    private Long produceLineId;

    @Schema(description = "产线编号", example = "26001")
    private String produceLineCode;

    @Schema(description = "状态（0-启用，1-禁用）", example = "1")
    private Integer status;

    @Schema(description = "备注", example = "随便")
    private String remark;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}