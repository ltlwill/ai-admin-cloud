package cn.iocoder.yudao.module.erp.dal.mysql.producelineprocedure;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.erp.dal.dataobject.producelineprocedure.ProduceLineProcedureDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.erp.controller.admin.producelineprocedure.vo.*;
import org.apache.ibatis.annotations.Param;

/**
 * 产线工序关系 Mapper
 *
 * @author 星汉管理员
 */
@Mapper
public interface ProduceLineProcedureMapper extends BaseMapperX<ProduceLineProcedureDO> {

    default PageResult<ProduceLineProcedureDO> selectPage(ProduceLineProcedurePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ProduceLineProcedureDO>()
                .eqIfPresent(ProduceLineProcedureDO::getShopFloorId, reqVO.getShopFloorId())
                .likeIfPresent(ProduceLineProcedureDO::getShopFloorName, reqVO.getShopFloorName())
                .eqIfPresent(ProduceLineProcedureDO::getProduceLineId, reqVO.getProduceLineId())
                .likeIfPresent(ProduceLineProcedureDO::getProduceLineName, reqVO.getProduceLineName())
                .eqIfPresent(ProduceLineProcedureDO::getWorkingProcedureId, reqVO.getWorkingProcedureId())
                .likeIfPresent(ProduceLineProcedureDO::getWorkingProcedureName, reqVO.getWorkingProcedureName())
                .likeIfPresent(ProduceLineProcedureDO::getGroupName, reqVO.getGroupName())
                .eqIfPresent(ProduceLineProcedureDO::getDeviceQty, reqVO.getDeviceQty())
                .eqIfPresent(ProduceLineProcedureDO::getSingleWorkingHours, reqVO.getSingleWorkingHours())
                .eqIfPresent(ProduceLineProcedureDO::getHourProduceCircuit, reqVO.getHourProduceCircuit())
                .eqIfPresent(ProduceLineProcedureDO::getHourProduceQty, reqVO.getHourProduceQty())
                .eqIfPresent(ProduceLineProcedureDO::getShiftHourDuration, reqVO.getShiftHourDuration())
                .eqIfPresent(ProduceLineProcedureDO::getYieldRate, reqVO.getYieldRate())
                .eqIfPresent(ProduceLineProcedureDO::getProductionEfficiency, reqVO.getProductionEfficiency())
                .eqIfPresent(ProduceLineProcedureDO::getDayProduceCircuit, reqVO.getDayProduceCircuit())
                .eqIfPresent(ProduceLineProcedureDO::getDayProduceQty, reqVO.getDayProduceQty())
                .eqIfPresent(ProduceLineProcedureDO::getMonthProduceCircuit, reqVO.getMonthProduceCircuit())
                .eqIfPresent(ProduceLineProcedureDO::getMonthProduceQty, reqVO.getMonthProduceQty())
                .eqIfPresent(ProduceLineProcedureDO::getStatisticType, reqVO.getStatisticType())
                .eqIfPresent(ProduceLineProcedureDO::getStatus, reqVO.getStatus())
                .eqIfPresent(ProduceLineProcedureDO::getRemark, reqVO.getRemark())
                .eqIfPresent(ProduceLineProcedureDO::getSortOrder, reqVO.getSortOrder())
                .betweenIfPresent(ProduceLineProcedureDO::getCreateTime, reqVO.getCreateTime())
//                .orderByDesc(ProduceLineProcedureDO::getId));
                .orderByAsc(ProduceLineProcedureDO::getSortOrder));
    }

    default List<ProduceLineProcedureDO> selectList(ProduceLineProcedureReqVO reqVO){
        return selectList(new LambdaQueryWrapperX<ProduceLineProcedureDO>()
                .eqIfPresent(ProduceLineProcedureDO::getShopFloorId, reqVO.getShopFloorId())
                .likeIfPresent(ProduceLineProcedureDO::getShopFloorName, reqVO.getShopFloorName())
                .eqIfPresent(ProduceLineProcedureDO::getProduceLineId, reqVO.getProduceLineId())
                .likeIfPresent(ProduceLineProcedureDO::getProduceLineName, reqVO.getProduceLineName())
                .eqIfPresent(ProduceLineProcedureDO::getWorkingProcedureId, reqVO.getWorkingProcedureId())
                .likeIfPresent(ProduceLineProcedureDO::getWorkingProcedureName, reqVO.getWorkingProcedureName())
                .eqIfPresent(ProduceLineProcedureDO::getStatus, reqVO.getStatus())
                .orderByAsc(ProduceLineProcedureDO::getSortOrder));
    }

    default void deleteByProduceLineProcedureBatchSaveReqVO(ProduceLineProcedureBatchSaveReqVO reqVO){
        delete(new LambdaQueryWrapperX<ProduceLineProcedureDO>()
                .eq(ProduceLineProcedureDO::getShopFloorId, reqVO.getShopFloorId())
                .eq(ProduceLineProcedureDO::getProduceLineId, reqVO.getProduceLineId()));
    }

    void deleteByShopFloorIdAndProduceLineId(@Param("shopFloorId") Long shopFloorId, @Param("produceLineId") Long produceLineId);

}