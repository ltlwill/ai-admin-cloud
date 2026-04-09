package cn.iocoder.yudao.module.erp.controller.admin.rmaanalysisconfig.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - RMA产品分析配置 Response VO")
@Data
@ExcelIgnoreUnannotated
public class RmaAnalysisConfigRespVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "7218")
    @ExcelProperty("主键")
    private Long id;

    @Schema(description = "技术负责人ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "1718")
    @ExcelProperty("技术负责人ID")
    private String techLeaderId;

    @Schema(description = "技术负责人名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "李四")
    @ExcelProperty("技术负责人名称")
    private String techLeaderName;

    @Schema(description = "退货类型", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @ExcelProperty("退货类型")
    private String returnType;

    @Schema(description = "产品类型", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @ExcelProperty("产品类型")
    private String productType;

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