package cn.iocoder.yudao.module.erp.controller.admin.rmaanalysisconfig.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - RMA产品分析配置分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class RmaAnalysisConfigPageReqVO extends PageParam {

    @Schema(description = "技术负责人ID", example = "1718")
    private String techLeaderId;

    @Schema(description = "技术负责人名称", example = "李四")
    private String techLeaderName;

    @Schema(description = "退货类型", example = "2")
    private String returnType;

    @Schema(description = "产品类型", example = "1")
    private String productType;

    @Schema(description = "状态（0-启用，1-禁用）", example = "2")
    private Integer status;

    @Schema(description = "备注", example = "你说的对")
    private String remark;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}