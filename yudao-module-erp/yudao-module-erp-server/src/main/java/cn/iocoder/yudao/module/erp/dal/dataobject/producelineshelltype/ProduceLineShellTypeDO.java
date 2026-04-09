package cn.iocoder.yudao.module.erp.dal.dataobject.producelineshelltype;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDelDO;
import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 产线壳体关系 DO
 *
 * @author 星汉管理员
 */
@TableName("erp_produce_line_shell_type")
@KeySequence("erp_produce_line_shell_type_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProduceLineShellTypeDO extends BaseDelDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 壳体
     */
    private String shellType;
    /**
     * 车间ID
     */
    private Long workShopId;
    /**
     * 产线ID
     */
    private Long produceLineId;
    /**
     * 产线编码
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