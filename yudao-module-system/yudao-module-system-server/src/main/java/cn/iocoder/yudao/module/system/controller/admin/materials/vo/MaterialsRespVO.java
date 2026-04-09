package cn.iocoder.yudao.module.system.controller.admin.materials.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 系统物料 Response VO")
@Data
@ExcelIgnoreUnannotated
public class MaterialsRespVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "24029")
    @ExcelProperty("主键ID")
    private Integer id;

    @Schema(description = "物料编码", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("物料编码")
    private String materialCode;

    @Schema(description = "物料名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "张三")
    @ExcelProperty("物料名称")
    private String materialName;

    @Schema(description = "规格型号")
    @ExcelProperty("规格型号")
    private String specification;

    @Schema(description = "芯片路数")
    @ExcelProperty("芯片路数")
    private Integer chipChannels;

    @Schema(description = "壳体类型", example = "2")
    @ExcelProperty("壳体类型")
    private String shellType;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @Schema(description = "产品系列")
    @ExcelProperty("产品系列")
    private String productSeries;

    @Schema(description = "车间")
    @ExcelProperty("车间")
    private String workshop;

    @Schema(description = "芯片类型", example = "2")
    @ExcelProperty("芯片类型")
    private String chipType;

    @Schema(description = "系列")
    @ExcelProperty("系列")
    private String series;

}