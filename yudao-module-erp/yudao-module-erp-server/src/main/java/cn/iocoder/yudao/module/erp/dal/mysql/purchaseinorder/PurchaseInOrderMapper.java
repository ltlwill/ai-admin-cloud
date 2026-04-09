package cn.iocoder.yudao.module.erp.dal.mysql.purchaseinorder;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.erp.dal.dataobject.purchaseinorder.PurchaseInOrderDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.erp.controller.admin.purchaseinorder.vo.*;

/**
 * 采购订单 Mapper
 *
 * @author 星汉管理员
 */
@Mapper
public interface PurchaseInOrderMapper extends BaseMapperX<PurchaseInOrderDO> {

    default PageResult<PurchaseInOrderDO> selectPage(PurchaseInOrderPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<PurchaseInOrderDO>()
                .eqIfPresent(PurchaseInOrderDO::getNo, reqVO.getNo())
                .betweenIfPresent(PurchaseInOrderDO::getPurchaseDate, reqVO.getPurchaseDate())
                .eqIfPresent(PurchaseInOrderDO::getSupplier, reqVO.getSupplier())
                .eqIfPresent(PurchaseInOrderDO::getDocumentStatus, reqVO.getDocumentStatus())
                .eqIfPresent(PurchaseInOrderDO::getPurchasingOrganization, reqVO.getPurchasingOrganization())
                .eqIfPresent(PurchaseInOrderDO::getCloseStatus, reqVO.getCloseStatus())
                .eqIfPresent(PurchaseInOrderDO::getMaterialCode, reqVO.getMaterialCode())
                .likeIfPresent(PurchaseInOrderDO::getMaterialName, reqVO.getMaterialName())
                .eqIfPresent(PurchaseInOrderDO::getMaterialDescription, reqVO.getMaterialDescription())
                .eqIfPresent(PurchaseInOrderDO::getPurchaseUnit, reqVO.getPurchaseUnit())
                .eqIfPresent(PurchaseInOrderDO::getPurchaseQuantity, reqVO.getPurchaseQuantity())
                .betweenIfPresent(PurchaseInOrderDO::getDeliveryDate, reqVO.getDeliveryDate())
                .eqIfPresent(PurchaseInOrderDO::getIsGift, reqVO.getIsGift())
                .eqIfPresent(PurchaseInOrderDO::getBusinessClosed, reqVO.getBusinessClosed())
                .eqIfPresent(PurchaseInOrderDO::getAccumulatedReceiptQuantity, reqVO.getAccumulatedReceiptQuantity())
                .eqIfPresent(PurchaseInOrderDO::getRemainingReceiptQuantity, reqVO.getRemainingReceiptQuantity())
                .eqIfPresent(PurchaseInOrderDO::getAccumulatedStockInQuantity, reqVO.getAccumulatedStockInQuantity())
                .eqIfPresent(PurchaseInOrderDO::getRemainingStockInQuantity, reqVO.getRemainingStockInQuantity())
                .eqIfPresent(PurchaseInOrderDO::getAccumulatedReturnQuantity, reqVO.getAccumulatedReturnQuantity())
                .eqIfPresent(PurchaseInOrderDO::getAssociatedQuantity, reqVO.getAssociatedQuantity())
                .eqIfPresent(PurchaseInOrderDO::getPayableQuantity, reqVO.getPayableQuantity())
                .eqIfPresent(PurchaseInOrderDO::getInventoryQuantity, reqVO.getInventoryQuantity())
                .eqIfPresent(PurchaseInOrderDO::getSubcontractingPickSetCount, reqVO.getSubcontractingPickSetCount())
                .orderByDesc(PurchaseInOrderDO::getId));
    }

}