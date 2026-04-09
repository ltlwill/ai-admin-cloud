package cn.iocoder.yudao.module.erp.controller.admin.projectevaluationattachment.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 项目价值评估附件 Response VO")
@Data
@ExcelIgnoreUnannotated
public class ProjectEvaluationAttachmentRespVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "6610")
    @ExcelProperty("主键")
    private Long id;

    @Schema(description = "项目价值评估表ID", example = "19057")
    @ExcelProperty("项目价值评估表ID")
    private Long projectId;

    @Schema(description = "附件名称", example = "附件名称")
    @ExcelProperty("附件名称")
    private String fileName;

    @Schema(description = "附件链接", requiredMode = Schema.RequiredMode.REQUIRED, example = "https://www.iocoder.cn")
    @ExcelProperty("附件链接")
    private String fileUrl;

    @Schema(description = "附件类型(0-CRM基本信息附件,1-CRM研发反馈附件,2-高级研发附件,3-设计附件,4-α样品附件,5-销售附件,6-光学研发附件,7-机械研发附件)", example = "1")
    @ExcelProperty("附件类型(0-CRM基本信息附件,1-CRM研发反馈附件,2-高级研发附件,3-设计附件,4-α样品附件,5-销售附件,6-光学研发附件,7-机械研发附件)")
    private Integer type;

    @Schema(description = "状态（0-启用，1-禁用）", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @ExcelProperty("状态（0-启用，1-禁用）")
    private Integer status;

    @Schema(description = "备注", example = "你猜")
    @ExcelProperty("备注")
    private String remark;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}