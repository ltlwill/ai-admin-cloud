package cn.iocoder.yudao.module.erp.dal.dataobject.prodvacationcalendar;

import lombok.*;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 生产休假日历 DO
 *
 * @author 星汉管理员
 */
@TableName("erp_prod_vacation_calendar")
@KeySequence("erp_prod_vacation_calendar_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProdVacationCalendarDO extends BaseDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 车间ID
     */
    private Long shopFloorId;
    /**
     * 产线ID
     */
    private Long produceLineId;
    /**
     * 年份
     */
    private String year;
    /**
     * 工作日信息
     */
    private String workDateInfo;
    /**
     * 状态（0-启用，1-禁用）
     */
    private Integer status;
    /**
     * 备注
     */
    private String remark;

}