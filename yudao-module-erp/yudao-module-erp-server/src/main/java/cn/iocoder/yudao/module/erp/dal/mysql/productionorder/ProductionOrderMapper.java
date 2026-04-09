package cn.iocoder.yudao.module.erp.dal.mysql.productionorder;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.erp.dal.dataobject.productionorder.ProductionOrderDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.erp.controller.admin.productionorder.vo.*;

/**
 * 生产列 Mapper
 *
 * @author 星汉管理员
 */
@Mapper
public interface ProductionOrderMapper extends BaseMapperX<ProductionOrderDO> {

    default PageResult<ProductionOrderDO> selectPage(ProductionOrderPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ProductionOrderDO>()
                .eqIfPresent(ProductionOrderDO::getNo, reqVO.getNo())
                .betweenIfPresent(ProductionOrderDO::getOrderTime, reqVO.getOrderTime())
                .eqIfPresent(ProductionOrderDO::getApprovalStatus, reqVO.getApprovalStatus())
                .eqIfPresent(ProductionOrderDO::getSummary, reqVO.getSummary())
                .eqIfPresent(ProductionOrderDO::getKingCreator, reqVO.getKingCreator())
                .eqIfPresent(ProductionOrderDO::getMaterialCode, reqVO.getMaterialCode())
                .likeIfPresent(ProductionOrderDO::getMaterialName, reqVO.getMaterialName())
                .eqIfPresent(ProductionOrderDO::getSpecModel, reqVO.getSpecModel())
                .eqIfPresent(ProductionOrderDO::getWorkshop, reqVO.getWorkshop())
                .eqIfPresent(ProductionOrderDO::getProductLine, reqVO.getProductLine())
                .eqIfPresent(ProductionOrderDO::getUnit, reqVO.getUnit())
                .eqIfPresent(ProductionOrderDO::getQuantity, reqVO.getQuantity())
                .eqIfPresent(ProductionOrderDO::getBusinessStatus, reqVO.getBusinessStatus())
                .betweenIfPresent(ProductionOrderDO::getReleasedDate, reqVO.getReleasedDate())
                .betweenIfPresent(ProductionOrderDO::getPlanWorkDate, reqVO.getPlanWorkDate())
                .eqIfPresent(ProductionOrderDO::getNotInStockQty, reqVO.getNotInStockQty())
                .eqIfPresent(ProductionOrderDO::getInStockQty, reqVO.getInStockQty())
                .eqIfPresent(ProductionOrderDO::getMaterialStatus, reqVO.getMaterialStatus())
                .eqIfPresent(ProductionOrderDO::getPlmLifecycle, reqVO.getPlmLifecycle())
                .orderByDesc(ProductionOrderDO::getId));
    }

}