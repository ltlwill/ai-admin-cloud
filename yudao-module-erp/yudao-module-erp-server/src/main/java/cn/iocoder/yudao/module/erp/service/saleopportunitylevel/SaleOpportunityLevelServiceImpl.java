package cn.iocoder.yudao.module.erp.service.saleopportunitylevel;

import cn.iocoder.yudao.module.erp.dal.dataobject.shopfloor.ShopFloorDO;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import cn.iocoder.yudao.module.erp.controller.admin.saleopportunitylevel.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.saleopportunitylevel.SaleOpportunityLevelDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.erp.dal.mysql.saleopportunitylevel.SaleOpportunityLevelMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.erp.enums.ErrorCodeConstants.*;

/**
 * 项目等级 Service 实现类
 *
 * @author 星汉管理员
 */
@Service
@Validated
public class SaleOpportunityLevelServiceImpl implements SaleOpportunityLevelService {

    @Resource
    private SaleOpportunityLevelMapper saleOpportunityLevelMapper;

    @Override
    public Integer createSaleOpportunityLevel(SaleOpportunityLevelSaveReqVO createReqVO) {
        // 插入
        SaleOpportunityLevelDO saleOpportunityLevel = BeanUtils.toBean(createReqVO, SaleOpportunityLevelDO.class);
        saleOpportunityLevelMapper.insert(saleOpportunityLevel);
        // 返回
        return saleOpportunityLevel.getId();
    }

    @Override
    public void updateSaleOpportunityLevel(SaleOpportunityLevelSaveReqVO updateReqVO) {
        // 校验存在
        validateSaleOpportunityLevelExists(updateReqVO.getId());
        // 更新
        SaleOpportunityLevelDO updateObj = BeanUtils.toBean(updateReqVO, SaleOpportunityLevelDO.class);
        saleOpportunityLevelMapper.updateById(updateObj);
    }

    private void validateSaleOpportunityExists(Integer id) {
        if (saleOpportunityLevelMapper.selectById(id) == null) {
            throw exception(BASE_SHOP_FLOOR_NOT_EXISTS);
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateSaleOpportunityLevelStatus(Integer id, Integer status) {
        validateSaleOpportunityExists(id);
        saleOpportunityLevelMapper.updateById(SaleOpportunityLevelDO.builder().id(id).status(status).build());
    }

    @Override
    public void deleteSaleOpportunityLevel(Integer id) {
        // 校验存在
        validateSaleOpportunityLevelExists(id);
        // 删除
        saleOpportunityLevelMapper.deleteById(id);
    }

    private void validateSaleOpportunityLevelExists(Integer id) {
        if (saleOpportunityLevelMapper.selectById(id) == null) {
            throw exception(SALE_OPPORTUNITY_LEVEL_NOT_EXISTS);
        }
    }

    @Override
    public SaleOpportunityLevelDO getSaleOpportunityLevel(Integer id) {
        return saleOpportunityLevelMapper.selectById(id);
    }

    @Override
    public PageResult<SaleOpportunityLevelDO> getSaleOpportunityLevelPage(SaleOpportunityLevelPageReqVO pageReqVO) {
        return saleOpportunityLevelMapper.selectPage(pageReqVO);
    }

}