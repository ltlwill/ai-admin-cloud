package cn.iocoder.yudao.module.erp.controller.admin.rmamanagerdetail.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - RMA退货管理明细 Response VO")
@Data
@ExcelIgnoreUnannotated
public class RmaManagerDetailRespVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "18053")
    @ExcelProperty("id")
    private Integer id;

    @Schema(description = "用户id", requiredMode = Schema.RequiredMode.REQUIRED, example = "16000")
    @ExcelProperty("用户id")
    private Integer userId;

    @Schema(description = "用户别名", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("用户别名")
    private String userAlias;

    @Schema(description = "退货类型", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @ExcelProperty("退货类型")
    private Integer returnType;

    @Schema(description = "产品类型", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @ExcelProperty("产品类型")
    private Integer productType;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}