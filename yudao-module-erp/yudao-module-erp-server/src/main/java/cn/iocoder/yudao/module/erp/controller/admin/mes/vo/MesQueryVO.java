package cn.iocoder.yudao.module.erp.controller.admin.mes.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.ToString;

import java.util.List;

/**
 * @author devserver
 */
@Schema(description = "管理后台 - MES查询条件通用 Request VO")
@Data
@Builder
@ToString(callSuper = true)
public class MesQueryVO extends PageParam {

    @Schema(description = "产品状态")
    private String productState;

    @Schema(description = "产线编码集合")
    private List<String> lineCode;

    @Schema(description = "规格型号")
    private String productModel;

    @Schema(description = "工单号")
    private String orderNo;

    @Schema(description = "开始时间")
    private Long startTime;

    @Schema(description = "结束时间")
    private Long endTime;

}
