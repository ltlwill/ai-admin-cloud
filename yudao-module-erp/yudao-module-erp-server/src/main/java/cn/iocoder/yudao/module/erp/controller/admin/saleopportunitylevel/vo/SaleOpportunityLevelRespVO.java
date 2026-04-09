package cn.iocoder.yudao.module.erp.controller.admin.saleopportunitylevel.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 项目等级 Response VO")
@Data
@ExcelIgnoreUnannotated
public class SaleOpportunityLevelRespVO {

    @Schema(description = "等级id", requiredMode = Schema.RequiredMode.REQUIRED, example = "1667")
    @ExcelProperty("等级id")
    private Integer id;

    @Schema(description = "等级名", example = "赵六")
    @ExcelProperty("等级名")
    private String rankName;

    @Schema(description = "分数")
    @ExcelProperty("分数")
    private BigDecimal score;

    @Schema(description = "备注", example = "随便")
    @ExcelProperty("备注")
    private String remark;

    @Schema(description = "状态", example = "2")
    @ExcelProperty("状态")
    private Integer status;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}