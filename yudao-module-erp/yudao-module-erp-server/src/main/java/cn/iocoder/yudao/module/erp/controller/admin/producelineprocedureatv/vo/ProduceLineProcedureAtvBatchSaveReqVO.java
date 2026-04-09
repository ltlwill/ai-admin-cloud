package cn.iocoder.yudao.module.erp.controller.admin.producelineprocedureatv.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

@Schema(description = "管理后台 - 产线工序ATV工序明细新增/修改 Request VO")
@Data
public class ProduceLineProcedureAtvBatchSaveReqVO {
    
    @Schema(description = "车间ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "10895")
    @NotNull(message = "车间ID不能为空")
    private Long shopFloorId;

    @Schema(description = "车间名称", example = "芋艿")
    private String shopFloorName;

    @Schema(description = "产线ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "30282")
    @NotNull(message = "产线ID不能为空")
    private Long produceLineId;

    @Schema(description = "产线名称", example = "芋艿")
    private String produceLineName;

    @Schema(description = "工序ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "27635")
    @NotNull(message = "工序ID不能为空")
    private Long workingProcedureId;

    @Schema(description = "工序名称", example = "赵六")
    private String workingProcedureName;

    @Schema(description = "ATV明细信息")
    List<ProduceLineProcedureAtvSaveReqVO> atvDetails;

}