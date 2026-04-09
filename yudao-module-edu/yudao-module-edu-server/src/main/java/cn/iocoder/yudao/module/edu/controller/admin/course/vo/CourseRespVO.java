package cn.iocoder.yudao.module.edu.controller.admin.course.vo;

import cn.iocoder.yudao.module.edu.controller.admin.coursecourseware.vo.CourseCoursewareSaveReqVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 课程管理 Response VO")
@Data
@ExcelIgnoreUnannotated
public class CourseRespVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "31747")
    @ExcelProperty("主键")
    private Long id;

    @Schema(description = "课程标题", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("课程标题")
    private String title;

    @Schema(description = "所属分类ID", example = "21461")
    @ExcelProperty("所属分类ID")
    private Long cateId;

    @Schema(description = "所属分类名称", example = "李四")
    @ExcelProperty("所属分类名称")
    private String cateName;

    @Schema(description = "封面图", example = "https://www.iocoder.cn")
    @ExcelProperty("封面图")
    private String coverUrl;

    @Schema(description = "课件数量")
    @ExcelProperty("课件数量")
    private Integer coursewareQty;

    @Schema(description = "课程时长(秒)")
    @ExcelProperty("课程时长(秒)")
    private Integer length;

    @Schema(description = "学习进度")
    @ExcelProperty("学习进度")
    private Integer learnProgress;

    @Schema(description = "学习人数")
    @ExcelProperty("学习人数")
    private Integer learnUserQty;

    @Schema(description = "完成人数")
    @ExcelProperty("完成人数")
    private Integer learnCompleteUserQty;

    @Schema(description = "课程状态(0-未发布,1-已发布,2-已结束)", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @ExcelProperty("课程状态(0-未发布,1-已发布,2-已结束)")
    private Integer courseStatus;

    @Schema(description = "状态（0-启用，1-禁用）", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @ExcelProperty("状态（0-启用，1-禁用）")
    private Integer status;

    @Schema(description = "备注", example = "你猜")
    @ExcelProperty("备注")
    private String remark;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    private List<CourseCoursewareSaveReqVO> courseCoursewareList;
}