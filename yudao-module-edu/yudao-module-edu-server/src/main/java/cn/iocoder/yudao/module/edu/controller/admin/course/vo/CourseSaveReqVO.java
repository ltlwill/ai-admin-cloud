package cn.iocoder.yudao.module.edu.controller.admin.course.vo;

import cn.iocoder.yudao.module.edu.controller.admin.coursecourseware.vo.CourseCoursewareSaveReqVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import jakarta.validation.constraints.*;

@Schema(description = "管理后台 - 课程管理新增/修改 Request VO")
@Data
public class CourseSaveReqVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "31747")
    private Long id;

    @Schema(description = "课程标题", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "课程标题不能为空")
    private String title;

    @Schema(description = "所属分类ID", example = "21461")
    private Long cateId;

    @Schema(description = "所属分类名称", example = "李四")
    private String cateName;

    @Schema(description = "封面图", example = "https://www.iocoder.cn")
    private String coverUrl;

    @Schema(description = "课件数量")
    private Integer coursewareQty;

    @Schema(description = "课程时长(秒)")
    private Integer length;

    @Schema(description = "学习进度")
    private Integer learnProgress;

    @Schema(description = "学习人数")
    private Integer learnUserQty;

    @Schema(description = "完成人数")
    private Integer learnCompleteUserQty;

    @Schema(description = "课程状态(0-未发布,1-已发布,2-已结束)", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @NotNull(message = "课程状态(0-未发布,1-已发布,2-已结束)不能为空")
    private Integer courseStatus;

    @Schema(description = "状态（0-启用，1-禁用）", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
//    @NotNull(message = "状态（0-启用，1-禁用）不能为空")
    private Integer status;

    @Schema(description = "备注", example = "你猜")
    private String remark;

    private List<CourseCoursewareSaveReqVO> courseCoursewareList;

}