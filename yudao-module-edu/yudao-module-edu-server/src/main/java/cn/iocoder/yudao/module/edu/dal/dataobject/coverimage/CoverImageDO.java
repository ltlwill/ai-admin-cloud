package cn.iocoder.yudao.module.edu.dal.dataobject.coverimage;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 封面图 DO
 *
 * @author 星汉管理员
 */
@TableName("edu_cover_image")
@KeySequence("edu_cover_image_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CoverImageDO extends BaseDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 图片名称
     */
    private String imageName;
    /**
     * 图片相对路径
     */
    private String imageRalePath;
    /**
     * 图片绝对路径
     */
    private String imageAbsPath;
    /**
     * 图片扩展名
     */
    private String imageExt;
    /**
     * 图片连接
     */
    private String imageUrl;
    /**
     * 图片大小(字节)
     */
    private Long imageSize;
    /**
     * 状态（0-启用，1-禁用）
     */
    private Integer status;
    /**
     * 备注
     */
    private String remark;

}