/**
 * @author TianLong Liu
 * @date 2025-08-20 13:35:11
 * @description
 */

package cn.iocoder.yudao.module.erp.controller.admin.saleopportunityattachment.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author TianLong Liu
 * @date 2025-08-20 13:35:11
 */

@Schema(description = "管理后台 - 销售机会附件DTO")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SaleOpportunityAttachmentDTO {

    @Schema(description = "附件ID", example = "24655")
    private String fileId;

    @Schema(description = "附件名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "王五")
    @NotEmpty(message = "附件名称不能为空")
    private String fileName;

    @Schema(description = "附件链接", requiredMode = Schema.RequiredMode.REQUIRED, example = "https://xxyyzz.com/product.jpg")
    @NotEmpty(message = "附件链接不能为空")
    private String fileUrl;

    @Schema(description = "附件大小(字节)")
    private Long fileSize;
}
