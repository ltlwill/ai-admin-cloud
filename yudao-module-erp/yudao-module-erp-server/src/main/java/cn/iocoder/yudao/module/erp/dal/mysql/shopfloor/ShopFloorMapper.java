package cn.iocoder.yudao.module.erp.dal.mysql.shopfloor;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.erp.dal.dataobject.shopfloor.ShopFloorDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.erp.controller.admin.shopfloor.vo.*;

/**
 * 车间管理 Mapper
 *
 * @author 星汉管理员
 */
@Mapper
public interface ShopFloorMapper extends BaseMapperX<ShopFloorDO> {

    default PageResult<ShopFloorDO> selectPage(ShopFloorPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ShopFloorDO>()
                .eqIfPresent(ShopFloorDO::getId, reqVO.getId())
                .likeIfPresent(ShopFloorDO::getName, reqVO.getName())
                .eqIfPresent(ShopFloorDO::getStatus, reqVO.getStatus())
                .eqIfPresent(ShopFloorDO::getRemark, reqVO.getRemark())
                .betweenIfPresent(ShopFloorDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(ShopFloorDO::getId));
    }

    default List<ShopFloorDO> selectList(ShopFloorReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<ShopFloorDO>()
                .eqIfPresent(ShopFloorDO::getId, reqVO.getId())
                .likeIfPresent(ShopFloorDO::getName, reqVO.getName())
                .eqIfPresent(ShopFloorDO::getStatus, reqVO.getStatus())
                .orderByDesc(ShopFloorDO::getId));
    }

}