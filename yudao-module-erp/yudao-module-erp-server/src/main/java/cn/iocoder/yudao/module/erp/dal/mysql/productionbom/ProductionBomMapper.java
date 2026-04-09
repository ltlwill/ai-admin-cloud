package cn.iocoder.yudao.module.erp.dal.mysql.productionbom;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.erp.dal.dataobject.productionbom.ProductionBomDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.erp.controller.admin.productionbom.vo.*;

/**
 * 生产用料清单 Mapper
 *
 * @author 星汉管理员
 */
@Mapper
public interface ProductionBomMapper extends BaseMapperX<ProductionBomDO> {

    default PageResult<ProductionBomDO> selectPage(ProductionBomPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ProductionBomDO>()
                .eqIfPresent(ProductionBomDO::getDocumentNo, reqVO.getDocumentNo())
                .eqIfPresent(ProductionBomDO::getProductCode, reqVO.getProductCode())
                .eqIfPresent(ProductionBomDO::getProductionOrderNo, reqVO.getProductionOrderNo())
                .eqIfPresent(ProductionBomDO::getProductionOrderLineNo, reqVO.getProductionOrderLineNo())
                .eqIfPresent(ProductionBomDO::getProductionOrderStatus, reqVO.getProductionOrderStatus())
                .eqIfPresent(ProductionBomDO::getSubItemMaterialCode, reqVO.getSubItemMaterialCode())
                .likeIfPresent(ProductionBomDO::getSubItemMaterialName, reqVO.getSubItemMaterialName())
                .eqIfPresent(ProductionBomDO::getSpecificationModel, reqVO.getSpecificationModel())
                .eqIfPresent(ProductionBomDO::getSubItemType, reqVO.getSubItemType())
                .eqIfPresent(ProductionBomDO::getNumerator, reqVO.getNumerator())
                .eqIfPresent(ProductionBomDO::getDenominator, reqVO.getDenominator())
                .eqIfPresent(ProductionBomDO::getSubItemUnit, reqVO.getSubItemUnit())
                .eqIfPresent(ProductionBomDO::getPlannedIssueQuantity, reqVO.getPlannedIssueQuantity())
                .eqIfPresent(ProductionBomDO::getIssuedQuantity, reqVO.getIssuedQuantity())
                .eqIfPresent(ProductionBomDO::getDocumentStatus, reqVO.getDocumentStatus())
                .eqIfPresent(ProductionBomDO::getMaterialSupplyMethod, reqVO.getMaterialSupplyMethod())
                .eqIfPresent(ProductionBomDO::getUnissuedQuantity, reqVO.getUnissuedQuantity())
                .orderByDesc(ProductionBomDO::getId));
    }

}