package cn.iocoder.yudao.module.erp.service.shopfloor;

import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import cn.iocoder.yudao.module.erp.controller.admin.shopfloor.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.shopfloor.ShopFloorDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.erp.dal.mysql.shopfloor.ShopFloorMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.erp.enums.ErrorCodeConstants.*;

/**
 * 车间管理 Service 实现类
 *
 * @author 星汉管理员
 */
@Service
@Validated
public class ShopFloorServiceImpl implements ShopFloorService {

    @Resource
    private ShopFloorMapper shopFloorMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createShopFloor(ShopFloorSaveReqVO createReqVO) {
        // 插入
        ShopFloorDO shopFloor = BeanUtils.toBean(createReqVO, ShopFloorDO.class);
        shopFloorMapper.insert(shopFloor);
        // 返回
        return shopFloor.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateShopFloor(ShopFloorSaveReqVO updateReqVO) {
        // 校验存在
        validateShopFloorExists(updateReqVO.getId());
        // 更新
        ShopFloorDO updateObj = BeanUtils.toBean(updateReqVO, ShopFloorDO.class);
        shopFloorMapper.updateById(updateObj);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateShopFloorStatus(Long id,Integer status){
        validateShopFloorExists(id);
        shopFloorMapper.updateById(ShopFloorDO.builder().id(id).status(status).build());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteShopFloor(Long id) {
        // 校验存在
        validateShopFloorExists(id);
        // 删除
        shopFloorMapper.deleteById(id);
    }

    private void validateShopFloorExists(Long id) {
        if (shopFloorMapper.selectById(id) == null) {
            throw exception(BASE_SHOP_FLOOR_NOT_EXISTS);
        }
    }

    @Override
    public ShopFloorDO getShopFloor(Long id) {
        return shopFloorMapper.selectById(id);
    }

    @Override
    public PageResult<ShopFloorDO> getShopFloorPage(ShopFloorPageReqVO pageReqVO) {
        return shopFloorMapper.selectPage(pageReqVO);
    }

    @Override
    public List<ShopFloorDO> getShopFloorList(ShopFloorReqVO reqVO){
        return shopFloorMapper.selectList(reqVO);
    }

}