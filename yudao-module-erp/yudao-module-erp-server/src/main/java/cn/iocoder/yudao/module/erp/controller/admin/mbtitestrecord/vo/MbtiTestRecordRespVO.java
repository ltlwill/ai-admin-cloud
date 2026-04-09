package cn.iocoder.yudao.module.erp.controller.admin.mbtitestrecord.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;

import org.checkerframework.checker.units.qual.A;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - MBTI测试记录 Response VO")
@Data
@ExcelIgnoreUnannotated
public class MbtiTestRecordRespVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "9426")
    @ExcelProperty("主键")
    private Long id;

    @Schema(description = "用户ID（未登录为NULL）", example = "29571")
    @ExcelProperty("用户ID（未登录为NULL）")
    private Long userId;

    @Schema(description = "用户姓名", requiredMode = Schema.RequiredMode.REQUIRED, example = "赵六")
    @ExcelProperty("用户姓名")
    private String userName;

    @Schema(description = "用户手机号", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("用户手机号")
    private String userPhone;

    @Schema(description = "岗位")
    @ExcelProperty("岗位")
    private String userPosition;

    @Schema(description = "性格名称")
    @ExcelProperty("性格名称")
    private String personalityName;

    @Schema(description = "性格类型")
    @ExcelProperty("性格类型")
    private String personalityType;

    @Schema(description = "性格描述")
    @ExcelProperty("性格描述")
    private String personalitySubtitle;

    @Schema(description = "会话标识UUID", requiredMode = Schema.RequiredMode.REQUIRED, example = "11794")
    @ExcelProperty("会话标识UUID")
    private String sessionId;

    @Schema(description = "测试结果: INTJ/ENFP等", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @ExcelProperty("测试结果: INTJ/ENFP等")
    private String resultType;

    @Schema(description = "E(外向)得分 0-9", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("E(外向)得分 0-9")
    private Integer scoreE;

    @Schema(description = "I(内向)得分 0-9", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("I(内向)得分 0-9")
    private Integer scoreI;

    @Schema(description = "S(实感)得分 0-9", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("S(实感)得分 0-9")
    private Integer scoreS;

    @Schema(description = "N(直觉)得分 0-9", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("N(直觉)得分 0-9")
    private Integer scoreN;

    @Schema(description = "T(思考)得分 0-9", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("T(思考)得分 0-9")
    private Integer scoreT;

    @Schema(description = "F(情感)得分 0-9", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("F(情感)得分 0-9")
    private Integer scoreF;

    @Schema(description = "J(判断)得分 0-9", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("J(判断)得分 0-9")
    private Integer scoreJ;

    @Schema(description = "P(感知)得分 0-9", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("P(感知)得分 0-9")
    private Integer scoreP;

    @Schema(description = "完整答案JSON", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("完整答案JSON")
    private String answersJson;

    @Schema(description = "分析详细JSON")
    @ExcelProperty("分析详细JSON")
    private String scoresJson;

    @Schema(description = "性格详细JSON")
    @ExcelProperty("性格详细JSON")
    private String personalityJson;

    @Schema(description = "答题耗时(秒)", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("答题耗时(秒)")
    private Integer durationSeconds;

    @Schema(description = "用户IP地址")
    @ExcelProperty("用户IP地址")
    private String ipAddress;

    @Schema(description = "浏览器UserAgent")
    @ExcelProperty("浏览器UserAgent")
    private String userAgent;

    @Schema(description = "来源渠道: h5/wechat/app", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("来源渠道: h5/wechat/app")
    private String source;

    @Schema(description = "海报图片Base64")
    @ExcelProperty("海报图片Base64")
    private String posterImage;

    @Schema(description = "状态（0-启用，1-禁用）", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @ExcelProperty("状态（0-启用，1-禁用）")
    private Integer status;

    @Schema(description = "备注", example = "你猜")
    @ExcelProperty("备注")
    private String remark;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}