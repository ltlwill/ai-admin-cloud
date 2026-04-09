package cn.iocoder.yudao.module.system.dal.mysql.demandorder;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.system.dal.dataobject.demandorder.DemandOrderDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.system.controller.admin.demandorder.vo.*;

/**
 * 需求订单 Mapper
 *
 * @author 星汉管理员
 */
@Mapper
public interface DemandOrderMapper extends BaseMapperX<DemandOrderDO> {

    default PageResult<DemandOrderDO> selectPage(DemandOrderPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<DemandOrderDO>()
                .eqIfPresent(DemandOrderDO::getOrderNo, reqVO.getOrderNo())
                .eqIfPresent(DemandOrderDO::getMaterialName, reqVO.getMaterialName())
                .eqIfPresent(DemandOrderDO::getMaterialCode, reqVO.getMaterialCode())
                .eqIfPresent(DemandOrderDO::getCustomerName, reqVO.getCustomerName())
                .eqIfPresent(DemandOrderDO::getCustomerCode, reqVO.getCustomerCode())
                .betweenIfPresent(DemandOrderDO::getOrderDeliveryDate, reqVO.getOrderDeliveryDate())
                .eqIfPresent(DemandOrderDO::getProductQty, reqVO.getProductQty())
                .eqIfPresent(DemandOrderDO::getRealInventoryQty, reqVO.getRealInventoryQty())
                .eqIfPresent(DemandOrderDO::getOrderStatus, reqVO.getOrderStatus())
                .betweenIfPresent(DemandOrderDO::getPlanStartTime, reqVO.getPlanStartTime())
                .betweenIfPresent(DemandOrderDO::getPlanEndTime, reqVO.getPlanEndTime())
                .eqIfPresent(DemandOrderDO::getDeliveryDiffDays, reqVO.getDeliveryDiffDays())
                .eqIfPresent(DemandOrderDO::getOrderProgress, reqVO.getOrderProgress())
                .eqIfPresent(DemandOrderDO::getOrderPriority, reqVO.getOrderPriority())
                .eqIfPresent(DemandOrderDO::getDataSource, reqVO.getDataSource())
                .betweenIfPresent(DemandOrderDO::getCreateTime, reqVO.getCreateTime())
//                .orderByDesc(DemandOrderDO::getOrderDeliveryDate));
                .orderByDesc(DemandOrderDO::getId));
    }

}