package cn.iocoder.yudao.module.erp.controller.admin.rmano.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - RMA客退申请编号 Response VO")
@Data
@ExcelIgnoreUnannotated
public class RmaNoRespVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "13022")
    private Integer id;

    @Schema(description = "日期")
    @ExcelProperty("日期")
    private Integer day;

    @Schema(description = "序号")
    @ExcelProperty("序号")
    private Integer no;

    @Schema(description = "完整序号")
    @ExcelProperty("完整序号")
    private String fullNo;

    @Schema(description = "状态（0-启用，1-禁用）", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @ExcelProperty("状态（0-启用，1-禁用）")
    private Integer status;

    @Schema(description = "备注", example = "你猜")
    @ExcelProperty("备注")
    private String remark;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}