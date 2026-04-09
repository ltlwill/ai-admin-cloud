package cn.iocoder.yudao.module.erp.controller.admin.mes.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - MES在制品汇总信息分页 Request VO")
@Data
@Builder
@ToString(callSuper = true)
public class WipSummaryPageReqVO {

    @Schema(description = "产线id", example = "19817")
    private Long produceLineId;// 产线名称

    @Schema(description = "成品料号")
    private String materialCode; // 物料代码

    @Schema(description = "规格")
    private String materialModel; // 规格

    @Schema(description = "芯片路数")
    private Integer chipChannels; // 芯片路数

}
