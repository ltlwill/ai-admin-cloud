package cn.iocoder.yudao.module.erp.dal.dataobject.rmano;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * RMA客退申请编号 DO
 *
 * @author 星汉管理员
 */
@TableName("erp_rma_no")
@KeySequence("erp_rma_no_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RmaNoDO extends BaseDO {

    /**
     * 主键
     */
    @TableId
    private Integer id;

    /**
     * 日期
     */
    private Integer day;
    /**
     * 序号
     */
    private Integer no;
    /**
     * 完整序号
     */
    private String fullNo;
    /**
     * 状态（0-启用，1-禁用）
     */
    private Integer status;
    /**
     * 备注
     */
    private String remark;

}