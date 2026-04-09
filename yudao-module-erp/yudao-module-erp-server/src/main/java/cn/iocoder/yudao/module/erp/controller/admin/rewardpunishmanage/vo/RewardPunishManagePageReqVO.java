package cn.iocoder.yudao.module.erp.controller.admin.rewardpunishmanage.vo;

import cn.iocoder.yudao.framework.common.pojo.SortablePageParam;
import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 奖罚管理分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class RewardPunishManagePageReqVO extends SortablePageParam {

    @Schema(description = "标题")
    private String title;

    @Schema(description = "姓名", example = "张三")
    private String userName;

    @Schema(description = "排序(数字越大越靠前)")
    private Integer sortOrder;

    @Schema(description = "个人事迹")
    private String personalDeed;

    @Schema(description = "奖励内容")
    private String rewardContent;

    @Schema(description = "头像")
    private String avatar;

    @Schema(description = "背景图")
    private String backgroundImage;

    @Schema(description = "相关图")
    private String otherImage;

    @Schema(description = "展示图")
    private String displayImage;

    @Schema(description = "类型")
    private String type;

    @Schema(description = "发布来源")
    private String publishSource;

    @Schema(description = "发布时间")
    private String publishTime;

    @Schema(description = "最小发布时间")
    private String minPublishTime;

    @Schema(description = "状态（0-启用，1-禁用）", example = "2")
    private Integer status;

    @Schema(description = "备注", example = "你说的对")
    private String remark;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    @Schema(description = "头像宽度比例")
    private Integer avatarWidthRatio;

}