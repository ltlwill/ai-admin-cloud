package cn.iocoder.yudao.module.erp.service.realtimeinventory;

import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

import cn.iocoder.yudao.module.erp.controller.admin.realtimeinventory.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.realtimeinventory.RealTimeInventoryDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.erp.dal.mysql.realtimeinventory.RealTimeInventoryMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.erp.enums.ErrorCodeConstants.*;

/**
 * 即时库存 Service 实现类
 *
 * @author 星汉管理员
 */
@Service
@Validated
public class RealTimeInventoryServiceImpl implements RealTimeInventoryService {

    @Resource
    private RealTimeInventoryMapper realTimeInventoryMapper;

    @Override
    public Integer createRealTimeInventory(RealTimeInventorySaveReqVO createReqVO) {
        // 插入
        RealTimeInventoryDO realTimeInventory = BeanUtils.toBean(createReqVO, RealTimeInventoryDO.class);
        realTimeInventoryMapper.insert(realTimeInventory);
        // 返回
        return realTimeInventory.getId();
    }

    @Override
    public void createRealTimeInventoryList(@Valid List<RealTimeInventorySaveReqVO> createReqVOList) {
        if (createReqVOList == null || createReqVOList.size() == 0) {
            return;
        }
        String batchNo = createReqVOList.get(0).getBatchNo();
        realTimeInventoryMapper.deleteByBatchNo(batchNo);
        realTimeInventoryMapper.insertBatch(BeanUtils.toBean(createReqVOList, RealTimeInventoryDO.class));
    }

    @Override
    public void updateRealTimeInventory(RealTimeInventorySaveReqVO updateReqVO) {
        // 校验存在
        validateRealTimeInventoryExists(updateReqVO.getId());
        // 更新
        RealTimeInventoryDO updateObj = BeanUtils.toBean(updateReqVO, RealTimeInventoryDO.class);
        realTimeInventoryMapper.updateById(updateObj);
    }

    @Override
    public void deleteRealTimeInventory(Integer id) {
        // 校验存在
        validateRealTimeInventoryExists(id);
        // 删除
        realTimeInventoryMapper.deleteById(id);
    }

    private void validateRealTimeInventoryExists(Integer id) {
        if (realTimeInventoryMapper.selectById(id) == null) {
            throw exception(REAL_TIME_INVENTORY_NOT_EXISTS);
        }
    }

    @Override
    public RealTimeInventoryDO getRealTimeInventory(Integer id) {
        return realTimeInventoryMapper.selectById(id);
    }

    @Override
    public PageResult<RealTimeInventoryDO> getRealTimeInventoryPage(RealTimeInventoryPageReqVO pageReqVO) {
        return realTimeInventoryMapper.selectPage(pageReqVO);
    }

    @Override
    public List<String> getWarehouseNameList(){
        return realTimeInventoryMapper.selectWarehouseNameList();
    }

}