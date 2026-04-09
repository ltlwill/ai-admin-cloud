package cn.iocoder.yudao.module.system.controller.admin.materials.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 系统物料分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class MaterialsPageReqVO extends PageParam {

    @Schema(description = "物料编码")
    private String materialCode;

    @Schema(description = "物料名称", example = "张三")
    private String materialName;

    @Schema(description = "规格型号")
    private String specification;

    @Schema(description = "芯片路数")
    private Integer chipChannels;

    @Schema(description = "壳体类型", example = "2")
    private String shellType;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    @Schema(description = "产品系列")
    private String productSeries;

    @Schema(description = "车间")
    private String workshop;

    @Schema(description = "芯片类型", example = "2")
    private String chipType;

    @Schema(description = "系列")
    private String series;

}