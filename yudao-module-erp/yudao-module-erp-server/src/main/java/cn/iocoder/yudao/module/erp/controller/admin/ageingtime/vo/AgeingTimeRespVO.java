package cn.iocoder.yudao.module.erp.controller.admin.ageingtime.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - ERP 芯片老化时间 Response VO")
@Data
@ExcelIgnoreUnannotated
public class AgeingTimeRespVO {

    @Schema(description = "主键id", requiredMode = Schema.RequiredMode.REQUIRED, example = "31985")
    @ExcelProperty("主键id")
    private Long id;

    @Schema(description = "状态", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @ExcelProperty("状态")
    private Integer status;

    @Schema(description = "规格型号")
    @ExcelProperty("规格型号")
    private String standard;

    @Schema(description = "老化时间(天)")
    @ExcelProperty("老化时间(天)")
    private BigDecimal ageingTime;

    @Schema(description = "备注", example = "你猜")
    @ExcelProperty("备注")
    private String remark;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}