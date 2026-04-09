package cn.iocoder.yudao.module.erp.controller.admin.schedule.vo;


import cn.iocoder.yudao.module.erp.controller.admin.productionplanorder.vo.ProductionPlanOrderPruductVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.schedule.ErpScheduleOrderDO;
import lombok.Builder;
import lombok.Data;

import java.util.List;

/**
 * @author xiehuigang
 * @description: TODO
 * @date 2025/7/14 19:57
 */
@Builder
@Data
public class SchedulePlanOrderRespVO {


    List<ErpScheduleOrderDO> newScheduleOrders;

    List<ProductionPlanOrderPruductVO> saleOrderMaterialVOs;
}
