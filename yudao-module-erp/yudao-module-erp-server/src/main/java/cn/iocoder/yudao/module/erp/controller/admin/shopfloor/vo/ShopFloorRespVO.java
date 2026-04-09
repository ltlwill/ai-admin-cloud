package cn.iocoder.yudao.module.erp.controller.admin.shopfloor.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 车间管理 Response VO")
@Data
@ExcelIgnoreUnannotated
public class ShopFloorRespVO {

    @Schema(description = "车间编号（主键,起始值1000）", requiredMode = Schema.RequiredMode.REQUIRED, example = "3134")
    @ExcelProperty("车间编号（主键,起始值1000）")
    private Long id;

    @Schema(description = "车间名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "张三")
    @ExcelProperty("车间名称")
    private String name;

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