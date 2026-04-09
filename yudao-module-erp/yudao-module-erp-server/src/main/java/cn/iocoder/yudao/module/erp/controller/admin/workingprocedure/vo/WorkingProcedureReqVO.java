package cn.iocoder.yudao.module.erp.controller.admin.workingprocedure.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - 工序管理分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class WorkingProcedureReqVO extends PageParam {

    @Schema(description = "工序编号", example = "1001")
    private Long id;

    @Schema(description = "工序名称", example = "张三")
    private String name;

    @Schema(description = "状态（0-启用，1-禁用）", example = "1")
    private Integer status;

}