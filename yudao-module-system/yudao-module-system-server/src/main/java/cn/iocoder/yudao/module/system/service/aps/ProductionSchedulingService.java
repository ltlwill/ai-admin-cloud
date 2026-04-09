package cn.iocoder.yudao.module.system.service.aps;

import cn.iocoder.yudao.module.system.api.aps.dto.SchedulePlanDTO;
import cn.iocoder.yudao.module.system.controller.admin.aps.vo.ProductionVO;
import cn.iocoder.yudao.module.system.controller.admin.saleorder.vo.SaleOrderMaterialVO;

import java.util.List;

/**
 *  排产服务
 * @author lenovo
 */
public interface ProductionSchedulingService {



       /**
        * @description: 排产计划
        * @param:
        * @return:
        * @author xiehuigang
        * @date: 2025/5/23 11:23
        */
    List<ProductionVO> scheduleProduction(List<SchedulePlanDTO> schedules);


    /**
     * @description: 排产计划
     * @param:
     * @return:
     * @author xiehuigang
     * @date: 2025/5/28 15:49
     */
    List<ProductionVO> scheduleProduction2(List<SaleOrderMaterialVO> saleOrderMaterialVOs);
}
