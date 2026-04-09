package cn.iocoder.yudao.module.erp.controller.admin.visitorrecords.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import jakarta.validation.constraints.*;

@Schema(description = "管理后台 - 访客登记新增/修改 Request VO")
@Data
public class VisitorRecordsSaveReqVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "28894")
    private Long id;

    @Schema(description = "姓名", requiredMode = Schema.RequiredMode.REQUIRED, example = "张三")
    @NotEmpty(message = "姓名不能为空")
    private String visitorName;

    @Schema(description = "电话")
    private String visitorPhone;

    @Schema(description = "身份证")
    private String visitorIdCard;

    @Schema(description = "单位")
    private String visitorUnit;

    @Schema(description = "访客人数")
    private String visitorQty;

    @Schema(description = "来访事由", example = "不好")
    private String visitReason;

    @Schema(description = "来访事由", requiredMode = Schema.RequiredMode.REQUIRED)
    private String receiver;

    @Schema(description = "登记编号")
    private String registrationNo;

    @Schema(description = "登记时间")
    private String registrationTime;

    @Schema(description = "状态（0-启用，1-禁用）", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
//    @NotNull(message = "状态（0-启用，1-禁用）不能为空")
    private Integer status;

    @Schema(description = "备注", example = "你猜")
    private String remark;

}