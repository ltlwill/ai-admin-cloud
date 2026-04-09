package cn.iocoder.yudao.module.edu.controller.admin.coursecourseware.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import jakarta.validation.constraints.*;

@Schema(description = "管理后台 - 课程与课件关系新增/修改 Request VO")
@Data
public class CourseCoursewareSaveReqVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "20958")
    private Long id;

    @Schema(description = "课程ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "25607")
    @NotNull(message = "课程ID不能为空")
    private Long courseId;

    @Schema(description = "课件ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "15405")
    @NotNull(message = "课件ID不能为空")
    private Long coursewareId;

    @Schema(description = "课件名称", example = "15405")
    private String coursewareTitle;

    @Schema(description = "课件链接", example = "15405")
    private String coursewareUrl;

    @Schema(description = "课件类型", example = "15405")
    private String coursewareExt;

    @Schema(description = "顺序")
    private Integer sortOrder;

    @Schema(description = "状态（0-启用，1-禁用）", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
//    @NotNull(message = "状态（0-启用，1-禁用）不能为空")
    private Integer status;

    @Schema(description = "备注", example = "随便")
    private String remark;

}