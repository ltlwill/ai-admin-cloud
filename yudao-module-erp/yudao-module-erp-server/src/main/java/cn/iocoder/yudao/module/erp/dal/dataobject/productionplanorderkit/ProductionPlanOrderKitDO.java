package cn.iocoder.yudao.module.erp.dal.dataobject.productionplanorderkit;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDelDO;
import lombok.*;
import java.util.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 生产计划单齐套 DO
 *
 * @author 星汉管理员
 */
@TableName("erp_production_plan_order_kit")
@KeySequence("erp_production_plan_order_kit_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductionPlanOrderKitDO extends BaseDelDO {

    /**
     * 主键ID
     */
    @TableId
    private Long id;
    /**
     * 计划单表ID
     */
    private Long planOrderId;
    /**
     * 生产计划单编号
     */
    private String productionPlanNo;
    /**
     * 订单编号
     */
    private String orderNo;
    /**
     * 物料编码
     */
    private String materialCode;
    /**
     * 物料名称
     */
    private String materialName;
    /**
     * 规格型号描述
     */
    private String specModel;
    /**
     * 齐套数量
     */
    private BigDecimal kittedQty;
    /**
     * 齐套时间
     */
    private String kittedTime;
    /**
     * 状态（0-启用，1-禁用）
     */
    private Integer status;
    /**
     * 备注
     */
    private String remark;

}