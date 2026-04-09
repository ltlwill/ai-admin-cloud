package cn.iocoder.yudao.module.system.service.saleorder;

import cn.iocoder.yudao.framework.common.exception.ErrorCode;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import cn.iocoder.yudao.module.system.controller.admin.saleorder.vo.*;
import cn.iocoder.yudao.module.system.dal.dataobject.saleorder.SaleOrderDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.system.dal.mysql.saleorder.SaleOrderMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.system.enums.ErrorCodeConstants.*;

/**
 * 销售订单主 Service 实现类
 *
 * @author 星汉管理员
 */
@Slf4j
@Service
@Validated
public class SaleOrderServiceImpl implements SaleOrderService {

    @Resource
    private SaleOrderMapper saleOrderMapper;

    @Override
    public Integer createSaleOrder(SaleOrderSaveReqVO createReqVO) {
        // 插入
        SaleOrderDO saleOrder = BeanUtils.toBean(createReqVO, SaleOrderDO.class);
        saleOrderMapper.insert(saleOrder);
        // 返回
        return saleOrder.getId();
    }

    @Override
    public void updateSaleOrder(SaleOrderSaveReqVO updateReqVO) {
        // 校验存在
        validateSaleOrderExists(updateReqVO.getId());
        // 更新
        SaleOrderDO updateObj = BeanUtils.toBean(updateReqVO, SaleOrderDO.class);
        saleOrderMapper.updateById(updateObj);
    }

    @Override
    public void deleteSaleOrder(Integer id) {
        // 校验存在
        validateSaleOrderExists(id);
        // 删除
        saleOrderMapper.deleteById(id);
    }

    private void validateSaleOrderExists(Integer id) {
        if (saleOrderMapper.selectById(id) == null) {
            throw exception(SALE_ORDER_NOT_EXISTS);
        }
    }

    @Override
    public SaleOrderDO getSaleOrder(Integer id) {
        return saleOrderMapper.selectById(id);
    }

    @Override
    public PageResult<SaleOrderDO> getSaleOrderPage(SaleOrderPageReqVO pageReqVO) {
        return saleOrderMapper.selectPage(pageReqVO);
    }

    @Override
    public List<SaleOrderMaterialVO> qyuerySaleOrderMaterialList() {
        return saleOrderMapper.qyuerySaleOrderMaterialList();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void calculateSaleOrder(String type, List<String> serialNos){
        Objects.requireNonNull(type);
        Objects.requireNonNull(serialNos);
        log.error("type:{},serialNos:{}", type, serialNos);
//        throw exception(PRODUCE_ORDER_UNKNOW);
    }

}