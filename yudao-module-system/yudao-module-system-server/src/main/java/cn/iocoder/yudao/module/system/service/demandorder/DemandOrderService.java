package cn.iocoder.yudao.module.system.service.demandorder;

import java.util.*;
import jakarta.validation.*;
import cn.iocoder.yudao.module.system.controller.admin.demandorder.vo.*;
import cn.iocoder.yudao.module.system.dal.dataobject.demandorder.DemandOrderDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;

/**
 * 需求订单 Service 接口
 *
 * @author 星汉管理员
 */
public interface DemandOrderService {

    /**
     * 创建需求订单
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createDemandOrder(@Valid DemandOrderSaveReqVO createReqVO);

    /**
     * 更新需求订单
     *
     * @param updateReqVO 更新信息
     */
    void updateDemandOrder(@Valid DemandOrderSaveReqVO updateReqVO);

    /**
     * 删除需求订单
     *
     * @param id 编号
     */
    void deleteDemandOrder(Long id);

    /**
     * 获得需求订单
     *
     * @param id 编号
     * @return 需求订单
     */
    DemandOrderDO getDemandOrder(Long id);

    /**
     * 获得需求订单分页
     *
     * @param pageReqVO 分页查询
     * @return 需求订单分页
     */
    PageResult<DemandOrderDO> getDemandOrderPage(DemandOrderPageReqVO pageReqVO);

}