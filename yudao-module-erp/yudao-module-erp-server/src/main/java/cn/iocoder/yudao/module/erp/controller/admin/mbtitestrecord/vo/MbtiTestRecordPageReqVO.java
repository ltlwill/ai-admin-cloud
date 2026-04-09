package cn.iocoder.yudao.module.erp.controller.admin.mbtitestrecord.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - MBTI测试记录分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class MbtiTestRecordPageReqVO extends PageParam {

    @Schema(description = "用户ID（未登录为NULL）", example = "29571")
    private Long userId;

    @Schema(description = "用户姓名", example = "赵六")
    private String userName;

    @Schema(description = "用户手机号")
    private String userPhone;

    @Schema(description = "岗位")
    private String userPosition;

    @Schema(description = "性格名称")
    private String personalityName;

    @Schema(description = "性格类型")
    private String personalityType;

    @Schema(description = "性格描述")
    private String personalitySubtitle;

    @Schema(description = "会话标识UUID", example = "11794")
    private String sessionId;

    @Schema(description = "测试结果: INTJ/ENFP等", example = "2")
    private String resultType;

    @Schema(description = "E(外向)得分 0-9")
    private Integer scoreE;

    @Schema(description = "I(内向)得分 0-9")
    private Integer scoreI;

    @Schema(description = "S(实感)得分 0-9")
    private Integer scoreS;

    @Schema(description = "N(直觉)得分 0-9")
    private Integer scoreN;

    @Schema(description = "T(思考)得分 0-9")
    private Integer scoreT;

    @Schema(description = "F(情感)得分 0-9")
    private Integer scoreF;

    @Schema(description = "J(判断)得分 0-9")
    private Integer scoreJ;

    @Schema(description = "P(感知)得分 0-9")
    private Integer scoreP;

    @Schema(description = "完整答案JSON")
    private String answersJson;

    @Schema(description = "分析详细JSON")
    private String scoresJson;

    @Schema(description = "性格详细JSON")
    private String personalityJson;

    @Schema(description = "答题耗时(秒)")
    private Integer durationSeconds;

    @Schema(description = "用户IP地址")
    private String ipAddress;

    @Schema(description = "浏览器UserAgent")
    private String userAgent;

    @Schema(description = "来源渠道: h5/wechat/app")
    private String source;

    @Schema(description = "海报图片Base64")
    private String posterImage;

    @Schema(description = "状态（0-启用，1-禁用）", example = "2")
    private Integer status;

    @Schema(description = "备注", example = "你猜")
    private String remark;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}