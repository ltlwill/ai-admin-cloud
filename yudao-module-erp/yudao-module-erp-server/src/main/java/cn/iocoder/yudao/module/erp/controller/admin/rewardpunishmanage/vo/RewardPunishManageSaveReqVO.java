package cn.iocoder.yudao.module.erp.controller.admin.rewardpunishmanage.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import jakarta.validation.constraints.*;

@Schema(description = "管理后台 - 奖罚管理新增/修改 Request VO")
@Data
public class RewardPunishManageSaveReqVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "20414")
    private Long id;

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

    @Schema(description = "状态（0-启用，1-禁用）", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @NotNull(message = "状态（0-启用，1-禁用）不能为空")
    private Integer status;

    @Schema(description = "备注", example = "你说的对")
    private String remark;

    @Schema(description = "头像宽度比例")
    private Integer avatarWidthRatio;

}