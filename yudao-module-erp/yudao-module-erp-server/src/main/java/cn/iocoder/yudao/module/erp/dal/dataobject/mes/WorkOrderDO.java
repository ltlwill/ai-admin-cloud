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
import java.util.Date;

/**
 * @author devserver
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("wip_workorder")
@Accessors(chain = true)
public class WorkOrderDO implements Serializable {
    private static final long serialVersionUID=1L;

    @TableId("order_id")
    private Integer orderId;

    private String orderNo;

    private Integer masterOrderId;

    private String masterOrderCode;

    private String orderType;

    private Integer parentId;

    private Integer orderSeq;

    private Integer workCenterSeq;

    private Integer workCenterId;

    private String remarks;

    private String orderState;

    private Integer lastStatusId;

    private Integer productId;

    private String productCode;

    private String bomVersion;

    private BigDecimal unitQty;

    private String orderLotCode;

    private Integer orderLotSeq;

    private Integer planQty;

    private Timestamp planStartDate;

    private Timestamp planEndDate;

    private Integer routeId;

    private String routeCode;

    private String attributes;

    private String createUser;

    private Timestamp createTime;

    private String modifyUser;

    private Timestamp modifyTime;

    @TableField("pebom_version")
    private String pEBomVersion;

    private Integer soId;

    @TableField("sodtl_id")
    private Integer soDtlId;

    private String so;

    private Integer cskdOqcStatus;

    private Integer oqcOrderId;

    private Integer pkgRuleId;

    private Integer workshopId;

    @TableField("workline_id")
    private Integer workLineId;

    private Integer factoryId;

    private Integer cartonStdCap;

    private BigDecimal isIntegrationTest;

    private String barcodeRule;

    private String saleCode;

    private Integer erpOrderId;

    private String barcodeParseMode;

    private String po;

    private String pqeCheckStatus;

    private String oqcCheckStatus;

    private String sampleCheckStatus;

    private Date releaseTime;

    private String factoryCode;

    private String workCenter;

    private String rcardPrefix;

    private String workOrderType;

    private String workProductCode;

    private String workProductName;

    private String specificationsModels;

    private String workUnit;

    private String customerSaleCode;

    private String customerBatchNumber;
}
