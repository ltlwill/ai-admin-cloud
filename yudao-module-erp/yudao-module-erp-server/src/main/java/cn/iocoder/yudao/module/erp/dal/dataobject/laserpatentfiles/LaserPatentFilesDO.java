package cn.iocoder.yudao.module.erp.dal.dataobject.laserpatentfiles;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 激光专利文件 DO
 *
 * @author 星汉管理员
 */
@TableName("erp_laser_patent_files")
@KeySequence("erp_laser_patent_files_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LaserPatentFilesDO extends BaseDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 公告编号
     */
    private String noticeNo;
    /**
     * 文件名称
     */
    private String fileName;
    /**
     * 文件相对路径
     */
    private String fileRalePath;
    /**
     * 文件绝对路径
     */
    private String fileAbsPath;
    /**
     * 文件扩展名
     */
    private String fileExt;
    /**
     * 文件连接
     */
    private String fileUrl;
    /**
     * 文件大小(字节)
     */
    private Long fileSize;
    /**
     * 状态（0-启用，1-禁用）
     */
    private Integer status;
    /**
     * 备注
     */
    private String remark;

}