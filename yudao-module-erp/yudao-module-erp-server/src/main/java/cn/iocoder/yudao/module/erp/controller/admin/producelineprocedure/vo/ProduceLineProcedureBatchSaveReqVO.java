package cn.iocoder.yudao.module.erp.controller.admin.producelineprocedure.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

@Schema(description = "管理后台 - 产线工序关系新增/修改 Request VO")
@Data
public class ProduceLineProcedureBatchSaveReqVO {

    @Schema(description = "车间ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "24072")
    @NotNull(message = "车间不能为空")
    private Long shopFloorId;

    @Schema(description = "车间名称", example = "张三")
    private String shopFloorName;

    @Schema(description = "产线ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "6609")
    @NotNull(message = "产线不能为空")
    private Long produceLineId;

    @Schema(description = "产线名称", example = "张三")
    private String produceLineName;

    @Schema(description = "详细数据", example = "张三", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "详细数据不能为空")
    private List<ProduceLineProcedureSaveReqVO> produceLineProcedures;

}