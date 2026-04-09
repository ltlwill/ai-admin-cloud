package cn.iocoder.yudao.module.erp.dal.postresql.mes;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.datasource.core.enums.DataSourceEnum;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.erp.controller.admin.mes.vo.WorkInProgressProductPageReqVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.mes.WorkInProgressProductViewDO;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 *
 */
@Mapper
@DS(DataSourceEnum.MES)
public interface WorkInProgressProductViewMapper extends BaseMapperX<WorkInProgressProductViewDO> {

    default PageResult<WorkInProgressProductViewDO> selectPage(WorkInProgressProductPageReqVO reqVO){
        return selectPage(reqVO, new LambdaQueryWrapperX<WorkInProgressProductViewDO>()
                .eqIfPresent(WorkInProgressProductViewDO::getRcardNo, reqVO.getRcardNo())
                .eqIfPresent(WorkInProgressProductViewDO::getOrderNo, reqVO.getOrderNo())
                .eqIfPresent(WorkInProgressProductViewDO::getMaterialSpec, reqVO.getMaterialSpec())
                .eqIfPresent(WorkInProgressProductViewDO::getProductCode, reqVO.getProductCode())
                .eqIfPresent(WorkInProgressProductViewDO::getRouteState, reqVO.getRouteState())
                .eqIfPresent(WorkInProgressProductViewDO::getProductState, reqVO.getProductState())
                .eqIfPresent(WorkInProgressProductViewDO::getRcardState, reqVO.getRcardState())
                .eqIfPresent(WorkInProgressProductViewDO::getLastStepCode, reqVO.getLastStepCode())
                .eqIfPresent(WorkInProgressProductViewDO::getNextStepCode, reqVO.getNextStepCode())
                .eqIfPresent(WorkInProgressProductViewDO::getLastMoveinTime, reqVO.getLastMoveinTime())
                .eqIfPresent(WorkInProgressProductViewDO::getLastMoveoutTime, reqVO.getLastMoveoutTime())
                .eqIfPresent(WorkInProgressProductViewDO::getChipsQty, reqVO.getChipsQty())
                .eqIfPresent(WorkInProgressProductViewDO::getProductModel, reqVO.getProductModel())
                .eqIfPresent(WorkInProgressProductViewDO::getProductDesc, reqVO.getProductDesc())
                .eqIfPresent(WorkInProgressProductViewDO::getProdFamilyCode, reqVO.getProdFamilyCode())
                .eqIfPresent(WorkInProgressProductViewDO::getProdFamilyDesc, reqVO.getProdFamilyDesc())
                .eqIfPresent(WorkInProgressProductViewDO::getProcedureCode, reqVO.getProcedureCode())
                .eqIfPresent(WorkInProgressProductViewDO::getProcedureDesc, reqVO.getProcedureDesc())
                .eqIfPresent(WorkInProgressProductViewDO::getWorkshopCode, reqVO.getWorkshopCode())
                .eqIfPresent(WorkInProgressProductViewDO::getLocationCode, reqVO.getLocationCode())
                .eqIfPresent(WorkInProgressProductViewDO::getWorklineCode, reqVO.getWorklineCode())
                .eqIfPresent(WorkInProgressProductViewDO::getErpMaterialId, reqVO.getErpMaterialId())
                .eqIfPresent(WorkInProgressProductViewDO::getMaterialShortCode, reqVO.getMaterialShortCode())
                .eqIfPresent(WorkInProgressProductViewDO::getMaterialCode, reqVO.getMaterialCode())
                .eqIfPresent(WorkInProgressProductViewDO::getMaterialNameEng, reqVO.getMaterialNameEng())
                .eqIfPresent(WorkInProgressProductViewDO::getMaterialDesc, reqVO.getMaterialDesc())
                .eqIfPresent(WorkInProgressProductViewDO::getMaterialName, reqVO.getMaterialName())
                .eqIfPresent(WorkInProgressProductViewDO::getMaterialModel, reqVO.getMaterialModel())
                .eqIfPresent(WorkInProgressProductViewDO::getMaterialUnit, reqVO.getMaterialUnit())
                .eqIfPresent(WorkInProgressProductViewDO::getMaterialType, reqVO.getMaterialType())
                .orderByDesc(WorkInProgressProductViewDO::getProcedureDesc));
    }

    PageResult<WorkInProgressProductViewDO> selectPageFromView(WorkInProgressProductPageReqVO reqVO);

    List<WorkInProgressProductViewDO> selectListWithPageInfo(
            @Param("reqVO") WorkInProgressProductViewDO reqVO,
            @Param("pageNo")int pageNo,@Param("pageSize")int pageSize,
            @Param("offset")int offset);
}
