package cn.iocoder.yudao.module.erp.dal.dataobject.prodvacationcalendardetail;

import lombok.*;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 生产休假日历明细 DO
 *
 * @author 星汉管理员
 */
@TableName("erp_prod_vacation_calendar_detail")
@KeySequence("erp_prod_vacation_calendar_detail_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProdVacationCalendarDetailDO extends BaseDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 日历ID
     */
    private Long calendarId;
    /**
     * 休假日所属年份
     */
    private String vacationYear;
    /**
     * 休假日所属月份
     */
    private String vacationMonth;
    /**
     * 休假日(每月第几天)
     */
    private String vacationDay;
    /**
     * 休假日期
     */
    private String vacationDate;
    /**
     * 休假日时间(时分秒)
     */
    private String vacationTime;
    /**
     * 状态（0-启用，1-禁用）
     */
    private Integer status;
    /**
     * 备注
     */
    private String remark;

}