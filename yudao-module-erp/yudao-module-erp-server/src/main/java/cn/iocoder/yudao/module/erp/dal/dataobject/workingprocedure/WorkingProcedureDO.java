package cn.iocoder.yudao.module.erp.dal.dataobject.workingprocedure;

import lombok.*;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 工序管理 DO
 *
 * @author 星汉管理员
 */
@TableName("erp_working_procedure")
@KeySequence("erp_working_procedure_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class WorkingProcedureDO extends BaseDO {

    /**
     * 工序编号（主键，起始值1000）
     */
    @TableId
    private Long id;
    /**
     * 工序名称
     */
    private String name;
    /**
     * 状态（0-启用，1-禁用）
     */
    private Integer status;
    /**
     * 备注
     */
    private String remark;

}