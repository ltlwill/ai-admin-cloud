package cn.iocoder.yudao.module.erp.dal.mysql.schedule;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.erp.dal.dataobject.schedule.ErpScheduleOrderDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.erp.controller.admin.schedule.vo.*;

/**
 * ERP排产计划 Mapper
 *
 * @author 星汉管理员
 */
@Mapper
public interface ErpScheduleOrderMapper extends BaseMapperX<ErpScheduleOrderDO> {

    default PageResult<ErpScheduleOrderDO> selectPage(ErpScheduleOrderPageReqVO reqVO) {

        return selectPage(reqVO, new LambdaQueryWrapperX<ErpScheduleOrderDO>()
//                .eqIfPresent(ErpScheduleOrderDO::getWorkNo, reqVO.getWorkNo())
                .likeIfPresent(ErpScheduleOrderDO::getWorkNo, reqVO.getWorkNo())
                .likeIfPresent(ErpScheduleOrderDO::getProductionPlanNo, reqVO.getProductionPlanNo())
                .eqIfPresent(ErpScheduleOrderDO::getOrderType, reqVO.getOrderType())
//                .eqIfPresent(ErpScheduleOrderDO::getMaterialCode, reqVO.getMaterialCode())
                .likeIfPresent(ErpScheduleOrderDO::getMaterialCode, reqVO.getMaterialCode())
                .likeIfPresent(ErpScheduleOrderDO::getMaterialName, reqVO.getMaterialName())
//                .eqIfPresent(ErpScheduleOrderDO::getSpecModel, reqVO.getSpecModel())
                .likeIfPresent(ErpScheduleOrderDO::getSpecModel, reqVO.getSpecModel())
                .eqIfPresent(ErpScheduleOrderDO::getWorkshopId, reqVO.getWorkshopId())
                .eqIfPresent(ErpScheduleOrderDO::getProduceLineId, reqVO.getProduceLineId())
                .eqIfPresent(ErpScheduleOrderDO::getScheduleQty, reqVO.getScheduleQty())
                .betweenIfPresent(ErpScheduleOrderDO::getStartWorkDate, reqVO.getStartWorkDate())
//                .ge(ErpScheduleOrderDO::getStartWorkDate, reqVO.getStartWorkDate())  // 2025-06-25 00:00:00
//                .le(ErpScheduleOrderDO::getStartWorkDate, date.atTime(23, 59, 59)) // 2025-06-25 23:59:59
                .betweenIfPresent(ErpScheduleOrderDO::getCompleteWorkDate, reqVO.getCompleteWorkDate())
                .eqIfPresent(ErpScheduleOrderDO::getRemark, reqVO.getRemark())
                .betweenIfPresent(ErpScheduleOrderDO::getCreateTime, reqVO.getCreateTime())
                .orderByAsc(ErpScheduleOrderDO::getStartWorkDate));
    }

    default List<ErpScheduleOrderDO> selectByPlanNoList(List<String> planNos) {
        return selectList(ErpScheduleOrderDO::getProductionPlanNo,planNos);
    }

    default List<ErpScheduleOrderDO> selectScheduleOrderList(ErpScheduleOrderPageReqVO reqVO){
        return selectList(new LambdaQueryWrapperX<ErpScheduleOrderDO>()
//                .eqIfPresent(ErpScheduleOrderDO::getWorkNo, reqVO.getWorkNo())
                .likeIfPresent(ErpScheduleOrderDO::getWorkNo, reqVO.getWorkNo())
                .likeIfPresent(ErpScheduleOrderDO::getProductionPlanNo, reqVO.getProductionPlanNo())
                .eqIfPresent(ErpScheduleOrderDO::getOrderType, reqVO.getOrderType())
//                .eqIfPresent(ErpScheduleOrderDO::getMaterialCode, reqVO.getMaterialCode())
                .likeIfPresent(ErpScheduleOrderDO::getMaterialCode, reqVO.getMaterialCode())
                .likeIfPresent(ErpScheduleOrderDO::getMaterialName, reqVO.getMaterialName())
//                .eqIfPresent(ErpScheduleOrderDO::getSpecModel, reqVO.getSpecModel())
                .likeIfPresent(ErpScheduleOrderDO::getSpecModel, reqVO.getSpecModel())
                .eqIfPresent(ErpScheduleOrderDO::getWorkshopId, reqVO.getWorkshopId())
                .eqIfPresent(ErpScheduleOrderDO::getProduceLineId, reqVO.getProduceLineId())
                .eqIfPresent(ErpScheduleOrderDO::getScheduleQty, reqVO.getScheduleQty())
                .betweenIfPresent(ErpScheduleOrderDO::getStartWorkDate, reqVO.getStartWorkDate())
//                .ge(ErpScheduleOrderDO::getStartWorkDate, reqVO.getStartWorkDate())  // 2025-06-25 00:00:00
//                .le(ErpScheduleOrderDO::getStartWorkDate, date.atTime(23, 59, 59)) // 2025-06-25 23:59:59
                .betweenIfPresent(ErpScheduleOrderDO::getCompleteWorkDate, reqVO.getCompleteWorkDate())
                .eqIfPresent(ErpScheduleOrderDO::getRemark, reqVO.getRemark())
                .betweenIfPresent(ErpScheduleOrderDO::getCreateTime, reqVO.getCreateTime())
                .orderByAsc(ErpScheduleOrderDO::getStartWorkDate));
    }

}