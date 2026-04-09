package cn.iocoder.yudao.module.erp.dal.dataobject.productionavailableproduct;

import lombok.*;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 生产线可生产产品 DO
 *
 * @author 星汉管理员
 */
@TableName("erp_production_available_product")
@KeySequence("erp_production_available_product_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductionAvailableProductDO extends BaseDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 物料编码
     */
    private String materialCode;
    /**
     * 产品型号
     */
    private String modelName;
    /**
     * 车间ID
     */
    private Long shopFloorId;
    /**
     * 产线ID
     */
    private Long produceLineId;
    /**
     * 产线编号
     */
    private String produceLineCode;
    /**
     * 状态（0-启用，1-禁用）
     */
    private Integer status;
    /**
     * 备注
     */
    private String remark;

}