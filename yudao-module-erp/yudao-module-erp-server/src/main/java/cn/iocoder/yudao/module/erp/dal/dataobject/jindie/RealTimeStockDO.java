package cn.iocoder.yudao.module.erp.dal.dataobject.jindie;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.math.BigDecimal;

@TableName("t_real_time_stock")
@KeySequence("t_real_time_stock_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RealTimeStockDO extends BaseDO {

    @TableId
    private Long id;
    /**
     * 物料编码
     */
    private String materialCode;
    /**
     * 库存数量
     */
    private BigDecimal inventoryQty;
}
