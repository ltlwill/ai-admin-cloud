package cn.iocoder.yudao.module.erp.controller.admin.producelineprocedureatv.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - 产线工序ATV工序明细分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ProduceLineProcedureAtvReqVO extends PageParam {

    @Schema(description = "车间ID", example = "10895")
    private Long shopFloorId;

    @Schema(description = "车间名称", example = "芋艿")
    private String shopFloorName;

    @Schema(description = "产线ID", example = "30282")
    private Long produceLineId;

    @Schema(description = "产线名称", example = "芋艿")
    private String produceLineName;

    @Schema(description = "工序ID", example = "27635")
    private Long workingProcedureId;

    @Schema(description = "工序名称", example = "赵六")
    private String workingProcedureName;

    @Schema(description = "状态（0-启用，1-禁用）", example = "1")
    private Integer status;
}