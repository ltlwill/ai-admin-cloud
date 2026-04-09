package cn.iocoder.yudao.module.erp.service.productionorder;

import java.util.*;
import jakarta.validation.*;
import cn.iocoder.yudao.module.erp.controller.admin.productionorder.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.productionorder.ProductionOrderDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;

/**
 * 生产列 Service 接口
 *
 * @author 星汉管理员
 */
public interface ProductionOrderService {

    /**
     * 创建生产列
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createProductionOrder(@Valid ProductionOrderSaveReqVO createReqVO);

    /**
     * 更新生产列
     *
     * @param updateReqVO 更新信息
     */
    void updateProductionOrder(@Valid ProductionOrderSaveReqVO updateReqVO);

    /**
     * 删除生产列
     *
     * @param id 编号
     */
    void deleteProductionOrder(Integer id);

    /**
     * 获得生产列
     *
     * @param id 编号
     * @return 生产列
     */
    ProductionOrderDO getProductionOrder(Integer id);

    /**
     * 获得生产列分页
     *
     * @param pageReqVO 分页查询
     * @return 生产列分页
     */
    PageResult<ProductionOrderDO> getProductionOrderPage(ProductionOrderPageReqVO pageReqVO);

}