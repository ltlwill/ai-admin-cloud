package cn.iocoder.yudao.module.erp.controller.admin.mes.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.ToString;

@Schema(description = "管理后台 - MES良品率汇总表 Request VO")
@Data
@Builder
@ToString(callSuper = true)
public class WipYieldVO {

    @Schema(description = "总数")
    private Integer count;

    @Schema(description = "工序")
    private String procedureCode;

    @Schema(description = "工序名称")
    private String procedureDesc;

    @Schema(description = "产品状态")
    private String productState;

    @Schema(description = "不良次数")
    private Integer defectCount;

}
