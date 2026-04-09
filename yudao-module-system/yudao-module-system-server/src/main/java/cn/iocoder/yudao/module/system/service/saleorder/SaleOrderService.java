package cn.iocoder.yudao.module.system.service.saleorder;

import java.util.*;
import jakarta.validation.*;
import cn.iocoder.yudao.module.system.controller.admin.saleorder.vo.*;
import cn.iocoder.yudao.module.system.dal.dataobject.saleorder.SaleOrderDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;

/**
 * 销售订单主 Service 接口
 *
 * @author 星汉管理员
 */
public interface SaleOrderService {

    /**
     * 创建销售订单主
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createSaleOrder(@Valid SaleOrderSaveReqVO createReqVO);

    /**
     * 更新销售订单主
     *
     * @param updateReqVO 更新信息
     */
    void updateSaleOrder(@Valid SaleOrderSaveReqVO updateReqVO);

    /**
     * 删除销售订单主
     *
     * @param id 编号
     */
    void deleteSaleOrder(Integer id);

    /**
     * 获得销售订单主
     *
     * @param id 编号
     * @return 销售订单主
     */
    SaleOrderDO getSaleOrder(Integer id);

    /**
     * 获得销售订单主分页
     *
     * @param pageReqVO 分页查询
     * @return 销售订单主分页
     */
    PageResult<SaleOrderDO> getSaleOrderPage(SaleOrderPageReqVO pageReqVO);


    List<SaleOrderMaterialVO> qyuerySaleOrderMaterialList();

    void calculateSaleOrder(String type, List<String> serialNos);

}