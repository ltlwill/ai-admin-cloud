package cn.iocoder.yudao.module.erp.controller.admin.tcas.vo;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.ToString;

import java.util.List;

@Schema(description = "管理后台 - PC1与PC3芯片不良率 request VO")
@Data
@Builder
@ToString(callSuper = true)
public class ChipFailRateReqVO {
    /**
     * 开始日期
     */
    @Schema(description = "开始日期")
    private String startTime;
    /**
     * 结束日期
     */
    @Schema(description = "结束日期")
    private String endTime;
    /**
     * 产品型号
     */
    @Schema(description = "产品型号")
    private String productCode;
    /**
     * 产品型号
     */
    @Schema(description = "工单单号")
    private String orderNo;
    /**
     * 序列号集合
     */
    @Schema(description = "序列号集合")
    private List<String> rcardNoList;

    /**
     * 拼接的sql
     */
    @Schema(description = "拼接的sql")
    private String sql;

}
