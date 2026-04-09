package cn.iocoder.yudao.module.erp.service.purchaseinorder;

import java.util.*;
import jakarta.validation.*;
import cn.iocoder.yudao.module.erp.controller.admin.purchaseinorder.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.purchaseinorder.PurchaseInOrderDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;

/**
 * 采购订单 Service 接口
 *
 * @author 星汉管理员
 */
public interface PurchaseInOrderService {

    /**
     * 创建采购订单
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createPurchaseInOrder(@Valid PurchaseInOrderSaveReqVO createReqVO);

    /**
     * 更新采购订单
     *
     * @param updateReqVO 更新信息
     */
    void updatePurchaseInOrder(@Valid PurchaseInOrderSaveReqVO updateReqVO);

    /**
     * 删除采购订单
     *
     * @param id 编号
     */
    void deletePurchaseInOrder(Integer id);

    /**
     * 获得采购订单
     *
     * @param id 编号
     * @return 采购订单
     */
    PurchaseInOrderDO getPurchaseInOrder(Integer id);

    /**
     * 获得采购订单分页
     *
     * @param pageReqVO 分页查询
     * @return 采购订单分页
     */
    PageResult<PurchaseInOrderDO> getPurchaseInOrderPage(PurchaseInOrderPageReqVO pageReqVO);

}