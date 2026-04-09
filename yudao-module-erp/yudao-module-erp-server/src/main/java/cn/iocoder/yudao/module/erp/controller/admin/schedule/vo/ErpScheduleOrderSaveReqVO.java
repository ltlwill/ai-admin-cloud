package cn.iocoder.yudao.module.erp.controller.admin.schedule.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import jakarta.validation.constraints.*;

@Schema(description = "管理后台 - ERP排产计划新增/修改 Request VO")
@Data
public class ErpScheduleOrderSaveReqVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "25339")
    private Integer id;

    @Schema(description = "工单号", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "工单号不能为空")
    private String workNo;

    @Schema(description = "生产计划单号", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "生产计划单号不能为空")
    private String productionPlanNo;

    @Schema(description = "工单类型：1-普通工单 2-特殊工单", example = "1")
    private Integer orderType;

    @Schema(description = "产品代码", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "产品代码不能为空")
    private String materialCode;

    @Schema(description = "产品名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "芋艿")
    @NotEmpty(message = "产品名称不能为空")
    private String materialName;

    @Schema(description = "规格型号")
    private String specModel;

    @Schema(description = "车间id", requiredMode = Schema.RequiredMode.REQUIRED, example = "19817")
    @NotNull(message = "车间id不能为空")
    private Long workshopId;

    @Schema(description = "产线id", requiredMode = Schema.RequiredMode.REQUIRED, example = "19817")
    @NotNull(message = "车间id不能为空")
    private Long produceLineId;

    @Schema(description = "数量", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "数量不能为空")
    private Integer scheduleQty;

    @Schema(description = "开工日期")
    private String startWorkDate;

    @Schema(description = "完工日期")
    private String completeWorkDate;

    @Schema(description = "备注", example = "你猜")
    private String remark;

    @Schema(description = "客户预估提货日期")
    private String estimatedDeliveryDate;

    @Schema(description = "壳体类型")
    private String shellType;
}