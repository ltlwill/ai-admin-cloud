package cn.iocoder.yudao.module.erp.controller.admin.workingprocedure.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 工序管理 Response VO")
@Data
@ExcelIgnoreUnannotated
public class WorkingProcedureRespVO {

    @Schema(description = "工序编号（主键，起始值1000）", requiredMode = Schema.RequiredMode.REQUIRED, example = "7435")
    @ExcelProperty("工序编号（主键，起始值1000）")
    private Long id;

    @Schema(description = "工序名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "张三")
    @ExcelProperty("工序名称")
    private String name;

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