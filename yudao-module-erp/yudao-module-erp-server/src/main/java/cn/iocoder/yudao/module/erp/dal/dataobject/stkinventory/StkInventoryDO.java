package cn.iocoder.yudao.module.erp.dal.dataobject.stkinventory;

import lombok.*;

import java.time.LocalDateTime;

import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 即时库存 DO
 *
 * @author 星汉管理员
 */
@TableName("t_stk_inventory")
@KeySequence("t_stk_inventory_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StkInventoryDO extends BaseDO {

    /**
     * 主键ID
     */
    @TableId(type = IdType.INPUT)
    private String fid;
    /**
     * 库存组织
     */
    private Integer fstockorgid;
    /**
     * 保管者类型
     */
    private String fkeepertypeid;
    /**
     * 保管者编码
     */
    private Integer fkeeperid;
    /**
     * 货主类型
     */
    private String fownertypeid;
    /**
     * 货主编码
     */
    private Integer fownerid;
    /**
     * 仓库编码
     */
    private Integer fstockid;
    /**
     * 仓位
     */
    private Integer fstocklocid;
    /**
     * 辅助属性
     */
    private Integer fauxpropid;
    /**
     * 库存状态
     */
    private Integer fstockstatusid;
    /**
     * 批号
     */
    private Integer flot;
    /**
     * BOM版本
     */
    private Integer fbomid;
    /**
     * 计划跟踪号
     */
    private String fmtono;
    /**
     * 项目编号
     */
    private String fprojectno;
    /**
     * 生产日期
     */
    private LocalDateTime fproducedate;
    /**
     * 有效期至
     */
    private LocalDateTime fexpirydate;
    /**
     * 基本单位
     */
    private Integer fbaseunitid;
    /**
     * 库存量(基本单位)
     */
    private Double fbaseqty;
    /**
     * 预留量(基本单位)
     */
    private Double fbaselockqty;
    /**
     * 库存量(库存辅单位)
     */
    private Double fsecqty;
    /**
     * 预留量(辅单位)
     */
    private Double fseclockqty;
    /**
     * 库存主单位
     */
    private Integer fstockunitid;
    /**
     * 物料编码
     */
    private Integer fmaterialid;
    /**
     * 库存量(主单位)
     */
    private Double fqty;
    /**
     * 预留量(主单位)
     */
    private Double flockqty;
    /**
     * 库存辅单位
     */
    private Integer fsecunitid;
    /**
     * 待分配
     */
    private String fobjecttypeid;
    /**
     * 可用量(基本单位)
     */
    private Double fbaseavbqty;
    /**
     * 可用量(主单位)
     */
    private Double favbqty;
    /**
     * 可用量(库存辅单位)
     */
    private Double fsecavbqty;
    /**
     * 最后更新日期
     */
    private LocalDateTime fupdatetime;
    /**
     * 待分配
     */
    private String fcombineid;
    /**
     * 有效的
     */
    private String fiseffectived;
    /**
     * 最后修改日期
     */
    private LocalDateTime flastmodify;

}