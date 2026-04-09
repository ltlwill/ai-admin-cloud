package cn.iocoder.yudao.module.erp.controller.admin.mes.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.ToString;

import java.math.BigDecimal;
import java.util.Date;

@Schema(description = "管理后台 - MES不良数据top表 Request VO")
@Data
public class DefectTopVO {

    @Schema(description = "序列号")
    private String rcardNo;

    @Schema(description = "工单号")
    private String orderNo;

    @Schema(description = "产线名称")
    private String lineDesc;

    @Schema(description = "计划数量")
    private Double planQty;

    @Schema(description = "开工时间")
    private Date planStartDate;

    @Schema(description = "产品代码")
    private String productCode;

    @Schema(description = "产品名称")
    private String materialModel;

    @Schema(description = "不良采集工序")
    private String stepCode;

    @Schema(description = "不良采集工序描述")
    private String procedureDesc;

    @Schema(description = "不良采集岗位")
    private String locationCode;

    @Schema(description = "不良编码")
    private String defectCode;

    @Schema(description = "不良名称")
    private String defectDesc;

    @Schema(description = "不良类型编码")
    private String defectClassCode;

    @Schema(description = "不良类型编码名称")
    private String defectClassDesc;

    @Schema(description = "采集时间")
    private Date createTime;

    @Schema(description = "工单备注")
    private String remarks;
}
