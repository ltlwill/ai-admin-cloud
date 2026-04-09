package cn.iocoder.yudao.module.erp.dal.dataobject.tcas;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;


@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ErpWipRcardProfileDO extends BaseDO {
    /**
     * 序列号
     */
    private String rcardNo;
    /**
     * 工单单号
     */
    protected String orderNo;
}
