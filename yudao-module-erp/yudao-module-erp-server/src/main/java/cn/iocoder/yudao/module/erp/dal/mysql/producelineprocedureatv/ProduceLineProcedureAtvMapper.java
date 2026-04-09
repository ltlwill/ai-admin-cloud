package cn.iocoder.yudao.module.erp.dal.mysql.producelineprocedureatv;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.erp.dal.dataobject.producelineprocedureatv.ProduceLineProcedureAtvDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.erp.controller.admin.producelineprocedureatv.vo.*;
import org.apache.ibatis.annotations.Param;

/**
 * 产线工序ATV工序明细 Mapper
 *
 * @author 星汉管理员
 */
@Mapper
public interface ProduceLineProcedureAtvMapper extends BaseMapperX<ProduceLineProcedureAtvDO> {

    default PageResult<ProduceLineProcedureAtvDO> selectPage(ProduceLineProcedureAtvPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ProduceLineProcedureAtvDO>()
                .eqIfPresent(ProduceLineProcedureAtvDO::getShopFloorId, reqVO.getShopFloorId())
                .likeIfPresent(ProduceLineProcedureAtvDO::getShopFloorName, reqVO.getShopFloorName())
                .eqIfPresent(ProduceLineProcedureAtvDO::getProduceLineId, reqVO.getProduceLineId())
                .likeIfPresent(ProduceLineProcedureAtvDO::getProduceLineName, reqVO.getProduceLineName())
                .eqIfPresent(ProduceLineProcedureAtvDO::getWorkingProcedureId, reqVO.getWorkingProcedureId())
                .likeIfPresent(ProduceLineProcedureAtvDO::getWorkingProcedureName, reqVO.getWorkingProcedureName())
                .eqIfPresent(ProduceLineProcedureAtvDO::getDeviceQty, reqVO.getDeviceQty())
                .eqIfPresent(ProduceLineProcedureAtvDO::getProductCircuitQty, reqVO.getProductCircuitQty())
                .eqIfPresent(ProduceLineProcedureAtvDO::getSingleWorkingHours, reqVO.getSingleWorkingHours())
                .eqIfPresent(ProduceLineProcedureAtvDO::getHourProduceCircuit, reqVO.getHourProduceCircuit())
                .eqIfPresent(ProduceLineProcedureAtvDO::getHourProduceQty, reqVO.getHourProduceQty())
                .eqIfPresent(ProduceLineProcedureAtvDO::getDayProduceCircuit, reqVO.getDayProduceCircuit())
                .eqIfPresent(ProduceLineProcedureAtvDO::getDayProduceQty, reqVO.getDayProduceQty())
                .eqIfPresent(ProduceLineProcedureAtvDO::getMonthProduceCircuit, reqVO.getMonthProduceCircuit())
                .eqIfPresent(ProduceLineProcedureAtvDO::getMonthProduceQty, reqVO.getMonthProduceQty())
                .eqIfPresent(ProduceLineProcedureAtvDO::getSortOrder, reqVO.getSortOrder())
                .eqIfPresent(ProduceLineProcedureAtvDO::getStatus, reqVO.getStatus())
                .eqIfPresent(ProduceLineProcedureAtvDO::getRemark, reqVO.getRemark())
                .betweenIfPresent(ProduceLineProcedureAtvDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(ProduceLineProcedureAtvDO::getId));
    }

    default List<ProduceLineProcedureAtvDO> selectList(ProduceLineProcedureAtvReqVO reqVO){
        return selectList(new LambdaQueryWrapperX<ProduceLineProcedureAtvDO>()
                .eqIfPresent(ProduceLineProcedureAtvDO::getShopFloorId, reqVO.getShopFloorId())
                .likeIfPresent(ProduceLineProcedureAtvDO::getShopFloorName, reqVO.getShopFloorName())
                .eqIfPresent(ProduceLineProcedureAtvDO::getProduceLineId, reqVO.getProduceLineId())
                .likeIfPresent(ProduceLineProcedureAtvDO::getProduceLineName, reqVO.getProduceLineName())
                .eqIfPresent(ProduceLineProcedureAtvDO::getWorkingProcedureId, reqVO.getWorkingProcedureId())
                .likeIfPresent(ProduceLineProcedureAtvDO::getWorkingProcedureName, reqVO.getWorkingProcedureName())
                .eqIfPresent(ProduceLineProcedureAtvDO::getStatus, reqVO.getStatus())
                .orderByAsc(ProduceLineProcedureAtvDO::getSortOrder));
    }

    void deleteByParams(@Param("shopFloorId") Long shopFloorId,
                        @Param("produceLineId") Long produceLineId,
                        @Param("workingProcedureId") Long workingProcedureId);


}