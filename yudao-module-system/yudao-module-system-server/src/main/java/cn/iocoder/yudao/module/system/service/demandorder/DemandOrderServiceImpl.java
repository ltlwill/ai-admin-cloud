package cn.iocoder.yudao.module.system.service.demandorder;

import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import cn.iocoder.yudao.module.system.controller.admin.demandorder.vo.*;
import cn.iocoder.yudao.module.system.dal.dataobject.demandorder.DemandOrderDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.system.dal.mysql.demandorder.DemandOrderMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.system.enums.ErrorCodeConstants.*;

/**
 * 需求订单 Service 实现类
 *
 * @author 星汉管理员
 */
@Service
@Validated
public class DemandOrderServiceImpl implements DemandOrderService {

    @Resource
    private DemandOrderMapper demandOrderMapper;

    @Override
    public Long createDemandOrder(DemandOrderSaveReqVO createReqVO) {
        // 插入
        DemandOrderDO demandOrder = BeanUtils.toBean(createReqVO, DemandOrderDO.class);
        demandOrderMapper.insert(demandOrder);
        // 返回
        return demandOrder.getId();
    }

    @Override
    public void updateDemandOrder(DemandOrderSaveReqVO updateReqVO) {
        // 校验存在
        validateDemandOrderExists(updateReqVO.getId());
        // 更新
        DemandOrderDO updateObj = BeanUtils.toBean(updateReqVO, DemandOrderDO.class);
        demandOrderMapper.updateById(updateObj);
    }

    @Override
    public void deleteDemandOrder(Long id) {
        // 校验存在
        validateDemandOrderExists(id);
        // 删除
        demandOrderMapper.deleteById(id);
    }

    private void validateDemandOrderExists(Long id) {
        if (demandOrderMapper.selectById(id) == null) {
            throw exception(DEMAND_ORDER_NOT_EXISTS);
        }
    }

    @Override
    public DemandOrderDO getDemandOrder(Long id) {
        return demandOrderMapper.selectById(id);
    }

    @Override
    public PageResult<DemandOrderDO> getDemandOrderPage(DemandOrderPageReqVO pageReqVO) {
        return demandOrderMapper.selectPage(pageReqVO);
    }

}