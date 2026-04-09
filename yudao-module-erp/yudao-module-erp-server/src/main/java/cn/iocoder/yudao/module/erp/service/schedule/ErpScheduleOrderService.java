package cn.iocoder.yudao.module.erp.service.schedule;

import java.util.*;

import cn.iocoder.yudao.module.erp.controller.admin.productionplanorder.vo.ProductionPlanOrderPruductVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.ageingtime.AgeingTimeDO;
import cn.iocoder.yudao.module.erp.dal.dataobject.produceline.ProduceLineDO;
import cn.iocoder.yudao.module.erp.dal.dataobject.productionavailableproduct.ProductionAvailableProductDO;
import jakarta.validation.*;
import cn.iocoder.yudao.module.erp.controller.admin.schedule.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.schedule.ErpScheduleOrderDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;

/**
 * ERP排产计划 Service 接口
 *
 * @author 星汉管理员
 */
public interface ErpScheduleOrderService {

    /**
     * 创建ERP排产计划
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createScheduleOrder(@Valid ErpScheduleOrderSaveReqVO createReqVO);

    /**
     * 批量创建ERP排产计划
     *
     * @param scheduleOrderDO 创建信息
     * @return 编号
     */
    Boolean insertBatchScheduleOrder( List<ErpScheduleOrderDO> scheduleOrderDO);

    /**
     * 更新ERP排产计划
     *
     * @param updateReqVO 更新信息
     */
    void updateScheduleOrder(@Valid ErpScheduleOrderSaveReqVO updateReqVO);

    /**
     * 删除ERP排产计划
     *
     * @param id 编号
     */
    void deleteScheduleOrder(Integer id);

    /**
     * 获得ERP排产计划
     *
     * @param id 编号
     * @return ERP排产计划
     */
    ErpScheduleOrderDO getScheduleOrder(Integer id);

    /**
     * 获得ERP排产计划分页
     *
     * @param pageReqVO 分页查询
     * @return ERP排产计划分页
     */
    PageResult<ErpScheduleOrderDO> getScheduleOrderPage(ErpScheduleOrderPageReqVO pageReqVO);

    /**
     * 获得ERP排产计划列表（不分页）
     * @param reqVO
     * @return
     */
    List<ErpScheduleOrderDO> getScheduleOrderList(ErpScheduleOrderPageReqVO reqVO);

    /**
     * 排产
     * @param saleOrderMaterialVOs
     * @return
     */
    List<ErpScheduleOrderDO> doSchedulingPd(List<ProductionPlanOrderPruductVO> saleOrderMaterialVOs);


     /**
      * @description: 排产
      * @param:
      * @return:
      * @author xiehuigang
      * @date: 2025/7/3 20:42
      */
    List<ErpScheduleOrderDO> doScheduling(List<ProduceLineDO> produceLineDOList, List<ProductionAvailableProductDO> productionAvailableProductDOList, List<ProductionPlanOrderPruductVO> saleOrderMaterialVOs,List<AgeingTimeDO> ageingTimeDOList);

    /**
      * @description: 重新排产
      * @param:
      * @return:
      * @author xiehuigang
      * @date: 2025/7/3 20:33
      */
    List<ErpScheduleOrderDO> reschedule( List<ErpScheduleOrderDO> newScheduleOrders);

    /**
     * 通过批量计划编号查询排产计划
     * @param planNos
     * @return
     */
    List<ErpScheduleOrderDO> selectByPlanNoList(List<String> planNos);
}