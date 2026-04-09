package cn.iocoder.yudao.module.erp.dal.dataobject.mes;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Date;

import lombok.*;
import lombok.experimental.Accessors;

/**
 *
 * @TableName package_batch
 */
@TableName(value ="package_batch")
@Getter
@Setter
@Data
@EqualsAndHashCode(callSuper = false)
//@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class PackageBatch  {
    /**
     *
     */
    @TableId
    private Integer id;

    /**
     * 序列号
     */
    @TableField(value = "serialNo")
    private String serialNo;

    /**
     * 工单号
     */
    @TableField(value = "orderNo")
    private String orderNo;

    /**
     * 入库批次号
     */
    @TableField(value = "batchNo")
    private String batchNo;

    /**
     * 规格型号
     */
    @TableField(value = "materialModel")
    private String materialModel;

    /**
     * 产品编码
     */
    @TableField(value = "productCode")
    private String productCode;

    /**
     * 入库位置
     */
    @TableField(value = "station")
    private String station;

    /**
     * 状态
     */
    @TableField(value = "stated")
    private String stated;

    /**
     * 客户代码
     */
    @TableField(value = "customerCode")
    private String customerCode;

    /**
     * 创建时间
     */
    @TableField(value = "createTime")
    private LocalDateTime createTime;

    /**
     * 修改时间
     */
    @TableField(value = "modifyTime")
    private LocalDateTime modifyTime;

    /*@TableField(exist = false)
    private static final long serialVersionUID = 1L;*/
}
