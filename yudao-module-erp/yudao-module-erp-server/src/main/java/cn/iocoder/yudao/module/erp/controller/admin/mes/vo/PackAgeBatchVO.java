package cn.iocoder.yudao.module.erp.controller.admin.mes.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import lombok.experimental.Accessors;

import java.util.Date;
import java.util.List;

@Schema(description = "管理后台 - MES包装入库汇总表 Request VO")
@Data
@Builder
@ToString(callSuper = true)
@AllArgsConstructor  // 生成全参构造函数（public）
@NoArgsConstructor   // 生成无参构造函数（public）
@Accessors(chain = true)
public class PackAgeBatchVO {

    @Schema(description = "序列号")
    private String serialNo;

    @Schema(description = "序列号")
    private List<String> serialNoList;

    @Schema(description = "工单")
    private String orderNo;

    @Schema(description = "入库批次号")
    private String batchNo;

    @Schema(description = "规格型号")
    private String materialModel;

    @Schema(description = "产品编码")
    private String productCode;

    @Schema(description = "入库位置")
    private String station;

    @Schema(description = "产品状态")
    private String stated;

    @Schema(description = "客户代码")
    private String CustomerCode;

    @Schema(description = "创建时间")
    private Date createTime;

    @Schema(description = "修改时间")
    private Date modifyTime;

    @Schema(description = "开始时间")
    private Date startTime;

    @Schema(description = "结束时间")
    private Date endTime;
}
