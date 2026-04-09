package cn.iocoder.yudao.module.erp.dal.dataobject.shopfloor;

import lombok.*;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 车间管理 DO
 *
 * @author 星汉管理员
 */
@TableName("erp_shop_floor")
@KeySequence("erp_shop_floor_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ShopFloorDO extends BaseDO {

    /**
     * 车间编号（主键,起始值1000）
     */
    @TableId
    private Long id;
    /**
     * 车间名称
     */
    private String name;
    /**
     * 状态（1-启用，0-禁用）
     */
    private Integer status;
    /**
     * 备注
     */
    private String remark;

}