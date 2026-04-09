package cn.iocoder.yudao.module.erp.dal.dataobject.product;

import lombok.*;

import java.math.BigDecimal;

import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * ERP 产品 DO
 *
 * @author 星汉管理员
 */
@TableName("erp_product")
@KeySequence("erp_product_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ErpProductDO extends BaseDO {

    /**
     * 产品编号
     */
    @TableId
    private Long id;
    /**
     * 物料名称
     */
    private String name;
    /**
     * 产品条码
     */
    private String barCode;
    /**
     * 产品分类编号
     */
    private Long categoryId;
    /**
     * 单位编号
     */
    private Long unitId;
    /**
     * 产品状态
     */
    private Integer status;
    /**
     * 规格型号
     */
    private String standard;
    /**
     * 产品备注
     */
    private String remark;
    /**
     * 保质期天数
     */
    private Integer expiryDay;
    /**
     * 基础重量（kg）
     */
    private BigDecimal weight;
    /**
     * 采购价格，单位：元
     */
    private BigDecimal purchasePrice;
    /**
     * 销售价格，单位：元
     */
    private BigDecimal salePrice;
    /**
     * 最低价格，单位：元
     */
    private BigDecimal minPrice;
    /**
     * 物料编码
     */
    private String materialCode;
    /**
     * 芯片路数
     */
    private Integer chipChannels;
    /**
     * 壳体类型
     */
    private String shellType;
    /**
     * 车间
     */
    private String workshop;
    /**
     * 芯片类型
     */
    private String chipType;
    /**
     * 系列
     */
    private String series;
    /**
     * 产品系列
     */
    private String productSeries;

    private String materialName; // 物料名称
    private String materialVersion; // 物料版本
    private String specModel; // 规格型号
    private String dataStatus; // 数据状态
    private String disableStatus; // 禁用状态
    private String materialProps; // 物料属性
    private String unit; // 基本单位
    private String used; // 是否使用
    private String synced; // 是否已同步
    private String groupId; // 分组ID
    private String groupName; // 分组名称
    private String parentGroupId; // 父分组ID
    private String parentGroupName; // 父分组名称
    private BigDecimal minStock; // 最小库存
    private BigDecimal maxStock; // 最大库存
    private BigDecimal safetyStock; // 安全库存
    private String productLine; // 产线

    public static class DisableStatus{
        public static final String DISABLED = "是";
        public static final String ENABLE = "否";
    }

}