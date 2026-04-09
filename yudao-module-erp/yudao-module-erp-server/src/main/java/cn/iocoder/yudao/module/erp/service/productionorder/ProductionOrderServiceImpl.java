package cn.iocoder.yudao.module.erp.service.productionorder;

import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import cn.iocoder.yudao.module.erp.controller.admin.productionorder.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.productionorder.ProductionOrderDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.erp.dal.mysql.productionorder.ProductionOrderMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.erp.enums.ErrorCodeConstants.*;

/**
 * 生产列 Service 实现类
 *
 * @author 星汉管理员
 */
@Service
@Validated
public class ProductionOrderServiceImpl implements ProductionOrderService {

    @Resource
    private ProductionOrderMapper productionOrderMapper;

    @Override
    public Integer createProductionOrder(ProductionOrderSaveReqVO createReqVO) {
        // 插入
        ProductionOrderDO productionOrder = BeanUtils.toBean(createReqVO, ProductionOrderDO.class);
        productionOrderMapper.insert(productionOrder);
        // 返回
        return productionOrder.getId();
    }

    @Override
    public void updateProductionOrder(ProductionOrderSaveReqVO updateReqVO) {
        // 校验存在
        validateProductionOrderExists(updateReqVO.getId());
        // 更新
        ProductionOrderDO updateObj = BeanUtils.toBean(updateReqVO, ProductionOrderDO.class);
        productionOrderMapper.updateById(updateObj);
    }

    @Override
    public void deleteProductionOrder(Integer id) {
        // 校验存在
        validateProductionOrderExists(id);
        // 删除
        productionOrderMapper.deleteById(id);
    }

    private void validateProductionOrderExists(Integer id) {
        if (productionOrderMapper.selectById(id) == null) {
            throw exception(PRODUCTION_ORDER_NOT_EXISTS);
        }
    }

    @Override
    public ProductionOrderDO getProductionOrder(Integer id) {
        return productionOrderMapper.selectById(id);
    }

    @Override
    public PageResult<ProductionOrderDO> getProductionOrderPage(ProductionOrderPageReqVO pageReqVO) {
        return productionOrderMapper.selectPage(pageReqVO);
    }

}