package cn.iocoder.yudao.module.edu.dal.dataobject.course;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 课程管理 DO
 *
 * @author 星汉管理员
 */
@TableName("edu_course")
@KeySequence("edu_course_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CourseDO extends BaseDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 课程标题
     */
    private String title;
    /**
     * 所属分类ID
     */
    private Long cateId;
    /**
     * 所属分类名称
     */
    private String cateName;
    /**
     * 封面图
     */
    private String coverUrl;
    /**
     * 课件数量
     */
    private Integer coursewareQty;
    /**
     * 课程时长(秒)
     */
    private Integer length;
    /**
     * 学习进度
     */
    private Integer learnProgress;
    /**
     * 学习人数
     */
    private Integer learnUserQty;
    /**
     * 完成人数
     */
    private Integer learnCompleteUserQty;
    /**
     * 课程状态(0-未发布,1-已发布,2-已结束)
     */
    private Integer courseStatus;
    /**
     * 状态（0-启用，1-禁用）
     */
    private Integer status;
    /**
     * 备注
     */
    private String remark;

}