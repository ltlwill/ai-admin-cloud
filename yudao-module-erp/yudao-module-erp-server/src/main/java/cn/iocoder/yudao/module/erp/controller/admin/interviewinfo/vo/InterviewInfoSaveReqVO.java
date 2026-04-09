package cn.iocoder.yudao.module.erp.controller.admin.interviewinfo.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import jakarta.validation.constraints.*;

@Schema(description = "管理后台 - 面试用户信息新增/修改 Request VO")
@Data
public class InterviewInfoSaveReqVO {

    @Schema(description = "用户ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "6991")
    private Long id;

    @Schema(description = "用户姓名", requiredMode = Schema.RequiredMode.REQUIRED, example = "赵六")
    @NotEmpty(message = "用户姓名不能为空")
    private String name;

    @Schema(description = "用户邮箱", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "用户邮箱不能为空")
    private String email;

    @Schema(description = "手机号码", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "手机号码不能为空")
    private String mobile;

    @Schema(description = "面试时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "面试时间不能为空")
    private String interviewTime;

    @Schema(description = "用户性别")
    private Integer sex;

    @Schema(description = "备注", example = "你猜")
    private String remark;

    @Schema(description = "帐号状态（0正常 1停用）", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
//    @NotNull(message = "帐号状态（0正常 1停用）不能为空")
    private Integer status;

}