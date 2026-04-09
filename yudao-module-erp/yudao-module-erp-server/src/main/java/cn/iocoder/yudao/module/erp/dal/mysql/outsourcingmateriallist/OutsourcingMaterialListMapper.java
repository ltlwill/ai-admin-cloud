package cn.iocoder.yudao.module.erp.dal.mysql.outsourcingmateriallist;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.erp.dal.dataobject.outsourcingmateriallist.OutsourcingMaterialListDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.erp.controller.admin.outsourcingmateriallist.vo.*;

/**
 * 委外用料清单 Mapper
 *
 * @author 星汉管理员
 */
@Mapper
public interface OutsourcingMaterialListMapper extends BaseMapperX<OutsourcingMaterialListDO> {

    default PageResult<OutsourcingMaterialListDO> selectPage(OutsourcingMaterialListPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<OutsourcingMaterialListDO>()
                .eqIfPresent(OutsourcingMaterialListDO::getNo, reqVO.getNo())
                .eqIfPresent(OutsourcingMaterialListDO::getProductCode, reqVO.getProductCode())
                .eqIfPresent(OutsourcingMaterialListDO::getOutOrderNo, reqVO.getOutOrderNo())
                .eqIfPresent(OutsourcingMaterialListDO::getOutOrderLineNo, reqVO.getOutOrderLineNo())
                .eqIfPresent(OutsourcingMaterialListDO::getOutOrderStatus, reqVO.getOutOrderStatus())
                .eqIfPresent(OutsourcingMaterialListDO::getSubItemMaterialCode, reqVO.getSubItemMaterialCode())
                .likeIfPresent(OutsourcingMaterialListDO::getSubItemMaterialName, reqVO.getSubItemMaterialName())
                .eqIfPresent(OutsourcingMaterialListDO::getSpecModel, reqVO.getSpecModel())
                .eqIfPresent(OutsourcingMaterialListDO::getSubItemType, reqVO.getSubItemType())
                .eqIfPresent(OutsourcingMaterialListDO::getSubItemUnit, reqVO.getSubItemUnit())
                .eqIfPresent(OutsourcingMaterialListDO::getRequiredQuantity, reqVO.getRequiredQuantity())
                .eqIfPresent(OutsourcingMaterialListDO::getIssuedQuantity, reqVO.getIssuedQuantity())
                .eqIfPresent(OutsourcingMaterialListDO::getDocumentStatus, reqVO.getDocumentStatus())
                .orderByDesc(OutsourcingMaterialListDO::getId));
    }

}