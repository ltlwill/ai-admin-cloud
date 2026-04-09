package cn.iocoder.yudao.module.erp.service.outsourcingorder;

import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import cn.iocoder.yudao.module.erp.controller.admin.outsourcingorder.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.outsourcingorder.OutsourcingOrderDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.erp.dal.mysql.outsourcingorder.OutsourcingOrderMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.erp.enums.ErrorCodeConstants.*;

/**
 * 委外订单 Service 实现类
 *
 * @author 星汉管理员
 */
@Service
@Validated
public class OutsourcingOrderServiceImpl implements OutsourcingOrderService {

    @Resource
    private OutsourcingOrderMapper outsourcingOrderMapper;

    @Override
    public Integer createOutsourcingOrder(OutsourcingOrderSaveReqVO createReqVO) {
        // 插入
        OutsourcingOrderDO outsourcingOrder = BeanUtils.toBean(createReqVO, OutsourcingOrderDO.class);
        outsourcingOrderMapper.insert(outsourcingOrder);
        // 返回
        return outsourcingOrder.getId();
    }

    @Override
    public void updateOutsourcingOrder(OutsourcingOrderSaveReqVO updateReqVO) {
        // 校验存在
        validateOutsourcingOrderExists(updateReqVO.getId());
        // 更新
        OutsourcingOrderDO updateObj = BeanUtils.toBean(updateReqVO, OutsourcingOrderDO.class);
        outsourcingOrderMapper.updateById(updateObj);
    }

    @Override
    public void deleteOutsourcingOrder(Integer id) {
        // 校验存在
        validateOutsourcingOrderExists(id);
        // 删除
        outsourcingOrderMapper.deleteById(id);
    }

    private void validateOutsourcingOrderExists(Integer id) {
        if (outsourcingOrderMapper.selectById(id) == null) {
            throw exception(OUTSOURCING_ORDER_NOT_EXISTS);
        }
    }

    @Override
    public OutsourcingOrderDO getOutsourcingOrder(Integer id) {
        return outsourcingOrderMapper.selectById(id);
    }

    @Override
    public PageResult<OutsourcingOrderDO> getOutsourcingOrderPage(OutsourcingOrderPageReqVO pageReqVO) {
        return outsourcingOrderMapper.selectPage(pageReqVO);
    }

}