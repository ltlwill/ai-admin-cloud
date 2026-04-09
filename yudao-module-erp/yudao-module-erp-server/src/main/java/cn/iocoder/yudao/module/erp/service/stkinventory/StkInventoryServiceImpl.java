package cn.iocoder.yudao.module.erp.service.stkinventory;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.datasource.core.enums.DataSourceEnum;
import cn.iocoder.yudao.module.erp.controller.admin.stkinventory.vo.StkInventoryPageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.stkinventory.vo.StkInventoryRespVO;
import cn.iocoder.yudao.module.erp.controller.admin.stkinventory.vo.StkInventorySaveReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.stkinventory.vo.StkInventorySchedulePlanRespVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.stkinventory.StkInventoryDO;
import cn.iocoder.yudao.module.erp.dal.mysql.stkinventory.StkInventoryMapper;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.metadata.IPage;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import java.util.List;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.erp.enums.ErrorCodeConstants.STK_INVENTORY_NOT_EXISTS;

/**
 * 即时库存 Service 实现类
 *
 * @author 星汉管理员
 */
@Service
@Validated
public class StkInventoryServiceImpl implements StkInventoryService {

    @Resource
    private StkInventoryMapper stkInventoryMapper;

    @Override
    public String createStkInventory(StkInventorySaveReqVO createReqVO) {
        // 插入
        StkInventoryDO stkInventory = BeanUtils.toBean(createReqVO, StkInventoryDO.class);
        stkInventoryMapper.insert(stkInventory);
        // 返回
        return stkInventory.getFid();
    }

    @Override
    public void updateStkInventory(StkInventorySaveReqVO updateReqVO) {
        // 校验存在
        validateStkInventoryExists(updateReqVO.getFid());
        // 更新
        StkInventoryDO updateObj = BeanUtils.toBean(updateReqVO, StkInventoryDO.class);
        stkInventoryMapper.updateById(updateObj);
    }

    @Override
    public void deleteStkInventory(String id) {
        // 校验存在
        validateStkInventoryExists(id);
        // 删除
        stkInventoryMapper.deleteById(id);
    }

    private void validateStkInventoryExists(String id) {
        if (stkInventoryMapper.selectById(id) == null) {
            throw exception(STK_INVENTORY_NOT_EXISTS);
        }
    }

    @Override
    public StkInventoryDO getStkInventory(String id) {
        return stkInventoryMapper.selectById(id);
    }

    @Override
    public PageResult<StkInventoryDO> getStkInventoryPage(StkInventoryPageReqVO pageReqVO) {
        return stkInventoryMapper.selectPage(pageReqVO);
    }

     /**
      * @description: 查询即时库存
      * @param:
      * @return:
      * @author xiehuigang
      * @date: 2025/7/22 10:24
      */
    @Override
    public PageResult<StkInventoryRespVO> qyStkInventoryListPage(StkInventoryPageReqVO pageReqVO) {
        IPage<StkInventoryRespVO> page = stkInventoryMapper.qyStkInventoryListPage(
                new Page<>(pageReqVO.getPageNo(), pageReqVO.getPageSize()), pageReqVO);
        return new PageResult<>(page.getRecords(), page.getTotal());
    }

    /**
      * @description: 查询库存
      * @param:
      * @return:
      * @author xiehuigang
      * @date: 2025/7/17 16:03
      */
    @Override
    @DS(DataSourceEnum.JINDIE)
    public List<StkInventorySchedulePlanRespVO> qyStkInventoryScheduleList(List<String> materialCodes) {
        return stkInventoryMapper.qyStkInventoryScheduleList(materialCodes);
    }

}