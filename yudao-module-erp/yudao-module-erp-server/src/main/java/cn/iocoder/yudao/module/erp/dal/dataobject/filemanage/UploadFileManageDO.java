/**
 * @author TianLong Liu
 * @date 2025-11-19 15:54:20
 * @description
 */

package cn.iocoder.yudao.module.erp.dal.dataobject.filemanage;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

/**
 * 文件上传管理 DO
 */
@TableName("erp_upload_file_manage")
@KeySequence("erp_upload_file_manage_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UploadFileManageDO extends BaseDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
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
     * 文件绝对路径
     */
    private String fileAbsPath;
    /**
     * 文件相对路径
     */
    private String fileRelaPath;
}
