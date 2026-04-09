package cn.iocoder.yudao.module.edu.controller.admin.resourcecategory.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - EDU培训教育资源分类分页 Request VO")
@Data
@Builder
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ResourceCategoryPageReqVO extends PageParam {

    @Schema(description = "父ID(0-顶级)", example = "9412")
    private Long parentId;

    @Schema(description = "名称", example = "李四")
    private String name;

    @Schema(description = "资源类型(0:课程中心资源,1:培训中心资源,2:测练中心资源,3:调研管理资源)", example = "2")
    private Integer type;

    @Schema(description = "权重", example = "2")
    private Integer weight;

    @Schema(description = "状态（0-启用，1-禁用）", example = "1")
    private Integer status;

    @Schema(description = "备注", example = "你说的对")
    private String remark;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}