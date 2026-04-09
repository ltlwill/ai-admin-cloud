package cn.iocoder.yudao.module.erp.dal.mysql.purchaserequisition;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.erp.dal.dataobject.purchaserequisition.PurchaseRequisitionDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.erp.controller.admin.purchaserequisition.vo.*;

/**
 * 采购申请单 Mapper
 *
 * @author 星汉管理员
 */
@Mapper
public interface PurchaseRequisitionMapper extends BaseMapperX<PurchaseRequisitionDO> {

    default PageResult<PurchaseRequisitionDO> selectPage(PurchaseRequisitionPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<PurchaseRequisitionDO>()
                .eqIfPresent(PurchaseRequisitionDO::getDemandOrganization, reqVO.getDemandOrganization())
                .eqIfPresent(PurchaseRequisitionDO::getMaterialCode, reqVO.getMaterialCode())
                .likeIfPresent(PurchaseRequisitionDO::getMaterialName, reqVO.getMaterialName())
                .eqIfPresent(PurchaseRequisitionDO::getSpecificationModel, reqVO.getSpecificationModel())
                .eqIfPresent(PurchaseRequisitionDO::getApplyingUnit, reqVO.getApplyingUnit())
                .eqIfPresent(PurchaseRequisitionDO::getApplicationQuantity, reqVO.getApplicationQuantity())
                .eqIfPresent(PurchaseRequisitionDO::getApprovedQuantity, reqVO.getApprovedQuantity())
                .betweenIfPresent(PurchaseRequisitionDO::getArrivalDate, reqVO.getArrivalDate())
                .eqIfPresent(PurchaseRequisitionDO::getPurchasingOrganization, reqVO.getPurchasingOrganization())
                .eqIfPresent(PurchaseRequisitionDO::getSuggestedSupplier, reqVO.getSuggestedSupplier())
                .eqIfPresent(PurchaseRequisitionDO::getReceivingOrganization, reqVO.getReceivingOrganization())
                .eqIfPresent(PurchaseRequisitionDO::getInventoryUnit, reqVO.getInventoryUnit())
                .eqIfPresent(PurchaseRequisitionDO::getInventoryUnitQuantity, reqVO.getInventoryUnitQuantity())
                .eqIfPresent(PurchaseRequisitionDO::getRemarks, reqVO.getRemarks())
                .eqIfPresent(PurchaseRequisitionDO::getDemandDepartment, reqVO.getDemandDepartment())
                .eqIfPresent(PurchaseRequisitionDO::getImmediateInventory, reqVO.getImmediateInventory())
                .eqIfPresent(PurchaseRequisitionDO::getProject, reqVO.getProject())
                .eqIfPresent(PurchaseRequisitionDO::getSupplierMaterialCode, reqVO.getSupplierMaterialCode())
                .likeIfPresent(PurchaseRequisitionDO::getSupplierMaterialName, reqVO.getSupplierMaterialName())
                .eqIfPresent(PurchaseRequisitionDO::getMaterialAddress, reqVO.getMaterialAddress())
                .orderByDesc(PurchaseRequisitionDO::getId));
    }

}