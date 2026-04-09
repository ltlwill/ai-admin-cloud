package cn.iocoder.yudao.module.erp.dal.mysql.outsourcingorder;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.erp.dal.dataobject.outsourcingorder.OutsourcingOrderDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.erp.controller.admin.outsourcingorder.vo.*;

/**
 * 委外订单 Mapper
 *
 * @author 星汉管理员
 */
@Mapper
public interface OutsourcingOrderMapper extends BaseMapperX<OutsourcingOrderDO> {

    default PageResult<OutsourcingOrderDO> selectPage(OutsourcingOrderPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<OutsourcingOrderDO>()
                .eqIfPresent(OutsourcingOrderDO::getProductType, reqVO.getProductType())
                .eqIfPresent(OutsourcingOrderDO::getMaterialCode, reqVO.getMaterialCode())
                .likeIfPresent(OutsourcingOrderDO::getMaterialName, reqVO.getMaterialName())
                .eqIfPresent(OutsourcingOrderDO::getSpecModel, reqVO.getSpecModel())
                .eqIfPresent(OutsourcingOrderDO::getUnit, reqVO.getUnit())
                .eqIfPresent(OutsourcingOrderDO::getQuantity, reqVO.getQuantity())
                .eqIfPresent(OutsourcingOrderDO::getBusinessStatus, reqVO.getBusinessStatus())
                .betweenIfPresent(OutsourcingOrderDO::getPlannedStartTime, reqVO.getPlannedStartTime())
                .betweenIfPresent(OutsourcingOrderDO::getPlannedCompletionTime, reqVO.getPlannedCompletionTime())
                .eqIfPresent(OutsourcingOrderDO::getBomVersion, reqVO.getBomVersion())
                .eqIfPresent(OutsourcingOrderDO::getPurchasingOrg, reqVO.getPurchasingOrg())
                .eqIfPresent(OutsourcingOrderDO::getSupplier, reqVO.getSupplier())
                .eqIfPresent(OutsourcingOrderDO::getSchedulingStatus, reqVO.getSchedulingStatus())
                .eqIfPresent(OutsourcingOrderDO::getPickingStatus, reqVO.getPickingStatus())
                .eqIfPresent(OutsourcingOrderDO::getClosingPerson, reqVO.getClosingPerson())
                .eqIfPresent(OutsourcingOrderDO::getClosingType, reqVO.getClosingType())
                .eqIfPresent(OutsourcingOrderDO::getBusinessLine, reqVO.getBusinessLine())
                .eqIfPresent(OutsourcingOrderDO::getTotalReturnQty, reqVO.getTotalReturnQty())
                .eqIfPresent(OutsourcingOrderDO::getEnableDailySchedule, reqVO.getEnableDailySchedule())
                .eqIfPresent(OutsourcingOrderDO::getReserved, reqVO.getReserved())
                .eqIfPresent(OutsourcingOrderDO::getGenerateSubOrderFlag, reqVO.getGenerateSubOrderFlag())
                .orderByDesc(OutsourcingOrderDO::getId));
    }

}