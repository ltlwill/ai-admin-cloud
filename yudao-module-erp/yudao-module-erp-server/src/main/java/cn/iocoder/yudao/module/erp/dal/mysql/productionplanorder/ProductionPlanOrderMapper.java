package cn.iocoder.yudao.module.erp.dal.mysql.productionplanorder;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.erp.dal.dataobject.productionplanorder.ProductionPlanOrderDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.erp.controller.admin.productionplanorder.vo.*;
import org.apache.ibatis.annotations.Param;

/**
 * 销售订单主 Mapper
 *
 * @author 星汉管理员
 */
@Mapper
public interface ProductionPlanOrderMapper extends BaseMapperX<ProductionPlanOrderDO> {

    default PageResult<ProductionPlanOrderDO> selectPage(ProductionPlanOrderPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ProductionPlanOrderDO>()
                .eqIfPresent(ProductionPlanOrderDO::getSerialNo, reqVO.getSerialNo())
//                .eqIfPresent(ProductionPlanOrderDO::getProductionPlanNo, reqVO.getProductionPlanNo())
                .likeIfPresent(ProductionPlanOrderDO::getProductionPlanNo, reqVO.getProductionPlanNo())
//                .eqIfPresent(ProductionPlanOrderDO::getOrderNo, reqVO.getOrderNo())
                .likeIfPresent(ProductionPlanOrderDO::getOrderNo, reqVO.getOrderNo())
                .likeIfPresent(ProductionPlanOrderDO::getCustomerName, reqVO.getCustomerName())
//                .eqIfPresent(ProductionPlanOrderDO::getCustomerCode, reqVO.getCustomerCode())
                .likeIfPresent(ProductionPlanOrderDO::getCustomerCode, reqVO.getCustomerCode())
//                .eqIfPresent(ProductionPlanOrderDO::getCustomerOrderNo, reqVO.getCustomerOrderNo())
                .likeIfPresent(ProductionPlanOrderDO::getCustomerOrderNo, reqVO.getCustomerOrderNo())
                .eqIfPresent(ProductionPlanOrderDO::getOrderType, reqVO.getOrderType())
//                .eqIfPresent(ProductionPlanOrderDO::getMaterialCode, reqVO.getMaterialCode())
                .likeIfPresent(ProductionPlanOrderDO::getMaterialCode, reqVO.getMaterialCode())
                .likeIfPresent(ProductionPlanOrderDO::getMaterialName, reqVO.getMaterialName())
//                .eqIfPresent(ProductionPlanOrderDO::getSpecModel, reqVO.getSpecModel())
                .likeIfPresent(ProductionPlanOrderDO::getSpecModel, reqVO.getSpecModel())
                .eqIfPresent(ProductionPlanOrderDO::getUnit, reqVO.getUnit())
                .eqIfPresent(ProductionPlanOrderDO::getShipmentNotes, reqVO.getShipmentNotes())
                .eqIfPresent(ProductionPlanOrderDO::getOrderQty, reqVO.getOrderQty())
                .eqIfPresent(ProductionPlanOrderDO::getPlanQty, reqVO.getPlanQty())
                .eqIfPresent(ProductionPlanOrderDO::getRemainingQty, reqVO.getRemainingQty())
                .betweenIfPresent(ProductionPlanOrderDO::getEstimatedDeliveryDate, reqVO.getEstimatedDeliveryDate())
                .betweenIfPresent(ProductionPlanOrderDO::getPlanDate, reqVO.getPlanDate())
                .eqIfPresent(ProductionPlanOrderDO::getApprovalStatus, reqVO.getApprovalStatus())
                .eqIfPresent(ProductionPlanOrderDO::getGeneralNotes, reqVO.getGeneralNotes())
                .eqIfPresent(ProductionPlanOrderDO::getOrderStatus, reqVO.getOrderStatus())
                .betweenIfPresent(ProductionPlanOrderDO::getCreateTime, reqVO.getCreateTime())
                .betweenIfPresent(ProductionPlanOrderDO::getOnlineTime, reqVO.getOnlineTime())
                .betweenIfPresent(ProductionPlanOrderDO::getOutputTime, reqVO.getOutputTime())
                .isNotNull(ProductionPlanOrderDO::getRequestedDeliveryDate)
//                .orderByDesc(ProductionPlanOrderDO::getId)
                );
    }

    List<ProductionPlanOrderDO> selectListByCustom(ProductionPlanOrderPageReqVO reqVO);

    Long selectCountByCustom(ProductionPlanOrderPageReqVO reqVO);

     /**
      * @description: 查询生产计划单产品列表
      * @param:
      * @return:
      * @author xiehuigang
      * @date: 2025/6/19 16:04
      */
    List<ProductionPlanOrderPruductVO> qyProductionPlanOrderPruductList(List<Integer> ids);

    List<ProductionPlanOrderScheduleCalcVO> getScheduleCalcProductionPlanOrderList();

     /**
      * @description: 获得生产计划汇总分页
      * @param:
      * @return:
      * @author xiehuigang
      * @date: 2025/11/21 15:28
      */
    List<ProductionPlanOrderDO> selectListSummary(ProductionPlanOrderPageReqVO pageReqVO);

    /**
     * 获取生产计划单汇总列表
     * @param materialCodeList
     * @return
     */
    List<ProductionPlanOrderDO> selectListSummaryByMaterialCodes(@Param("materialCodeList") List<String> materialCodeList);

     /**
      * @description: 获取生产计划单汇总列表条数
      * @param:
      * @return:
      * @author xiehuigang
      * @date: 2025/11/21 17:04
      */
    long selectCountSummary(ProductionPlanOrderPageReqVO pageReqVO);
}