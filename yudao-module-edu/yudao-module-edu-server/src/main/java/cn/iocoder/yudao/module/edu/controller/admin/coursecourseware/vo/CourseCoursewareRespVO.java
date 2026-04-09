package cn.iocoder.yudao.module.edu.controller.admin.coursecourseware.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 课程与课件关系 Response VO")
@Data
@ExcelIgnoreUnannotated
public class CourseCoursewareRespVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "20958")
    @ExcelProperty("主键")
    private Long id;

    @Schema(description = "课程ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "25607")
    @ExcelProperty("课程ID")
    private Long courseId;

    @Schema(description = "课件ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "15405")
    @ExcelProperty("课件ID")
    private Long coursewareId;

    @Schema(description = "课件名称", example = "15405")
    private String coursewareTitle;

    @Schema(description = "课件链接", example = "15405")
    private String coursewareUrl;

    @Schema(description = "课件类型", example = "15405")
    private String coursewareExt;

    @Schema(description = "顺序")
    @ExcelProperty("顺序")
    private Integer sortOrder;

    @Schema(description = "状态（0-启用，1-禁用）", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @ExcelProperty("状态（0-启用，1-禁用）")
    private Integer status;

    @Schema(description = "备注", example = "随便")
    @ExcelProperty("备注")
    private String remark;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}