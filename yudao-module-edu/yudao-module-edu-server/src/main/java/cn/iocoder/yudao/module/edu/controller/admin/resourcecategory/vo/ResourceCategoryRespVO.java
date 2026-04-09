package cn.iocoder.yudao.module.edu.controller.admin.resourcecategory.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - EDU培训教育资源分类 Response VO")
@Data
@ExcelIgnoreUnannotated
public class ResourceCategoryRespVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "3659")
    @ExcelProperty("主键")
    private Long id;

    @Schema(description = "父ID(0-顶级)", requiredMode = Schema.RequiredMode.REQUIRED, example = "9412")
    @ExcelProperty("父ID(0-顶级)")
    private Long parentId;

    @Schema(description = "名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "李四")
    @ExcelProperty("名称")
    private String name;

    @Schema(description = "资源类型(0:课程中心资源,1:培训中心资源,2:测练中心资源,3:调研管理资源)", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @ExcelProperty("资源类型(0:课程中心资源,1:培训中心资源,2:测练中心资源,3:调研管理资源)")
    private Integer type;

    @Schema(description = "权重", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @ExcelProperty("权重")
    private Integer weight;

    @Schema(description = "状态（0-启用，1-禁用）", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @ExcelProperty("状态（0-启用，1-禁用）")
    private Integer status;

    @Schema(description = "备注", example = "你说的对")
    @ExcelProperty("备注")
    private String remark;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}