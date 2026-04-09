package cn.iocoder.yudao.module.erp.dal.mysql.produceline;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.erp.dal.dataobject.produceline.ProduceLineDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.erp.controller.admin.produceline.vo.*;
import org.apache.ibatis.annotations.Param;

/**
 * 产线管理 Mapper
 *
 * @author 星汉管理员
 */
@Mapper
public interface ProduceLineMapper extends BaseMapperX<ProduceLineDO> {

    default PageResult<ProduceLineDO> selectPage(ProduceLinePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ProduceLineDO>()
                .eqIfPresent(ProduceLineDO::getId, reqVO.getId())
                .likeIfPresent(ProduceLineDO::getCode, reqVO.getCode())
                .likeIfPresent(ProduceLineDO::getName, reqVO.getName())
                .eqIfPresent(ProduceLineDO::getShopFloorId, reqVO.getShopFloorId())
                .eqIfPresent(ProduceLineDO::getStatus, reqVO.getStatus())
                .eqIfPresent(ProduceLineDO::getRemark, reqVO.getRemark())
                .betweenIfPresent(ProduceLineDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(ProduceLineDO::getId));
    }

    default List<ProduceLineDO> selectList(ProduceLineReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<ProduceLineDO>()
                .eqIfPresent(ProduceLineDO::getId, reqVO.getId())
                .likeIfPresent(ProduceLineDO::getCode, reqVO.getCode())
                .likeIfPresent(ProduceLineDO::getName, reqVO.getName())
                .eqIfPresent(ProduceLineDO::getStatus, reqVO.getStatus())
                .eqIfPresent(ProduceLineDO::getShopFloorId, reqVO.getShopFloorId())
                .orderByDesc(ProduceLineDO::getId));
    }

    List<ProduceLineCapacityVO> selectProduceLineCapacityList(@Param("shopFloorId") long shopFloorId,
                                                              @Param("produceLineId") long produceLineId,
                                                              @Param("productCircuitQty") int productCircuitQty);

    ProduceLineCapacityVO selectMinimalProduceLineCapacity(@Param("shopFloorId") long shopFloorId,
                                                           @Param("produceLineId") long produceLineId,
                                                           @Param("productCircuitQty") int productCircuitQty);

}