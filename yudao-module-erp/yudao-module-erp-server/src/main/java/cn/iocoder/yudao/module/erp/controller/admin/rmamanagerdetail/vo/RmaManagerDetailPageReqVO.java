package cn.iocoder.yudao.module.erp.controller.admin.rmamanagerdetail.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - RMA退货管理明细分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class RmaManagerDetailPageReqVO extends PageParam {

    @Schema(description = "用户id", example = "16000")
    private Integer userId;

    @Schema(description = "用户别名")
    private String userAlias;

    @Schema(description = "退货类型", example = "1")
    private Integer returnType;

    @Schema(description = "产品类型", example = "2")
    private Integer productType;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}