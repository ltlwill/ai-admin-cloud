package cn.iocoder.yudao.module.erp.controller.admin.visitorrecords.vo;

import lombok.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 访客登记分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class VisitorRecordsPageReqVO extends PageParam {

    @Schema(description = "姓名", example = "张三")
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

    @Schema(description = "来访事由")
    private String receiver;

    @Schema(description = "登记编号")
    private String registrationNo;

    @Schema(description = "登记时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private String[] registrationTime;

    @Schema(description = "状态（0-启用，1-禁用）", example = "1")
    private Integer status;

    @Schema(description = "备注", example = "你猜")
    private String remark;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}