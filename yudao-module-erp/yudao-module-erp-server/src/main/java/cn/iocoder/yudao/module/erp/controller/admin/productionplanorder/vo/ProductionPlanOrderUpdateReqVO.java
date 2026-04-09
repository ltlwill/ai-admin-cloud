package cn.iocoder.yudao.module.erp.controller.admin.productionplanorder.vo;

import cn.iocoder.yudao.module.erp.controller.admin.productionplanorderschedule.vo.ProductionPlanOrderScheduleRespVO;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Schema(description = "管理后台 - 销售订单主新增/修改 Request VO")
@Data
@Builder
public class ProductionPlanOrderUpdateReqVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "17187")
    private Long id;

    @Schema(description = "订单状态(0-未排产,1-已排产,2-生产中,3-已完成,4-已终止,5-预排产)")
    private Integer orderStatus;

    @Schema(description = "已排产数量(即已封存的排产数量)", example = "999")
    private Integer scheduledQty;

}