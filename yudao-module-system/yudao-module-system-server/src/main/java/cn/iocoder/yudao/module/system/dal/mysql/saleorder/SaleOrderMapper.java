package cn.iocoder.yudao.module.system.dal.mysql.saleorder;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.system.dal.dataobject.saleorder.SaleOrderDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.system.controller.admin.saleorder.vo.*;

/**
 * 销售订单主 Mapper
 *
 * @author 星汉管理员
 */
@Mapper
public interface SaleOrderMapper extends BaseMapperX<SaleOrderDO> {

    default PageResult<SaleOrderDO> selectPage(SaleOrderPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<SaleOrderDO>()
                .eqIfPresent(SaleOrderDO::getSerialNo, reqVO.getSerialNo())
                .eqIfPresent(SaleOrderDO::getProductionPlanNo, reqVO.getProductionPlanNo())
                .eqIfPresent(SaleOrderDO::getOrderNo, reqVO.getOrderNo())
                .likeIfPresent(SaleOrderDO::getCustomerName, reqVO.getCustomerName())
                .eqIfPresent(SaleOrderDO::getCustomerCode, reqVO.getCustomerCode())
                .eqIfPresent(SaleOrderDO::getCustomerOrderNo, reqVO.getCustomerOrderNo())
                .eqIfPresent(SaleOrderDO::getOrderType, reqVO.getOrderType())
                .eqIfPresent(SaleOrderDO::getMaterialCode, reqVO.getMaterialCode())
                .likeIfPresent(SaleOrderDO::getMaterialName, reqVO.getMaterialName())
                .eqIfPresent(SaleOrderDO::getSpecModel, reqVO.getSpecModel())
                .eqIfPresent(SaleOrderDO::getUnit, reqVO.getUnit())
                .eqIfPresent(SaleOrderDO::getShipmentNotes, reqVO.getShipmentNotes())
                .eqIfPresent(SaleOrderDO::getOrderQty, reqVO.getOrderQty())
                .eqIfPresent(SaleOrderDO::getPlanQty, reqVO.getPlanQty())
                .eqIfPresent(SaleOrderDO::getRemainingQty, reqVO.getRemainingQty())
                .betweenIfPresent(SaleOrderDO::getEstimatedDeliveryDate, reqVO.getEstimatedDeliveryDate())
                .betweenIfPresent(SaleOrderDO::getPlanDate, reqVO.getPlanDate())
                .eqIfPresent(SaleOrderDO::getApprovalStatus, reqVO.getApprovalStatus())
                .eqIfPresent(SaleOrderDO::getGeneralNotes, reqVO.getGeneralNotes())
                .orderByDesc(SaleOrderDO::getId));
    }

     /**
      * @description: 查询销售订单材料列表
      * @param:
      * @return:
      * @author xiehuigang
      * @date: 2025/5/28 15:38
      */
    List<SaleOrderMaterialVO> qyuerySaleOrderMaterialList();
}