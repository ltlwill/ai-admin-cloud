package cn.iocoder.yudao.module.erp.controller.admin.rmano.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - RMA客退申请编号分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class RmaNoPageReqVO extends PageParam {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "13022")
    private Integer id;

    @Schema(description = "日期")
    private Integer day;

    @Schema(description = "序号")
    private Integer no;

    @Schema(description = "完整序号")
    private String fullNo;

    @Schema(description = "状态（0-启用，1-禁用）", example = "2")
    private Integer status;

    @Schema(description = "备注", example = "你猜")
    private String remark;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}