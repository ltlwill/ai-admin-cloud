package cn.iocoder.yudao.module.erp.dal.dataobject.mbtitestrecord;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

/**
 * MBTI测试记录 DO
 *
 * @author 星汉管理员
 */
@TableName("erp_mbti_test_record")
@KeySequence("erp_mbti_test_record_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MbtiTestRecordSimpleDO extends BaseDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 用户ID（未登录为NULL）
     */
    private Long userId;
    /**
     * 用户姓名
     */
    private String userName;
    /**
     * 用户手机号
     */
    private String userPhone;
    /**
     * 岗位
     */
    private String userPosition;
    /**
     * 性格名称
     */
    private String personalityName;
    /**
     * 性格类型
     */
    private String personalityType;
    /**
     * 性格描述
     */
    private String personalitySubtitle;
    /**
     * 会话标识UUID
     */
    private String sessionId;
    /**
     * 测试结果: INTJ/ENFP等
     */
    private String resultType;
    /**
     * E(外向)得分 0-9
     */
    private Integer scoreE;
    /**
     * I(内向)得分 0-9
     */
    private Integer scoreI;
    /**
     * S(实感)得分 0-9
     */
    private Integer scoreS;
    /**
     * N(直觉)得分 0-9
     */
    private Integer scoreN;
    /**
     * T(思考)得分 0-9
     */
    private Integer scoreT;
    /**
     * F(情感)得分 0-9
     */
    private Integer scoreF;
    /**
     * J(判断)得分 0-9
     */
    private Integer scoreJ;
    /**
     * P(感知)得分 0-9
     */
    private Integer scoreP;
    /**
     * 完整答案JSON: [{"questionNo":1,"answer":"A"},...]
     */
//    private String answersJson;
    /**
     * 完整评分JSON
     */
//    private String scoresJson;
    /**
     * 完整测试结果JSON
     */
//    private String personalityJson;
    /**
     * 答题耗时(秒)
     */
    private Integer durationSeconds;
    /**
     * 用户IP地址
     */
    private String ipAddress;
    /**
     * 浏览器UserAgent
     */
    private String userAgent;
    /**
     * 来源渠道: h5/wechat/app
     */
    private String source;
    /**
     * 海报图片Base64
     */
//    private String posterImage;
    /**
     * 状态（0-启用，1-禁用）
     */
    private Integer status;
    /**
     * 备注
     */
    private String remark;

}