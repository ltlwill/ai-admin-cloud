package cn.iocoder.yudao.module.erp.controller.admin.rmamaterialdetail.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - RMA退货申请明细 Response VO")
@Data
@ExcelIgnoreUnannotated
public class RmaMaterialDetailInfoRespVO {

    @Schema(description = "id编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "13022")
    @ExcelProperty("id编号")
    private Integer id;

    @Schema(description = "sn号", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("sn号")
    private String rcardNo;

    @Schema(description = "sn号", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("sn号")
    private String productSn;

    @Schema(description = "crm的rma编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("crm的rma编号")
    private String crmRmaNo;

    @Schema(description = "是否接受：Y已接收，N未收到", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("是否接受：Y已接收，N未收到")
    private String isAccept;


    @Schema(description = "接收时间")
    @ExcelProperty("接收时间")
    private LocalDateTime acceptTime;


}