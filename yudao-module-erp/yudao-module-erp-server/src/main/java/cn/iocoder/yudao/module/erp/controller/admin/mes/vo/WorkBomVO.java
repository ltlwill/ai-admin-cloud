package cn.iocoder.yudao.module.erp.controller.admin.mes.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Date;

@Schema(description = "管理后台 - MES物料bom Request VO")
@Data
public class WorkBomVO extends PageParam {

    @Schema(description = "工单号")
    private String orderNo;

    @Schema(description = "产品编码")
    private String productCode;

    @Schema(description = "产品名称")
    private String productModel;

    @Schema(description = "物料编码")
    private String partCode;

    @Schema(description = "物料名称")
    private String materialName;

    @Schema(description = "数量")
    private Double unitQty;

    @Schema(description = "单位")
    private String unitCode;

    @Schema(description = "时间")
    private Date createTime;

}
