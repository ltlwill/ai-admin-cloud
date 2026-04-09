package cn.iocoder.yudao.module.erp.dal.dataobject.realtimeinventory;

import lombok.*;
import java.util.*;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 即时库存 DO
 *
 * @author 星汉管理员
 */
@TableName("erp_real_time_inventory")
@KeySequence("erp_real_time_inventory_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RealTimeInventoryDO extends BaseDO {

    /**
     * ID
     */
    @TableId
    private Integer id;
    /**
     * 物料编码
     */
    private String materialCode;
    /**
     * 物料名称
     */
    private String materialName;
    /**
     * 规格型号
     */
    private String specModel;
    /**
     * 仓库名称
     */
    private String warehouseName;
    /**
     * 批号
     */
    private String batchNo;
    /**
     * 库存主单位
     */
    private String inventoryMainUnit;
    /**
     * 库存数量
     */
    private String inventoryQuantity;
    /**
     * 库存组织
     */
    private String inventoryOrganization;

}