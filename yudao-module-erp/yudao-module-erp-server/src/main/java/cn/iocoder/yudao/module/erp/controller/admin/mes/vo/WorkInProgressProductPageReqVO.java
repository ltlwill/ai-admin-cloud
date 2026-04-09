package cn.iocoder.yudao.module.erp.controller.admin.mes.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - MES在制品信息分页 Request VO")
@Data
@Builder
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class WorkInProgressProductPageReqVO extends PageParam {
    private String batchNo; // 汇总批号
    private String rcardNo; // 序号
    private String orderNo; // 工单编号
    private String materialSpec; // 物料信息
    private String productCode; //产品代码
    private String routeState; // 途程状态(NORMAL/ASSIGN)
    private String productState; // 产品状态(GOOD/DEFECT)
    private String rcardState; // 序号状态(NEW/MERGE/WIP:在制 / DEFECT:不良品/SPLIT:已拆分/ CONVERT:已转换/ REJECT: QC判退 /HOLD:冻结/OFFWO:脱离工单/COMPLETE:完工/PROCESS 处理中)
    private String prevStepCode; // 上一工步代码
    private String lastStepCode; // 最后工步代码
    private String nextStepCode; // 下一工步代码
    private String lastMoveinTime; // 最后入站时间
    private String lastMoveoutTime; // 最后出站时间
    private String chipsQty; // 芯片数
    private String productModel; // 产品规格型号
    private String productDesc; // 产品描述 产品名称
    private String prodFamilyCode; // 产品系列编码
    private String prodFamilyDesc; // 产品系列描述
    private String procedureCode; // 工序编码
    private String procedureDesc; // 工序描述
    private String workshopCode; // 车间代码
    private String workshopDesc; // 车间名称
    private String locationCode; // 工位代码
    private String worklineCode; // 产线名称
    private String worklineDesc; // 产线名称
    private String erpMaterialId; // ERP物料ID
    private String materialShortCode; // 物料短码
    private String materialCode; // 物料代码
    private String materialNameEng; // 物料英文名称
    private String materialDesc; // 物料描述
    private String materialName; // 物料名称
    private String materialModel; // 物料型号
    private String materialUnit; // 物料单位
    private String materialType; // 物料类型原材料：Raw成品：Finish半成品：Semi
    private Integer status; // 状态
}
