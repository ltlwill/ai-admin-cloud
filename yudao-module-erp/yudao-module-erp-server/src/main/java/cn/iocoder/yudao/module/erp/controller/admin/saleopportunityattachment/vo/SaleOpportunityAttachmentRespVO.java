package cn.iocoder.yudao.module.erp.controller.admin.saleopportunityattachment.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 销售机会附件 Response VO")
@Data
@ExcelIgnoreUnannotated
public class SaleOpportunityAttachmentRespVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "31382")
    @ExcelProperty("主键")
    private Long id;

    @Schema(description = "销售机会ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "7513")
    @ExcelProperty("销售机会ID")
    private Long opportunityId;

    @Schema(description = "附件ID", example = "24655")
    @ExcelProperty("附件ID")
    private String fileId;

    @Schema(description = "附件名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "王五")
    @ExcelProperty("附件名称")
    private String fileName;

    @Schema(description = "文件相对路径")
    @ExcelProperty("文件相对路径")
    private String fileRalePath;

    @Schema(description = "文件绝对路径")
    @ExcelProperty("文件绝对路径")
    private String fileAbsPath;

    @Schema(description = "附件链接", requiredMode = Schema.RequiredMode.REQUIRED, example = "https://www.iocoder.cn")
    @ExcelProperty("附件链接")
    private String fileUrl;

    @Schema(description = "附件大小")
    @ExcelProperty("附件大小")
    private Long fileSize;

    @Schema(description = "附件类型(0-基本信息附件,1-研发反馈附件,2-光学研发附件,3-机械研发附件)")
    @ExcelProperty("附件类型(0-基本信息附件,1-研发反馈附件,2-光学研发附件,3-机械研发附件)")
    private Integer type;

    @Schema(description = "研发阶段(0-dp0,1-dp1,2-dp2,3-dp3,4-dp4)", example = "1")
    @ExcelProperty("研发阶段(0-dp0,1-dp1,2-dp2,3-dp3,4-dp4)")
    private Integer rdStage;

    @Schema(description = "临时销售机会ID")
    private String tempOpportunityId;

    @Schema(description = "研发人员ID")
    private String developerId;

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