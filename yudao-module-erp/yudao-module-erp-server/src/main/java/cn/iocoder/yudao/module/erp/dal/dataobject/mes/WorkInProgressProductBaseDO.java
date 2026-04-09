package cn.iocoder.yudao.module.erp.dal.dataobject.mes;

import com.fhs.core.trans.vo.TransPojo;
import lombok.*;

import java.io.Serializable;

@Data
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class WorkInProgressProductBaseDO implements Serializable, TransPojo {
    /**
     * 主键
     */
//    @TableId
//    protected Long id;
    protected String rcardNo; // 序号
    protected String orderNo; // 工单编号
    protected String materialSpec; // 物料信息
    protected String productCode; //产品代码
    protected String routeState; // 途程状态(NORMAL/ASSIGN)
    protected String productState; // 产品状态(GOOD/DEFECT)
    protected String rcardState; // 序号状态(NEW/MERGE/WIP:在制 / DEFECT:不良品/SPLIT:已拆分/ CONVERT:已转换/ REJECT: QC判退 /HOLD:冻结/OFFWO:脱离工单/COMPLETE:完工/PROCESS 处理中)
    protected String prevStepCode; // 上一工步代码
    protected String lastStepCode; // 最后工步代码
    protected String nextStepCode; // 下一工步代码
    protected String lastMoveinTime; // 最后入站时间
    protected String lastMoveoutTime; // 最后出站时间
    protected String chipsQty; // 芯片数
    protected String productModel; // 产品规格型号
    protected String productDesc; // 产品描述 产品名称
    protected String prodFamilyCode; // 产品系列编码
    protected String prodFamilyDesc; // 产品系列描述
    protected String procedureCode; // 工序编码
    protected String procedureDesc; // 工序描述
    protected String workshopCode; // 车间代码
    protected String workshopDesc; // 车间名称
    protected String locationCode; // 工位代码
    protected String worklineCode; // 产线代码
    protected String worklineDesc; // 产线名称
    protected String erpMaterialId; // ERP物料ID
    protected String materialShortCode; // 物料短码
    protected String materialCode; // 物料代码
    protected String materialNameEng; // 物料英文名称
    protected String materialDesc; // 物料描述
    protected String materialName; // 物料名称
    protected String materialModel; // 物料型号
    protected String materialUnit; // 物料单位
    protected String materialType; // 物料类型原材料：Raw成品：Finish半成品：Semi
}
