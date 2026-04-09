package cn.iocoder.yudao.module.erp.controller.admin.tcas.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;


@Schema(description = "管理后台 - PC1与PC3散点图 request VO")
@Data
@Builder
@ToString(callSuper = true)
public class ChipScatterPlotReqVO {

    @Schema(description = "开始日期")
    private String workTime;
    /**
     * 产品型号
     */
    @Schema(description = "产品型号")
    private String productCode;


    @Schema(description = "开始日期")
    private String startTime;


    @Schema(description = "结束日期")
    private String endTime;

    @Schema(description = "工单号")
    private String orderNo;

}
