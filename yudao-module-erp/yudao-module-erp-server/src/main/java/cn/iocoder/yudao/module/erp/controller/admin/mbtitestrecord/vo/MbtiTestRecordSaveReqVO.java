package cn.iocoder.yudao.module.erp.controller.admin.mbtitestrecord.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import jakarta.validation.constraints.*;
import org.checkerframework.checker.units.qual.A;

@Schema(description = "管理后台 - MBTI测试记录新增/修改 Request VO")
@Data
public class MbtiTestRecordSaveReqVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "9426")
    private Long id;

    @Schema(description = "用户ID（未登录为NULL）", example = "29571")
    private Long userId;

    @Schema(description = "用户姓名", requiredMode = Schema.RequiredMode.REQUIRED, example = "赵六")
    @NotEmpty(message = "用户姓名不能为空")
    private String userName;

    @Schema(description = "用户手机号", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "用户手机号不能为空")
    private String userPhone;

    @Schema(description = "岗位")
    private String userPosition;

    @Schema(description = "性格名称")
    private String personalityName;

    @Schema(description = "性格类型")
    private String personalityType;

    @Schema(description = "性格描述")
    private String personalitySubtitle;

    @Schema(description = "会话标识UUID", requiredMode = Schema.RequiredMode.REQUIRED, example = "11794")
//    @NotEmpty(message = "会话标识UUID不能为空")
    private String sessionId;

    @Schema(description = "测试结果: INTJ/ENFP等", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @NotEmpty(message = "测试结果: INTJ/ENFP等不能为空")
    private String resultType;

    @Schema(description = "E(外向)得分 0-9", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "E(外向)得分 0-9不能为空")
    private Integer scoreE;

    @Schema(description = "I(内向)得分 0-9", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "I(内向)得分 0-9不能为空")
    private Integer scoreI;

    @Schema(description = "S(实感)得分 0-9", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "S(实感)得分 0-9不能为空")
    private Integer scoreS;

    @Schema(description = "N(直觉)得分 0-9", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "N(直觉)得分 0-9不能为空")
    private Integer scoreN;

    @Schema(description = "T(思考)得分 0-9", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "T(思考)得分 0-9不能为空")
    private Integer scoreT;

    @Schema(description = "F(情感)得分 0-9", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "F(情感)得分 0-9不能为空")
    private Integer scoreF;

    @Schema(description = "J(判断)得分 0-9", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "J(判断)得分 0-9不能为空")
    private Integer scoreJ;

    @Schema(description = "P(感知)得分 0-9", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "P(感知)得分 0-9不能为空")
    private Integer scoreP;

    @Schema(description = "完整答案JSON", requiredMode = Schema.RequiredMode.REQUIRED)
//    @NotEmpty(message = "完整答案JSON")
    private String answersJson;

    @Schema(description = "分析详细JSON")
    private String scoresJson;

    @Schema(description = "性格详细JSON")
    private String personalityJson;

    @Schema(description = "答题耗时(秒)", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "答题耗时(秒)不能为空")
    private Integer durationSeconds;

    @Schema(description = "用户IP地址")
    private String ipAddress;

    @Schema(description = "浏览器UserAgent")
    private String userAgent;

    @Schema(description = "来源渠道: h5/wechat/app", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "来源渠道: h5/wechat/app不能为空")
    private String source;

    @Schema(description = "海报图片Base64")
    private String posterImage;

    @Schema(description = "状态（0-启用，1-禁用）", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
//    @NotNull(message = "状态（0-启用，1-禁用）不能为空")
    private Integer status;

    @Schema(description = "备注", example = "你猜")
    private String remark;

}