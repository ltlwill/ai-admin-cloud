package cn.iocoder.yudao.module.erp.controller.admin.producelineshelltype.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 产线壳体关系 Response VO")
@Data
@ExcelIgnoreUnannotated
public class ProduceLineShellTypeRespVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "14146")
    @ExcelProperty("主键")
    private Long id;

    @Schema(description = "壳体", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @ExcelProperty("壳体")
    private String shellType;

    @Schema(description = "车间ID", example = "1180")
    @ExcelProperty("车间ID")
    private Long workShopId;

    @Schema(description = "产线ID", example = "20937")
    @ExcelProperty("产线ID")
    private Long produceLineId;

    @Schema(description = "产线编码")
    @ExcelProperty("产线编码")
    private String produceLineCode;

    @Schema(description = "状态（0-启用，1-禁用）", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @ExcelProperty("状态（0-启用，1-禁用）")
    private Integer status;

    @Schema(description = "备注", example = "你说的对")
    @ExcelProperty("备注")
    private String remark;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}