package cn.iocoder.yudao.module.system.dal.dataobject.materials;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 系统物料 DO
 *
 * @author 星汉管理员
 */
@TableName("system_materials")
@KeySequence("system_materials_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MaterialsDO extends BaseDO {

    /**
     * 主键ID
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
    private String specification;
    /**
     * 芯片路数
     */
    private Integer chipChannels;
    /**
     * 壳体类型
     */
    private String shellType;
    /**
     * 产品系列
     */
    private String productSeries;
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
     * 租户id
     */
    private Integer tenantId;

}