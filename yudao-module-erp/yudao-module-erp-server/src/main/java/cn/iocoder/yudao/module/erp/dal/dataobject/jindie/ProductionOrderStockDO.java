package cn.iocoder.yudao.module.erp.dal.dataobject.jindie;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.math.BigDecimal;

@TableName("t_production_order_stock")
@KeySequence("t_production_order_stock_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductionOrderStockDO extends BaseDO {

    @TableId
    private Long id;

    private String fid;

    private String billNo;

    private String billType;
    /**
     * 物料编码
     */
    private String materialCode;
    /**
     * 开单数量
     */
    private BigDecimal inventoryQty;

    private BigDecimal notInventoryQty;

    private BigDecimal inInventoryQty;
    /**
     * 在途数量
     */
    private BigDecimal realNotInventoryQty;
}
