package cn.iocoder.yudao.module.erp.dal.dataobject.rmamanagerdetail;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * RMA退货管理明细 DO
 *
 * @author 星汉管理员
 */
@TableName("erp_rma_manager_detail")
@KeySequence("erp_rma_manager_detail_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RmaManagerDetailDO extends BaseDO {

    /**
     * id
     */
    @TableId
    private Integer id;
    /**
     * 用户id
     */
    private Integer userId;
    /**
     * 用户别名
     */
    private String userAlias;
    /**
     * 退货类型
     */
    private Integer returnType;
    /**
     * 产品类型
     */
    private Integer productType;

}