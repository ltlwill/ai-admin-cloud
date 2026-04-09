package cn.iocoder.yudao.module.erp.service.shopfloor;

import java.util.*;
import jakarta.validation.*;
import cn.iocoder.yudao.module.erp.controller.admin.shopfloor.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.shopfloor.ShopFloorDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;

/**
 * 车间管理 Service 接口
 *
 * @author 星汉管理员
 */
public interface ShopFloorService {

    /**
     * 创建车间管理
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createShopFloor(@Valid ShopFloorSaveReqVO createReqVO);

    /**
     * 更新车间管理
     *
     * @param updateReqVO 更新信息
     */
    void updateShopFloor(@Valid ShopFloorSaveReqVO updateReqVO);

    /**
     * 更新车间管理状态
     * @param id
     * @param status
     */
    void updateShopFloorStatus(Long id,Integer status);

    /**
     * 删除车间管理
     *
     * @param id 编号
     */
    void deleteShopFloor(Long id);

    /**
     * 获得车间管理
     *
     * @param id 编号
     * @return 车间管理
     */
    ShopFloorDO getShopFloor(Long id);

    /**
     * 获得车间管理分页
     *
     * @param pageReqVO 分页查询
     * @return 车间管理分页
     */
    PageResult<ShopFloorDO> getShopFloorPage(ShopFloorPageReqVO pageReqVO);

    /**
     * 查询车间管理列表
     * @param reqVO
     * @return
     */
    List<ShopFloorDO> getShopFloorList(ShopFloorReqVO reqVO);

}