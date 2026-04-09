package cn.iocoder.yudao.module.erp.dal.postresql.mes;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.erp.controller.admin.mes.vo.WipSummaryPageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.mes.vo.WipSummaryRespVO;
import cn.iocoder.yudao.module.erp.controller.admin.mes.vo.WorkInProgressProductPageReqVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.mes.WorkInProgressProductDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * MES在制品 DAO
 */
@Mapper
public interface WorkInProgressProductMapper extends BaseMapperX<WorkInProgressProductDO> {

    default PageResult<WorkInProgressProductDO> selectPage(WorkInProgressProductPageReqVO reqVO){
        return selectPage(reqVO, createDefaultLambdaQueryWrapper(reqVO));
    }

    default List<WorkInProgressProductDO> selectList(WorkInProgressProductPageReqVO reqVO){
        return selectList(createDefaultLambdaQueryWrapper(reqVO));
    }

    default long selectCount(WorkInProgressProductPageReqVO reqVO){
        return selectCount(createDefaultLambdaQueryWrapper(reqVO));
    }

    default LambdaQueryWrapperX createDefaultLambdaQueryWrapper(WorkInProgressProductPageReqVO reqVO){
        return new LambdaQueryWrapperX<WorkInProgressProductDO>()
                .eqIfPresent(WorkInProgressProductDO::getBatchNo, reqVO.getBatchNo())
                .eqIfPresent(WorkInProgressProductDO::getRcardNo, reqVO.getRcardNo())
                .eqIfPresent(WorkInProgressProductDO::getOrderNo, reqVO.getOrderNo())
                .eqIfPresent(WorkInProgressProductDO::getMaterialSpec, reqVO.getMaterialSpec())
                .eqIfPresent(WorkInProgressProductDO::getProductCode, reqVO.getProductCode())
                .eqIfPresent(WorkInProgressProductDO::getRouteState, reqVO.getRouteState())
                .eqIfPresent(WorkInProgressProductDO::getProductState, reqVO.getProductState())
                .eqIfPresent(WorkInProgressProductDO::getRcardState, reqVO.getRcardState())
                .eqIfPresent(WorkInProgressProductDO::getLastStepCode, reqVO.getLastStepCode())
                .eqIfPresent(WorkInProgressProductDO::getNextStepCode, reqVO.getNextStepCode())
                .eqIfPresent(WorkInProgressProductDO::getLastMoveinTime, reqVO.getLastMoveinTime())
                .eqIfPresent(WorkInProgressProductDO::getLastMoveoutTime, reqVO.getLastMoveoutTime())
                .eqIfPresent(WorkInProgressProductDO::getChipsQty, reqVO.getChipsQty())
                .eqIfPresent(WorkInProgressProductDO::getProductModel, reqVO.getProductModel())
                .eqIfPresent(WorkInProgressProductDO::getProductDesc, reqVO.getProductDesc())
                .eqIfPresent(WorkInProgressProductDO::getProdFamilyCode, reqVO.getProdFamilyCode())
                .eqIfPresent(WorkInProgressProductDO::getProdFamilyDesc, reqVO.getProdFamilyDesc())
                .eqIfPresent(WorkInProgressProductDO::getProcedureCode, reqVO.getProcedureCode())
                .eqIfPresent(WorkInProgressProductDO::getProcedureDesc, reqVO.getProcedureDesc())
                .eqIfPresent(WorkInProgressProductDO::getWorkshopCode, reqVO.getWorkshopCode())
                .eqIfPresent(WorkInProgressProductDO::getLocationCode, reqVO.getLocationCode())
                .eqIfPresent(WorkInProgressProductDO::getWorklineCode, reqVO.getWorklineCode())
                .eqIfPresent(WorkInProgressProductDO::getErpMaterialId, reqVO.getErpMaterialId())
                .eqIfPresent(WorkInProgressProductDO::getMaterialShortCode, reqVO.getMaterialShortCode())
                .eqIfPresent(WorkInProgressProductDO::getMaterialCode, reqVO.getMaterialCode())
                .eqIfPresent(WorkInProgressProductDO::getMaterialNameEng, reqVO.getMaterialNameEng())
                .eqIfPresent(WorkInProgressProductDO::getMaterialDesc, reqVO.getMaterialDesc())
                .eqIfPresent(WorkInProgressProductDO::getMaterialName, reqVO.getMaterialName())
                .eqIfPresent(WorkInProgressProductDO::getMaterialModel, reqVO.getMaterialModel())
                .eqIfPresent(WorkInProgressProductDO::getMaterialUnit, reqVO.getMaterialUnit())
                .eqIfPresent(WorkInProgressProductDO::getMaterialType, reqVO.getMaterialType())
                .eqIfPresent(WorkInProgressProductDO::getStatus, reqVO.getStatus())
                .orderByDesc(WorkInProgressProductDO::getProcedureDesc);
    }

    String selectPrevBatchNo();

    void deleteByBatchNo(@Param("batchNo") String batchNo);

    void updateStatusByBatchNo(@Param("batchNo") String batchNo,@Param("status") Integer status);

     /**
      * @description: 获取在制品wip信息汇总
      * @param:
      * @return:
      * @author xiehuigang
      * @date: 2025/9/18 11:27
      */
    List<WipSummaryRespVO> summaryWip(WipSummaryPageReqVO pageReqVO);
}
