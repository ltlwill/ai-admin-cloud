package cn.iocoder.yudao.module.erp.dal.dataobject.rewardpunishmanage;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 奖罚管理 DO
 *
 * @author 星汉管理员
 */
@TableName("erp_reward_punish_manage")
@KeySequence("erp_reward_punish_manage_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RewardPunishManageDO extends BaseDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 标题
     */
    private String title;
    /**
     * 姓名
     */
    private String userName;
    /**
     * 排序(数字越大越靠前)
     */
    private Integer sortOrder;
    /**
     * 个人事迹
     */
    private String personalDeed;
    /**
     * 奖励内容
     */
    private String rewardContent;
    /**
     * 头像
     */
    private String avatar;
    /**
     * 背景图
     */
    private String backgroundImage;
    /**
     * 相关图
     */
    private String otherImage;
    /**
     * 展示图
     */
    private String displayImage;
    /**
     * 类型
     */
    private String type;
    /**
     * 发布来源
     */
    private String publishSource;
    /**
     * 发布时间
     */
    private String publishTime;
    /**
     * 状态（0-启用，1-禁用）
     */
    private Integer status;
    /**
     * 备注
     */
    private String remark;
    /**
     * 头像宽度比例
     */
    private Integer avatarWidthRatio;

}