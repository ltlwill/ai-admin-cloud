package cn.iocoder.yudao.module.erp.controller.admin.visitorrecords.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 访客登记 Response VO")
@Data
@ExcelIgnoreUnannotated
public class VisitorRecordsRespVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "28894")
//    @ExcelProperty("主键")
    private Long id;

    @Schema(description = "来访人姓名", requiredMode = Schema.RequiredMode.REQUIRED, example = "张三")
    @ExcelProperty("来访人姓名")
    private String visitorName;

    @Schema(description = "来访人电话")
    @ExcelProperty("来访人电话")
    private String visitorPhone;

    @ExcelProperty("来访人身份证")
    @Schema(description = "来访人身份证")
    private String visitorIdCard;

    @Schema(description = "来访人单位")
    @ExcelProperty("来访人单位")
    private String visitorUnit;

    @Schema(description = "访客人数")
    @ExcelProperty("访客人数")
    private String visitorQty;

    @Schema(description = "来访事由", example = "不好")
    @ExcelProperty("来访事由")
    private String visitReason;

    @Schema(description = "接待人", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("接待人")
    private String receiver;

    @Schema(description = "登记编号")
    @ExcelProperty("登记编号")
    private String registrationNo;

    @Schema(description = "登记时间")
    @ExcelProperty("登记时间")
    private String registrationTime;

    @Schema(description = "状态（0-启用，1-禁用）", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
//    @ExcelProperty("状态（0-启用，1-禁用）")
    private Integer status;

    @Schema(description = "备注", example = "你猜")
//    @ExcelProperty("备注")
    private String remark;

    @Schema(description = "创建时间")
//    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}