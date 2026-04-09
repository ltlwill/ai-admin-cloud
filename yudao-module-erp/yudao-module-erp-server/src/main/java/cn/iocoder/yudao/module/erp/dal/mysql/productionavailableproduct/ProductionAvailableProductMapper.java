package cn.iocoder.yudao.module.erp.dal.mysql.productionavailableproduct;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.erp.dal.dataobject.productionavailableproduct.ProductionAvailableProductDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.erp.controller.admin.productionavailableproduct.vo.*;

/**
 * 生产线可生产产品 Mapper
 *
 * @author 星汉管理员
 */
@Mapper
public interface ProductionAvailableProductMapper extends BaseMapperX<ProductionAvailableProductDO> {

    default PageResult<ProductionAvailableProductDO> selectPage(ProductionAvailableProductPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ProductionAvailableProductDO>()
                .eqIfPresent(ProductionAvailableProductDO::getMaterialCode, reqVO.getMaterialCode())
                .likeIfPresent(ProductionAvailableProductDO::getModelName, reqVO.getModelName())
                .eqIfPresent(ProductionAvailableProductDO::getShopFloorId, reqVO.getShopFloorId())
                .eqIfPresent(ProductionAvailableProductDO::getProduceLineId, reqVO.getProduceLineId())
                .eqIfPresent(ProductionAvailableProductDO::getProduceLineCode, reqVO.getProduceLineCode())
                .eqIfPresent(ProductionAvailableProductDO::getStatus, reqVO.getStatus())
                .eqIfPresent(ProductionAvailableProductDO::getRemark, reqVO.getRemark())
                .betweenIfPresent(ProductionAvailableProductDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(ProductionAvailableProductDO::getId));
    }

}