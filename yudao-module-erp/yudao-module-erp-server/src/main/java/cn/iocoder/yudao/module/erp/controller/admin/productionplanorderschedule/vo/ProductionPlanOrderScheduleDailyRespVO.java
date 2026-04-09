package cn.iocoder.yudao.module.erp.controller.admin.productionplanorderschedule.vo;

import cn.iocoder.yudao.module.erp.controller.admin.product.vo.product.ErpProductRespVO;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - 每日生产计划单排产 Response VO")
@Data
@ExcelIgnoreUnannotated
public class ProductionPlanOrderScheduleDailyRespVO {


    @Schema(description = "物料编码", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("物料编码")
    private String materialCode;


    @Schema(description = "规格型号描述")
    @ExcelProperty("规格型号描述")
    private String specModel;

    @Schema(description = "排产数量")
    @ExcelProperty("排产数量")
    private BigDecimal scheduledQty;

    @Schema(description = "芯片数")
    @ExcelProperty("芯片数")
    private Integer chipChannels;


    @Schema(description = "上线时间")
    @ExcelProperty("上线时间")
    private String onlineTime;


    @Schema(description = "生产线")
    private String produceLineCode;

    @Schema(description = "车间")
    private String workShopName;
}