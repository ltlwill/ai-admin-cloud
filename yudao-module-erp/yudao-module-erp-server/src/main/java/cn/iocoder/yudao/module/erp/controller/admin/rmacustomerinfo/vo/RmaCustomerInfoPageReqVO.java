package cn.iocoder.yudao.module.erp.controller.admin.rmacustomerinfo.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - RMA客户信息分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class RmaCustomerInfoPageReqVO extends PageParam {

    @Schema(description = "客户编码")
    private String code;

    @Schema(description = "客户名称", example = "李四")
    private String name;

    @Schema(description = "客户账号", example = "8886")
    private String account;

    @Schema(description = "客户密码")
    private String password;

    @Schema(description = "销售负责人ID", example = "18394")
    private String salerId;

    @Schema(description = "销售负责人名称", example = "王五")
    private String salerName;

    @Schema(description = "状态（0-启用，1-禁用）", example = "1")
    private Integer status;

    @Schema(description = "备注", example = "你猜")
    private String remark;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}