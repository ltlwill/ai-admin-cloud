package cn.iocoder.yudao.module.edu.dal.dataobject.resourcecategory;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * EDU培训教育资源分类 DO
 *
 * @author 星汉管理员
 */
@TableName("edu_resource_category")
@KeySequence("edu_resource_category_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ResourceCategoryDO extends BaseDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 父ID(0-顶级)
     */
    private Long parentId;
    /**
     * 名称
     */
    private String name;
    /**
     * 资源类型(0:课程中心资源,1:培训中心资源,2:测练中心资源,3:调研管理资源)
     */
    private Integer type;
    /**
     * 权重
     */
    private Integer weight;
    /**
     * 状态（0-启用，1-禁用）
     */
    private Integer status;
    /**
     * 备注
     */
    private String remark;

}