package cn.iocoder.yudao.module.erp.controller.admin.productionplanorder.vo;

import cn.iocoder.yudao.module.erp.controller.admin.productionplanorderschedule.vo.ProductionPlanOrderScheduleRespVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Schema(description = "管理后台 - 销售订单主新增/修改 Request VO")
@Data
public class ProductionPlanOrderPartUpdateReqVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "17187")
    private Long id;

    @Schema(description = "优先级", example = "3")
    private Integer priority;

    @Schema(description = "排产数量", example = "999")
    private BigDecimal scheduledQty;

    @Schema(description = " 齐套数量", example = "999")
    private BigDecimal kittedQty;

    @Schema(description = " 上线时间", example = "2025/10/07")
    private String onlineTime;

    @Schema(description = " 产出时间", example = "2025/10/07")
    private String outputTime;

    @Schema(description = "产线ID", example = "12905")
    private Integer produceLineId;

    @Schema(description = " 手动库存", example = "999")
    private BigDecimal manualStock;

    @Schema(description = "是否排产(0-不排产,1-排产)", example = "1")
    private Integer scheduleState;

    @Schema(description = "壳体", example = "XX12")
    private String shellType;

    @Schema(description = "排产明细")
    private List<ProductionPlanOrderScheduleRespVO> scheduleDetail;

}