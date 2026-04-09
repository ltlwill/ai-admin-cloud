package cn.iocoder.yudao.module.erp.service.stkinventory;

import java.util.*;

import jakarta.validation.*;
import cn.iocoder.yudao.module.erp.controller.admin.stkinventory.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.stkinventory.StkInventoryDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;

/**
 * 即时库存 Service 接口
 *
 * @author 星汉管理员
 */
public interface StkInventoryService {

    /**
     * 创建即时库存
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    String createStkInventory(@Valid StkInventorySaveReqVO createReqVO);

    /**
     * 更新即时库存
     *
     * @param updateReqVO 更新信息
     */
    void updateStkInventory(@Valid StkInventorySaveReqVO updateReqVO);

    /**
     * 删除即时库存
     *
     * @param id 编号
     */
    void deleteStkInventory(String id);

    /**
     * 获得即时库存
     *
     * @param id 编号
     * @return 即时库存
     */
    StkInventoryDO getStkInventory(String id);

    /**
     * 获得即时库存分页
     *
     * @param pageReqVO 分页查询
     * @return 即时库存分页
     */
    PageResult<StkInventoryDO> getStkInventoryPage(StkInventoryPageReqVO pageReqVO);

     /**
      * @description: 查询库存
      * @param:
      * @return:
      * @author xiehuigang
      * @date: 2025/7/22 10:24
      */
    PageResult<StkInventoryRespVO> qyStkInventoryListPage(StkInventoryPageReqVO pageReqVO);

     /**
      * @description: 查询库存
      * @param:
      * @return:
      * @author xiehuigang
      * @date: 2025/7/17 16:02
      */

    List<StkInventorySchedulePlanRespVO> qyStkInventoryScheduleList(List<String> materialCodes);
}