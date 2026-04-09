package cn.iocoder.yudao.module.erp.service.realtimeinventory;

import java.util.*;
import jakarta.validation.*;
import cn.iocoder.yudao.module.erp.controller.admin.realtimeinventory.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.realtimeinventory.RealTimeInventoryDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;

/**
 * 即时库存 Service 接口
 *
 * @author 星汉管理员
 */
public interface RealTimeInventoryService {

    /**
     * 创建即时库存
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createRealTimeInventory(@Valid RealTimeInventorySaveReqVO createReqVO);

    void createRealTimeInventoryList(@Valid List<RealTimeInventorySaveReqVO> createReqVOList);

    /**
     * 更新即时库存
     *
     * @param updateReqVO 更新信息
     */
    void updateRealTimeInventory(@Valid RealTimeInventorySaveReqVO updateReqVO);

    /**
     * 删除即时库存
     *
     * @param id 编号
     */
    void deleteRealTimeInventory(Integer id);

    /**
     * 获得即时库存
     *
     * @param id 编号
     * @return 即时库存
     */
    RealTimeInventoryDO getRealTimeInventory(Integer id);

    /**
     * 获得即时库存分页
     *
     * @param pageReqVO 分页查询
     * @return 即时库存分页
     */
    PageResult<RealTimeInventoryDO> getRealTimeInventoryPage(RealTimeInventoryPageReqVO pageReqVO);

    /**
     * 获得仓库名称列表
     * @return
     */
    List<String> getWarehouseNameList();

}