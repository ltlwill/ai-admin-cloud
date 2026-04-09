package cn.iocoder.yudao.module.erp.service.outsourcingorder;

import java.util.*;
import jakarta.validation.*;
import cn.iocoder.yudao.module.erp.controller.admin.outsourcingorder.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.outsourcingorder.OutsourcingOrderDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;

/**
 * 委外订单 Service 接口
 *
 * @author 星汉管理员
 */
public interface OutsourcingOrderService {

    /**
     * 创建委外订单
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createOutsourcingOrder(@Valid OutsourcingOrderSaveReqVO createReqVO);

    /**
     * 更新委外订单
     *
     * @param updateReqVO 更新信息
     */
    void updateOutsourcingOrder(@Valid OutsourcingOrderSaveReqVO updateReqVO);

    /**
     * 删除委外订单
     *
     * @param id 编号
     */
    void deleteOutsourcingOrder(Integer id);

    /**
     * 获得委外订单
     *
     * @param id 编号
     * @return 委外订单
     */
    OutsourcingOrderDO getOutsourcingOrder(Integer id);

    /**
     * 获得委外订单分页
     *
     * @param pageReqVO 分页查询
     * @return 委外订单分页
     */
    PageResult<OutsourcingOrderDO> getOutsourcingOrderPage(OutsourcingOrderPageReqVO pageReqVO);

}