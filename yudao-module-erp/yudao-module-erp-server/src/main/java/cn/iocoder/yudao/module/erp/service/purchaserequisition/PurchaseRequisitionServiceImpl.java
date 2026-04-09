package cn.iocoder.yudao.module.erp.service.purchaserequisition;

import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import cn.iocoder.yudao.module.erp.controller.admin.purchaserequisition.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.purchaserequisition.PurchaseRequisitionDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.erp.dal.mysql.purchaserequisition.PurchaseRequisitionMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.erp.enums.ErrorCodeConstants.*;

/**
 * 采购申请单 Service 实现类
 *
 * @author 星汉管理员
 */
@Service
@Validated
public class PurchaseRequisitionServiceImpl implements PurchaseRequisitionService {

    @Resource
    private PurchaseRequisitionMapper purchaseRequisitionMapper;

    @Override
    public Integer createPurchaseRequisition(PurchaseRequisitionSaveReqVO createReqVO) {
        // 插入
        PurchaseRequisitionDO purchaseRequisition = BeanUtils.toBean(createReqVO, PurchaseRequisitionDO.class);
        purchaseRequisitionMapper.insert(purchaseRequisition);
        // 返回
        return purchaseRequisition.getId();
    }

    @Override
    public void updatePurchaseRequisition(PurchaseRequisitionSaveReqVO updateReqVO) {
        // 校验存在
        validatePurchaseRequisitionExists(updateReqVO.getId());
        // 更新
        PurchaseRequisitionDO updateObj = BeanUtils.toBean(updateReqVO, PurchaseRequisitionDO.class);
        purchaseRequisitionMapper.updateById(updateObj);
    }

    @Override
    public void deletePurchaseRequisition(Integer id) {
        // 校验存在
        validatePurchaseRequisitionExists(id);
        // 删除
        purchaseRequisitionMapper.deleteById(id);
    }

    private void validatePurchaseRequisitionExists(Integer id) {
        if (purchaseRequisitionMapper.selectById(id) == null) {
            throw exception(PURCHASE_REQUISITION_NOT_EXISTS);
        }
    }

    @Override
    public PurchaseRequisitionDO getPurchaseRequisition(Integer id) {
        return purchaseRequisitionMapper.selectById(id);
    }

    @Override
    public PageResult<PurchaseRequisitionDO> getPurchaseRequisitionPage(PurchaseRequisitionPageReqVO pageReqVO) {
        return purchaseRequisitionMapper.selectPage(pageReqVO);
    }

}