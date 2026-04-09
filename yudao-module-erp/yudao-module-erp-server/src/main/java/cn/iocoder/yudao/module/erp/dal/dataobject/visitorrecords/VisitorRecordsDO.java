package cn.iocoder.yudao.module.erp.dal.dataobject.visitorrecords;

import lombok.*;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 访客登记 DO
 *
 * @author 星汉管理员
 */
@TableName("erp_visitor_records")
@KeySequence("erp_visitor_records_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class VisitorRecordsDO extends BaseDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 姓名
     */
    private String visitorName;
    /**
     * 电话
     */
    private String visitorPhone;
    /**
     * 身份证号码
     */
    private String visitorIdCard;
    /**
     * 单位
     */
    private String visitorUnit;
    /**
     * 访客人数
     */
    private String visitorQty;
    /**
     * 来访事由
     */
    private String visitReason;
    /**
     * 接待人
     */
    private String receiver;
    /**
     * 登记编号
     */
    private String registrationNo;
    /**
     * 登记时间
     */
    private String registrationTime;
    /**
     * 状态（0-启用，1-禁用）
     */
    private Integer status;
    /**
     * 备注
     */
    private String remark;

}