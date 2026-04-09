package cn.iocoder.yudao.module.erp.service.productionplanorder;

import java.util.*;

import cn.iocoder.yudao.module.erp.controller.admin.schedule.vo.SchedulePlanOrderRespVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.productionplanorderschedule.ProductionPlanOrderScheduleDO;
import jakarta.validation.*;
import cn.iocoder.yudao.module.erp.controller.admin.productionplanorder.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.productionplanorder.ProductionPlanOrderDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;

/**
 * 销售订单主 Service 接口
 *
 * @author 星汉管理员
 */
public interface ProductionPlanOrderService {

    /**
     * 创建销售订单主
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createProductionPlanOrder(@Valid ProductionPlanOrderSaveReqVO createReqVO);

     /**
      * @description: 插入或更新生产计划单
      * @param:
      * @return:
      * @author xiehuigang
      * @date: 2025/7/21 10:59
      */
    void insertOrUpdateProductionPlanOrder(CrmProductionPlanOrderRespVO crmProductionPlanOrderRespVO);
    /**
     * 更新销售订单主
     *
     * @param updateReqVO 更新信息
     */
    void updateProductionPlanOrder(@Valid ProductionPlanOrderSaveReqVO updateReqVO);

    void updateShPlanOrder( ProductionPlanOrderUpdateReqVO updateReqVO);

    /**
     * 更新销售订单详情
     *
     * @param updateReqVO 更新信息
     */
    void updateProductionPlanOrderWithScheduleDetail(@Valid ProductionPlanOrderPartUpdateReqVO updateReqVO);

    /**
     * 部分更新销售订单主
     *
     * @param updateReqVO 更新信息
     */
    void partUpdateProductionPlanOrder(@Valid ProductionPlanOrderPartUpdateReqVO updateReqVO);

    /**
     * 删除销售订单主
     *
     * @param id 编号
     */
    void deleteProductionPlanOrder(Long id);

    /**
     * 获得销售订单主
     *
     * @param id 编号
     * @return 销售订单主
     */
    ProductionPlanOrderDO getProductionPlanOrder(Long id);

    /**
     * 获得销售订单主详情
     * @param id
     * @return
     */
    ProductionPlanOrderRespVO getProductionPlanOrderDetails(Long id);

    /**
     * 获得销售订单主分页
     *
     * @param pageReqVO 分页查询
     * @return 销售订单主分页
     */
    PageResult<ProductionPlanOrderDO> getProductionPlanOrderPage(ProductionPlanOrderPageReqVO pageReqVO);

    /**
     * 获取销售订单主分页2
     * @param pageReqVO 分页查询
     * @return销售订单主分页
     */
    PageResult<ProductionPlanOrderRespVO> getProductionPlanOrderPage2(ProductionPlanOrderPageReqVO pageReqVO);

    /**
     * 获取销售订单主分页-自定义
     * @param pageReqVO 分页查询
     * @return销售订单主分页
     */
    PageResult<ProductionPlanOrderRespVO> getProductionPlanOrderPageByCustom(ProductionPlanOrderPageReqVO pageReqVO);

     /**
      * @description: 查询生产计划单产品列表
      * @param:
      * @return:
      * @author xiehuigang
      * @date: 2025/6/19 16:04
      */
    List<ProductionPlanOrderPruductVO> qyProductionPlanOrderPruductList(List<Integer> ids);

    /**
     * 获取需求计算排产的销售计划单
     *
     * @return 销售订单主进度
     */
    List<ProductionPlanOrderScheduleCalcVO> getScheduleCalcProductionPlanOrderList();

    /**
     *
     */
    void scheduleProductionPlanOrder();

    /**
     * 排产生产计划单
     *
     * @param type 排产类型, 0-部分排产 ,1-全部排产
     * @param param 系统唯一编号集合(当type=1时为空)
     */
    List<ProductionPlanOrderScheduleDO>  schedulePlanOrder(int type, ProductionPlanOrderScheduleParam param);



     /**
      * @description: 批量更新排产状态
      * @param:
      * @return:
      * @author xiehuigang
      * @date: 2025/7/2 16:00
      */
    void updateBatchOrderStatus(List<Long> idList, int status);

     /**
      * @description: 更新排产状态
      * @param:
      * @return:
      * @author xiehuigang
      * @date: 2025/11/24 16:22
      */
    void updateBatchScheduledOrderStatus();

    /**
     * @description: 查询排产
     * @param:
     * @return:
     * @author xiehuigang
     * @date: 2025/7/2 16:05
     */
    SchedulePlanOrderRespVO getSchedulePlanOrderResp(List<Integer> ids);

     /**
      * @description: 取消排产
      * @param:
      * @return:
      * @author xiehuigang
      * @date: 2025/7/8 16:27
      */
    void cancelSchedulePlanOrder(List<Long> ids);

    /**
     * @description: 获取CRM生产计划单
     * @param:
     * @return:
     * @author xiehuigang
     * @date: 2025/7/8 16:27
     */
    List<CrmProductionPlanOrderRespVO> getCrmProductionPlan(String startdate);

     /**
      * @description: 同步CRM生产计划单
      * @param:
      * @return:
      * @author xiehuigang
      * @date: 2025/7/21 11:26
      */
    boolean synCrmProductionPlanOrder(String startdate);


     /**
      * @description: 根据物料编码查询库存在制数量
      * @param:
      * @return:
      * @author xiehuigang
      * @date: 2025/11/19 20:24
      */
    public List<MaterialOrderStockVO> listMaterialOrderStockByCodes(Set<String> materialCodes);

     /**
      * @description: 获得生产计划汇总分页
      * @param:
      * @return:
      * @author xiehuigang
      * @date: 2025/11/21 15:26
      */
    PageResult<ProductionPlanOrderRespVO> getProductionPlanOrderSummaryPage(@Valid ProductionPlanOrderPageReqVO pageReqVO);

    /**
     * 修改壳体
     * @param id
     * @param shellType
     * @return
     */
    ProductionPlanOrderRespVO editShellType(Long id, Long produceLineId, String shellType);
}