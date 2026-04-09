package cn.iocoder.yudao.module.erp.dal.dataobject.cloudstorage;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BasePhysicsDelDO;
import lombok.*;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;

/**
 * 网盘 DO
 *
 * @author 星汉管理员
 */
@TableName("erp_cloud_storage")
@KeySequence("erp_cloud_storage_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CloudStorageDO extends BasePhysicsDelDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 文件ID
     */
    private Long fileId;
    /**
     * 文件名
     */
    private String fileName;
    /**
     * 文件链接
     */
    private String fileUrl;
    /**
     * 文件后缀
     */
    private String fileExt;
    /**
     * 文件大小(字节)
     */
    private Long fileSize;
    /**
     * 文件类型(0:文件夹,1:文件)
     */
    private Integer fileType;
    /**
     * 父文件ID(0:顶层文件夹)
     */
    private Long parentId;
    /**
     * 父文件名称
     */
    private String parentName;
    /**
     * 创建人所属部门ID
     */
    private Long deptId;
    /**
     * 创建人所属部门名称
     */
    private String deptName;
    /**
     * 文件夹全路径
     */
    private String folderFullPath;
    /**
     * 创建者名称
     */
    private String creatorName;
    /**
     * 更新者名称
     */
    private String updaterName;
    /**
     * 删除者ID
     */
    private String deletedBy;
    /**
     * 删除者名称
     */
    private String deletedName;
    /**
     * 删除时间
     */
    private LocalDateTime deletedTime;
    /**
     * 状态（0-启用，1-禁用）
     */
    private Integer status;
    /**
     * 备注
     */
    private String remark;

    public static class FileType{
        public static final int FOLDER = 0; // 文件夹
        public static final int FILE = 1;   // 文件
    }

}