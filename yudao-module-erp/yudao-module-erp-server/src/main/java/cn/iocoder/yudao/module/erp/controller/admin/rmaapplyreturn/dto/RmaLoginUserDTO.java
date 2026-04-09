/**
 * @author TianLong Liu
 * @date 2026-02-25 16:18:03
 * @description
 */

package cn.iocoder.yudao.module.erp.controller.admin.rmaapplyreturn.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import lombok.*;

/**
 * @author TianLong Liu
 * @date 2026-02-25 16:18:03
 **/
@Schema(description = "管理后台 - RMA客退申请DTO")
@Data
@Builder
@ToString(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
public class RmaLoginUserDTO {

    @Schema(description = "ID", example = "1111")
    private Long id;

    @Schema(description = "客户编码", example = "XHC0010")
    private String code;

    @Schema(description = "客户名称", example = "XX有限公司")
    private String name;

    @Schema(description = "用户名", requiredMode = Schema.RequiredMode.REQUIRED, example = "admin")
    @NotEmpty(message = "用户名不能为空")
    private String userName;

    @Schema(description = "密码", requiredMode = Schema.RequiredMode.REQUIRED, example = "123456")
    @NotEmpty(message = "密码不能为空")
    private String password;

    @Schema(description = "token", example = "dSXAS-ASA1-3JJ212")
    private String token;
}
