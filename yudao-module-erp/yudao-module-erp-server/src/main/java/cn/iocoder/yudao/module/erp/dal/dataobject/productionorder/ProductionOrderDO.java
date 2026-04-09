package cn.iocoder.yudao.module.erp.dal.dataobject.productionorder;

import lombok.*;
import java.util.*;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 生产列 DO
 *
 * @author 星汉管理员
 */
@TableName("erp_production_order")
@KeySequence("erp_production_order_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductionOrderDO extends BaseDO {

    /**
     * ID
     */
    @TableId
    private Integer id;
    /**
     * 单据编号（XH250804014）
     */
    private String no;
    /**
     * 单据日期（2025/9/1）
     */
    private String orderTime;
    /**
     * 单据状态（0-创建，1-审核中，2-已审核）
     */
    private String approvalStatus;
    /**
     * 备注（这是一个测试信息）
     */
    private String summary;
    /**
     * 金蝶创建人（张三）
     */
    private String kingCreator;
    /**
     * 物料编码（D01AA1184）
     */
    private String materialCode;
    /**
     * 物料名称（10W 915泵源 L1壳体 1 -105μm光纤（R））
     */
    private String materialName;
    /**
     * 规格型号（915L10105-R）
     */
    private String specModel;
    /**
     * 生产车间（N9XX/小泵）
     */
    private String workshop;
    /**
     * 生产线（器件-蓝光）
     */
    private String productLine;
    /**
     * 单位（如：Pcs、个）
     */
    private String unit;
    /**
     * 数量（111）
     */
    private String quantity;
    /**
     * 业务状态（0-开工，1-完工，2-计划确认，3-结案）
     */
    private String businessStatus;
    /**
     * 下达日期（2025/9/1）
     */
    private String releasedDate;
    /**
     * 计划开工日期（2025/9/1）
     */
    private String planWorkDate;
    /**
     * 未入库数量（100）
     */
    private String notInStockQty;
    /**
     * 合格品入库数量（500）
     */
    private String inStockQty;
    /**
     * 领料状态（0-未领料，1-部分领料，2-全部领料）
     */
    private String materialStatus;
    /**
     * PLM生命周期（0-量产，1-试产，2-归档）
     */
    private String plmLifecycle;

}