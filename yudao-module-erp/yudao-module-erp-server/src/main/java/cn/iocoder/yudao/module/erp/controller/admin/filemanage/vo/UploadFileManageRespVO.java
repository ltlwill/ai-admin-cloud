/**
 * @author TianLong Liu
 * @date 2025-11-19 15:54:20
 * @description
 */

package cn.iocoder.yudao.module.erp.controller.admin.filemanage.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

/**
 * @author TianLong Liu
 * @date 2025-11-19 15:54:20
 */
@Schema(description = "管理后台 - 上传文件信息VO")
@Data
@Builder
@ToString(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
public class UploadFileManageRespVO {

    @Schema(description = "主键")
    private Long id;

    @Schema(description = "文件名")
    private String fileName;

    @Schema(description = "文件链接")
    private String fileUrl;

    @Schema(description = "文件后缀")
    private String fileExt;

    @Schema(description = "文件大小(字节)")
    private Long fileSize;

    @Schema(description = "文件绝对路径")
    private String fileAbsPath;

    @Schema(description = "文件相对路径")
    private String fileRelaPath;

    @Schema(description = "类型")
    private String type;
}
