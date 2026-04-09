package cn.iocoder.yudao.module.erp.controller.admin.rmacustomerinfo.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - RMA客户信息 Response VO")
@Data
@ExcelIgnoreUnannotated
public class RmaCustomerInfoRespVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "12423")
    @ExcelProperty("主键")
    private Long id;

    @Schema(description = "客户编码", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("客户编码")
    private String code;

    @Schema(description = "客户名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "李四")
    @ExcelProperty("客户名称")
    private String name;

    @Schema(description = "客户账号", requiredMode = Schema.RequiredMode.REQUIRED, example = "8886")
    @ExcelProperty("客户账号")
    private String account;

    @Schema(description = "客户密码")
    @ExcelProperty("客户密码")
    private String password;

    @Schema(description = "销售负责人ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "18394")
    @ExcelProperty("销售负责人ID")
    private String salerId;

    @Schema(description = "销售负责人名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "王五")
    @ExcelProperty("销售负责人名称")
    private String salerName;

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