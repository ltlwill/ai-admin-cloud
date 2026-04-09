package cn.iocoder.yudao.module.erp.service.purchaseinorder;

import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import cn.iocoder.yudao.module.erp.controller.admin.purchaseinorder.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.purchaseinorder.PurchaseInOrderDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.erp.dal.mysql.purchaseinorder.PurchaseInOrderMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.erp.enums.ErrorCodeConstants.*;

/**
 * 采购订单 Service 实现类
 *
 * @author 星汉管理员
 */
@Service
@Validated
public class PurchaseInOrderServiceImpl implements PurchaseInOrderService {

    @Resource
    private PurchaseInOrderMapper purchaseInOrderMapper;

    @Override
    public Integer createPurchaseInOrder(PurchaseInOrderSaveReqVO createReqVO) {
        // 插入
        PurchaseInOrderDO purchaseInOrder = BeanUtils.toBean(createReqVO, PurchaseInOrderDO.class);
        purchaseInOrderMapper.insert(purchaseInOrder);
        // 返回
        return purchaseInOrder.getId();
    }

    @Override
    public void updatePurchaseInOrder(PurchaseInOrderSaveReqVO updateReqVO) {
        // 校验存在
        validatePurchaseInOrderExists(updateReqVO.getId());
        // 更新
        PurchaseInOrderDO updateObj = BeanUtils.toBean(updateReqVO, PurchaseInOrderDO.class);
        purchaseInOrderMapper.updateById(updateObj);
    }

    @Override
    public void deletePurchaseInOrder(Integer id) {
        // 校验存在
        validatePurchaseInOrderExists(id);
        // 删除
        purchaseInOrderMapper.deleteById(id);
    }

    private void validatePurchaseInOrderExists(Integer id) {
        if (purchaseInOrderMapper.selectById(id) == null) {
            throw exception(PURCHASE_IN_ORDER_NOT_EXISTS);
        }
    }

    @Override
    public PurchaseInOrderDO getPurchaseInOrder(Integer id) {
        return purchaseInOrderMapper.selectById(id);
    }

    @Override
    public PageResult<PurchaseInOrderDO> getPurchaseInOrderPage(PurchaseInOrderPageReqVO pageReqVO) {
        return purchaseInOrderMapper.selectPage(pageReqVO);
    }

}