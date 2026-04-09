package cn.iocoder.yudao.module.edu.dal.dataobject.userinfo;

import lombok.*;

import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 用户 DO
 *
 * @author 星汉管理员
 */
@TableName("edu_user")
@KeySequence("edu_user_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserInfoDO extends BaseDO {

    /**
     * 用户id
     */
    @TableId
    private Integer id;
    /**
     * 用户名字
     */
    private String username;
    /**
     * 性别
     */
    private String sex;
    /**
     * 年龄
     */
    private Integer age;
    /**
     * 地址
     */
    private String address;
    /**
     * 手机号码
     */
    private Long phone;
    /**
     * 0-离线 1-在线
     */
    private Integer status;

}