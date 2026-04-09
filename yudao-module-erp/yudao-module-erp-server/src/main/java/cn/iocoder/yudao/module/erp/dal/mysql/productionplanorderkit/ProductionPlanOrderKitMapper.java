package cn.iocoder.yudao.module.erp.dal.mysql.productionplanorderkit;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.erp.dal.dataobject.productionplanorderkit.ProductionPlanOrderKitDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.erp.controller.admin.productionplanorderkit.vo.*;

/**
 * 生产计划单齐套 Mapper
 *
 * @author 星汉管理员
 */
@Mapper
public interface ProductionPlanOrderKitMapper extends BaseMapperX<ProductionPlanOrderKitDO> {

    default PageResult<ProductionPlanOrderKitDO> selectPage(ProductionPlanOrderKitPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ProductionPlanOrderKitDO>()
                .eqIfPresent(ProductionPlanOrderKitDO::getPlanOrderId, reqVO.getPlanOrderId())
                .eqIfPresent(ProductionPlanOrderKitDO::getProductionPlanNo, reqVO.getProductionPlanNo())
                .eqIfPresent(ProductionPlanOrderKitDO::getOrderNo, reqVO.getOrderNo())
                .eqIfPresent(ProductionPlanOrderKitDO::getMaterialCode, reqVO.getMaterialCode())
                .likeIfPresent(ProductionPlanOrderKitDO::getMaterialName, reqVO.getMaterialName())
                .eqIfPresent(ProductionPlanOrderKitDO::getSpecModel, reqVO.getSpecModel())
                .eqIfPresent(ProductionPlanOrderKitDO::getKittedQty, reqVO.getKittedQty())
                .betweenIfPresent(ProductionPlanOrderKitDO::getKittedTime, reqVO.getKittedTime())
                .eqIfPresent(ProductionPlanOrderKitDO::getStatus, reqVO.getStatus())
                .eqIfPresent(ProductionPlanOrderKitDO::getRemark, reqVO.getRemark())
                .betweenIfPresent(ProductionPlanOrderKitDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(ProductionPlanOrderKitDO::getId));
    }

}