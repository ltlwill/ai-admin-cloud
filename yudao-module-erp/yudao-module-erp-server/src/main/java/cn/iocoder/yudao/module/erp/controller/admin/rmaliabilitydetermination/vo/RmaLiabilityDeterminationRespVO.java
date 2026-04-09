package cn.iocoder.yudao.module.erp.controller.admin.rmaliabilitydetermination.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 责任判定 Response VO")
@Data
@ExcelIgnoreUnannotated
public class RmaLiabilityDeterminationRespVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "1536")
    @ExcelProperty("id")
    private Integer id;

    @Schema(description = "责任负责人", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("责任负责人")
    private String manager;

    @Schema(description = "异常类型", requiredMode = Schema.RequiredMode.REQUIRED, example = "不好")
    @ExcelProperty("异常类型")
    private String exceptionReason;

    @Schema(description = "责任判断标准", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("责任判断标准")
    private String determinationStandards;

    @Schema(description = "判定结果", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("判定结果")
    private String determinateResult;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}