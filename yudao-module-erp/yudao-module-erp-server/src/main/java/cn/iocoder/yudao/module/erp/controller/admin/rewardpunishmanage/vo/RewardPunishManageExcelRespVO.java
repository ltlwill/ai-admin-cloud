package cn.iocoder.yudao.module.erp.controller.admin.rewardpunishmanage.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 奖罚管理 Excel Response VO")
@Data
@ExcelIgnoreUnannotated
public class RewardPunishManageExcelRespVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "20414")
//    @ExcelProperty("主键")
    private Long id;

    @Schema(description = "排序(数字越大越靠前)")
    @ExcelProperty("排序")
    private Integer sortOrder;

    @Schema(description = "姓名", example = "张三")
    @ExcelProperty("姓名")
    private String userName;

    @Schema(description = "类型")
    @ExcelProperty("类型")
    private String type;

    @Schema(description = "标题")
    @ExcelProperty("标题")
    private String title;

    @Schema(description = "发布来源")
    @ExcelProperty("发布来源")
    private String publishSource;

    @Schema(description = "发布时间")
    @ExcelProperty("发布时间")
    private String publishTime;

    @Schema(description = "内容")
    @ExcelProperty("内容")
    private String content;


    @Schema(description = "个人事迹")
//    @ExcelProperty("个人事迹")
    private String personalDeed;

    @Schema(description = "奖励内容")
//    @ExcelProperty("奖励内容")
    private String rewardContent;

    @Schema(description = "头像")
//    @ExcelProperty("头像")
    private String avatar;

    @Schema(description = "背景图")
//    @ExcelProperty("背景图")
    private String backgroundImage;

    @Schema(description = "相关图")
//    @ExcelProperty("相关图")
    private String otherImage;

    @Schema(description = "展示图")
//    @ExcelProperty("展示图")
    private String displayImage;

    @Schema(description = "状态（0-启用，1-禁用）", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
//    @ExcelProperty("状态（0-启用，1-禁用）")
    private Integer status;

    @Schema(description = "备注", example = "你说的对")
//    @ExcelProperty("备注")
    private String remark;

    @Schema(description = "创建时间")
//    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @Schema(description = "头像宽度比例")
    private Integer avatarWidthRatio;

}