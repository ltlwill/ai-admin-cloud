package cn.iocoder.yudao.module.erp.service.productionplanorderschedule;

import java.util.*;

import cn.iocoder.yudao.module.erp.dal.dataobject.schedule.ErpScheduleOrderDO;
import jakarta.validation.*;
import cn.iocoder.yudao.module.erp.controller.admin.productionplanorderschedule.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.productionplanorderschedule.ProductionPlanOrderScheduleDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;

/**
 * 生产计划单排产 Service 接口
 *
 * @author 星汉管理员
 */
public interface ProductionPlanOrderScheduleService {

    /**
     * 创建生产计划单排产
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createProductionPlanOrderSchedule(@Valid ProductionPlanOrderScheduleSaveReqVO createReqVO);


    Boolean insertBatchProductionPlanOrderSchedule( List<ProductionPlanOrderScheduleDO> scheduleDO);

    /**
     * 更新生产计划单排产
     *
     * @param updateReqVO 更新信息
     */
    void updateProductionPlanOrderSchedule(@Valid ProductionPlanOrderScheduleSaveReqVO updateReqVO);

    /**
     * 删除生产计划单排产
     *
     * @param id 编号
     */
    void deleteProductionPlanOrderSchedule(Long id);

    /**
     * 获得生产计划单排产
     *
     * @param id 编号
     * @return 生产计划单排产
     */
    ProductionPlanOrderScheduleDO getProductionPlanOrderSchedule(Long id);

    /**
     * 获得生产计划单排产分页
     *
     * @param pageReqVO 分页查询
     * @return 生产计划单排产分页
     */
    PageResult<ProductionPlanOrderScheduleDO> getProductionPlanOrderSchedulePage(ProductionPlanOrderSchedulePageReqVO pageReqVO);

    /**
     * 获得生产计划单排产分页
     * @param pageReqVO
     * @return
     */
    PageResult<ProductionPlanOrderScheduleRespVO> getProductionPlanOrderSchedulePageByCustom(ProductionPlanOrderSchedulePageReqVO pageReqVO);

    void deletePlanOrderSchedule();

     /**
      * @description: 更新生产计划单排产已生产
      * @param:
      * @return:
      * @author xiehuigang
      * @date: 2025/10/14 20:35
      */
    int updateProducePlanOrderSchedule();

     /**
      * @description:  根据排产单号查询排产明细
      * @param:
      * @return:
      * @author xiehuigang
      * @date: 2025/10/20 15:15
      */
    List<ProductionPlanOrderScheduleDailyRespVO> dailySummary(@Valid ProductionPlanOrderScheduleDailyReqVO reqVO);
}