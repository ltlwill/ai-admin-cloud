package cn.iocoder.yudao.module.erp.dal.dataobject.rmacustomerinfo;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * RMA客户信息 DO
 *
 * @author 星汉管理员
 */
@TableName("erp_rma_customer_info")
@KeySequence("erp_rma_customer_info_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RmaCustomerInfoDO extends BaseDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 客户编码
     */
    private String code;
    /**
     * 客户名称
     */
    private String name;
    /**
     * 客户账号
     */
    private String account;
    /**
     * 客户密码
     */
    private String password;
    /**
     * 销售负责人ID
     */
    private String salerId;
    /**
     * 销售负责人名称
     */
    private String salerName;
    /**
     * 状态（0-启用，1-禁用）
     */
    private Integer status;
    /**
     * 备注
     */
    private String remark;

}