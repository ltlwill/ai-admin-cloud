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
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class WipSummaryRespVO extends PageParam {

    @Schema(description = "产线名称")
    @ExcelProperty("产线名称")
    private String worklineDesc; // 产线名称

    @Schema(description = "成品料号")
    @ExcelProperty("成品料号")
    private String materialCode; // 物料代码

    @Schema(description = "规格")
    @ExcelProperty("规格")
    private String materialModel;

    @Schema(description = "WIP数量")
    @ExcelProperty("WIP数量")
    private Integer  wip;


    @Schema(description = "单芯片路数")
    @ExcelProperty("单芯片路数")
    private Integer chipChannels;

    @Schema(description = "总路数")
    @ExcelProperty("总路数")
    private Integer chipChannelsAll;

    @Schema(description = "ATV")
    @ExcelProperty("ATV")
    private Integer atv;

    @Schema(description = "Datacon")
    @ExcelProperty("Datacon")
    private Integer datacon;

    @Schema(description = "FAC耦合")
    @ExcelProperty("FAC耦合")
    private Integer fac;

    @Schema(description = "光纤耦合")
    @ExcelProperty("光纤耦合")
    private Integer ofc;

    @Schema(description = "FL透镜耦合")
    @ExcelProperty("FL透镜耦合")
    private Integer fl;

    @Schema(description = "Mirror耦合")
    @ExcelProperty("Mirror耦合")
    private Integer mirror;

    @Schema(description = "PC1测试开始")
    @ExcelProperty("PC1测试开始")
    private Integer pc1St;

    @Schema(description = "PC1测试")
    @ExcelProperty("PC1测试")
    private Integer pc1;

    @Schema(description = "封盖")
    @ExcelProperty("封盖")
    private Integer b4burs;

    @Schema(description = "检漏")
    @ExcelProperty("检漏")
    private Integer lehe;

    @Schema(description = "老化开始")
    @ExcelProperty("老化开始")
    private Integer aggs;

    @Schema(description = "老化结束")
    @ExcelProperty("老化结束")
    private Integer ages;

    @Schema(description = "PC3测试开始")
    @ExcelProperty("PC3测试开始")
    private Integer pc3St;

    @Schema(description = "PC3测试")
    @ExcelProperty("PC3测试")
    private Integer pc3;

    @Schema(description = "短路测试")
    @ExcelProperty("短路测试")
    private Integer isTe;

    @Schema(description = "包装")
    @ExcelProperty("包装")
    private Integer pake;

    @Schema(description = "维修回流")
    @ExcelProperty("维修回流")
    private Integer returnFlow;

    @Schema(description = "维修房")
    @ExcelProperty("维修房")
    private Integer repairRoom;


}
