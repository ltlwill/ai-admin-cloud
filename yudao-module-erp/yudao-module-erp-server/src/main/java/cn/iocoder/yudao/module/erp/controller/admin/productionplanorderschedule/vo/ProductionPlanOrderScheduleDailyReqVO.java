package cn.iocoder.yudao.module.erp.controller.admin.productionplanorderschedule.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY;

@Schema(description = "管理后台 - 生产计划单排产分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = false)
@ToString(callSuper = true)
public class ProductionPlanOrderScheduleDailyReqVO  {


    @Schema(description = "物料编码")
    private String materialCode;

    @Schema(description = "车间id", example = "19817")
    private  Long workShopId;


    @Schema(description = "产线id", example = "19817")
    private  Long produceLineId;


    @Schema(description = "规格型号描述")
    private String specModel;


    @Schema(description = "上线时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY)
    private String onlineTime;



}