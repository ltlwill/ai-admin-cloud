package cn.iocoder.yudao.module.erp.dal.mysql.product;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.erp.controller.admin.product.vo.product.ErpProductPageReqVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.product.ErpProductDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * ERP 产品 Mapper
 *
 * @author 星汉管理员
 */
@Mapper
public interface ErpProductMapper extends BaseMapperX<ErpProductDO> {

    default PageResult<ErpProductDO> selectPage(ErpProductPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ErpProductDO>()
                .likeIfPresent(ErpProductDO::getName, reqVO.getName())
                .eqIfPresent(ErpProductDO::getBarCode, reqVO.getBarCode())
                .eqIfPresent(ErpProductDO::getCategoryId, reqVO.getCategoryId())
                .eqIfPresent(ErpProductDO::getUnitId, reqVO.getUnitId())
                .eqIfPresent(ErpProductDO::getStatus, reqVO.getStatus())
                .eqIfPresent(ErpProductDO::getStandard, reqVO.getStandard())
                .eqIfPresent(ErpProductDO::getRemark, reqVO.getRemark())
                .eqIfPresent(ErpProductDO::getExpiryDay, reqVO.getExpiryDay())
                .eqIfPresent(ErpProductDO::getWeight, reqVO.getWeight())
                .eqIfPresent(ErpProductDO::getPurchasePrice, reqVO.getPurchasePrice())
                .eqIfPresent(ErpProductDO::getSalePrice, reqVO.getSalePrice())
                .eqIfPresent(ErpProductDO::getMinPrice, reqVO.getMinPrice())
                .betweenIfPresent(ErpProductDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(ErpProductDO::getMaterialCode, reqVO.getMaterialCode())
                .eqIfPresent(ErpProductDO::getChipChannels, reqVO.getChipChannels())
                .eqIfPresent(ErpProductDO::getShellType, reqVO.getShellType())
                .eqIfPresent(ErpProductDO::getWorkshop, reqVO.getWorkshop())
                .eqIfPresent(ErpProductDO::getChipType, reqVO.getChipType())
                .eqIfPresent(ErpProductDO::getSeries, reqVO.getSeries())
                .eqIfPresent(ErpProductDO::getProductSeries, reqVO.getProductSeries())
                .orderByDesc(ErpProductDO::getId));
    }

    default Long selectCountByCategoryId(Long categoryId) {
        return selectCount(ErpProductDO::getCategoryId, categoryId);
    }

    default Long selectCountByUnitId(Long unitId) {
        return selectCount(ErpProductDO::getUnitId, unitId);
    }

    default List<ErpProductDO> selectListByStatus(Integer status) {
        return selectList(ErpProductDO::getStatus, status);
    }
}