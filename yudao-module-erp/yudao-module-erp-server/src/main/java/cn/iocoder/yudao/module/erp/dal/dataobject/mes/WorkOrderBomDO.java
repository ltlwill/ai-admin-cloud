package cn.iocoder.yudao.module.erp.dal.dataobject.mes;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.Date;

/**
 * @author devserver
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("wip_workorder_bom")
public class WorkOrderBomDO implements Serializable {

    private static final long serialVersionUID=1L;

    private Integer woBomId;

    private Integer orderId;

    private String orderNo;

    private Double productId;

    private String productCode;

    private Double partId;

    private String partCode;

    private Double firstPartId;

    private String firstPartCode;

    private Double parentPartId;

    private String parentPartCode;

    private Double unitQty;

    private String unitCode;

    private String createUser;

    private LocalDateTime createTime;

    private String modifyUser;

    private LocalDateTime modifyTime;

    private String finteridFentryid;

    private String fbillNo;


}

