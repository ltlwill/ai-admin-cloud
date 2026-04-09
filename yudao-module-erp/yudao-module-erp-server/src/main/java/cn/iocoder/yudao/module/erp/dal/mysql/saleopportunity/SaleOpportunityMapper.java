package cn.iocoder.yudao.module.erp.dal.mysql.saleopportunity;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.erp.controller.admin.saleopportunityscore.vo.SaleOpportunityScorePageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.saleopportunityscore.vo.SaleOpportunityScoreReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.saleopportunityscore.vo.SaleOpportunityScoreRespVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.saleopportunity.SaleOpportunityDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.erp.controller.admin.saleopportunity.vo.*;
import org.apache.ibatis.annotations.Param;

/**
 * 销售机会 Mapper
 *
 * @author 星汉管理员
 */
@Mapper
public interface SaleOpportunityMapper extends BaseMapperX<SaleOpportunityDO> {

    default PageResult<SaleOpportunityDO> selectPage(SaleOpportunityPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<SaleOpportunityDO>()
                .eqIfPresent(SaleOpportunityDO::getCode, reqVO.getCode())
                .likeIfPresent(SaleOpportunityDO::getName, reqVO.getName())
                .eqIfPresent(SaleOpportunityDO::getMoney, reqVO.getMoney())
                .eqIfPresent(SaleOpportunityDO::getCurrency, reqVO.getCurrency())
                .eqIfPresent(SaleOpportunityDO::getCustomerCode, reqVO.getCustomerCode())
                .likeIfPresent(SaleOpportunityDO::getCustomerName, reqVO.getCustomerName())
                .betweenIfPresent(SaleOpportunityDO::getCloseDate, reqVO.getCloseDate())
                .eqIfPresent(SaleOpportunityDO::getSaleStag, reqVO.getSaleStag())
                .likeIfPresent(SaleOpportunityDO::getOwnerName, reqVO.getOwnerName())
                .likeIfPresent(SaleOpportunityDO::getDepartName, reqVO.getDepartName())
                .eqIfPresent(SaleOpportunityDO::getApprovalStatus, reqVO.getApprovalStatus())
                .eqIfPresent(SaleOpportunityDO::getOpportunityStatus, reqVO.getOpportunityStatus())
                .eqIfPresent(SaleOpportunityDO::getComment, reqVO.getComment())
                .eqIfPresent(SaleOpportunityDO::getSpecModel, reqVO.getSpecModel())
                .eqIfPresent(SaleOpportunityDO::getStageUpdatedAt, reqVO.getStageUpdatedAt())
                .eqIfPresent(SaleOpportunityDO::getCreatedBy, reqVO.getCreatedBy())
                .eqIfPresent(SaleOpportunityDO::getCreatedAt, reqVO.getCreatedAt())
                .eqIfPresent(SaleOpportunityDO::getUpdatedBy, reqVO.getUpdatedBy())
                .eqIfPresent(SaleOpportunityDO::getUpdatedAt, reqVO.getUpdatedAt())
                .eqIfPresent(SaleOpportunityDO::getProduct, reqVO.getProduct())
                .eqIfPresent(SaleOpportunityDO::getBizType, reqVO.getBizType())
                .eqIfPresent(SaleOpportunityDO::getEstimatedAnnualDemand, reqVO.getEstimatedAnnualDemand())
                .eqIfPresent(SaleOpportunityDO::getRequiredQty, reqVO.getRequiredQty())
                .eqIfPresent(SaleOpportunityDO::getCompetitorCurrentStatus, reqVO.getCompetitorCurrentStatus())
                .eqIfPresent(SaleOpportunityDO::getPurposeOrReason, reqVO.getPurposeOrReason())
                .eqIfPresent(SaleOpportunityDO::getProductType, reqVO.getProductType())
                .eqIfPresent(SaleOpportunityDO::getRndFeedbackOutputContent, reqVO.getRndFeedbackOutputContent())
                .eqIfPresent(SaleOpportunityDO::getExpectedOutputContent, reqVO.getExpectedOutputContent())
                .betweenIfPresent(SaleOpportunityDO::getExpectedTime, reqVO.getExpectedTime())
                .eqIfPresent(SaleOpportunityDO::getApplicationField, reqVO.getApplicationField())
                .eqIfPresent(SaleOpportunityDO::getProjectLevel, reqVO.getProjectLevel())
                .eqIfPresent(SaleOpportunityDO::getWinRate, reqVO.getWinRate())
                .eqIfPresent(SaleOpportunityDO::getWinReason, reqVO.getWinReason())
                .eqIfPresent(SaleOpportunityDO::getWinReasonDesc, reqVO.getWinReasonDesc())
                .eqIfPresent(SaleOpportunityDO::getLoseStage, reqVO.getLoseStage())
                .eqIfPresent(SaleOpportunityDO::getLoseReason, reqVO.getLoseReason())
                .eqIfPresent(SaleOpportunityDO::getLoseReasonDesc, reqVO.getLoseReasonDesc())
                .eqIfPresent(SaleOpportunityDO::getStageCategory, reqVO.getStageCategory())
                .eqIfPresent(SaleOpportunityDO::getLockStatus, reqVO.getLockStatus())
                .eqIfPresent(SaleOpportunityDO::getSalesLead, reqVO.getSalesLead())
                .eqIfPresent(SaleOpportunityDO::getCustomerUsageMethod, reqVO.getCustomerUsageMethod())
                .eqIfPresent(SaleOpportunityDO::getCustomerProfile, reqVO.getCustomerProfile())
                .eqIfPresent(SaleOpportunityDO::getCustomerReqNa, reqVO.getCustomerReqNa())
                .eqIfPresent(SaleOpportunityDO::getCustomerReqLightSpot, reqVO.getCustomerReqLightSpot())
                .eqIfPresent(SaleOpportunityDO::getCustomerReqPhoEffic, reqVO.getCustomerReqPhoEffic())
                .eqIfPresent(SaleOpportunityDO::getCustomerReqFiberDiameter, reqVO.getCustomerReqFiberDiameter())
                .eqIfPresent(SaleOpportunityDO::getCustomerReqFiberLength, reqVO.getCustomerReqFiberLength())
                .eqIfPresent(SaleOpportunityDO::getCustomerReqPower, reqVO.getCustomerReqPower())
                .eqIfPresent(SaleOpportunityDO::getCustomerReqHalfHeight, reqVO.getCustomerReqHalfHeight())
                .eqIfPresent(SaleOpportunityDO::getCustomerReqDimensions, reqVO.getCustomerReqDimensions())
                .eqIfPresent(SaleOpportunityDO::getCustomerReqWaveLocked, reqVO.getCustomerReqWaveLocked())
                .eqIfPresent(SaleOpportunityDO::getCustomerReqWaveLength, reqVO.getCustomerReqWaveLength())
                .eqIfPresent(SaleOpportunityDO::getCustomerReqVoltage, reqVO.getCustomerReqVoltage())
                .eqIfPresent(SaleOpportunityDO::getCustomerReqCurrent, reqVO.getCustomerReqCurrent())
                .eqIfPresent(SaleOpportunityDO::getCustomerReqOutputType, reqVO.getCustomerReqOutputType())
                .eqIfPresent(SaleOpportunityDO::getCustomerReqWeight, reqVO.getCustomerReqWeight())
                .eqIfPresent(SaleOpportunityDO::getCustomerReqTempRange, reqVO.getCustomerReqTempRange())
                .eqIfPresent(SaleOpportunityDO::getTechEvalReqNa, reqVO.getTechEvalReqNa())
                .eqIfPresent(SaleOpportunityDO::getTechEvalLightSpot, reqVO.getTechEvalLightSpot())
                .eqIfPresent(SaleOpportunityDO::getTechEvalPhoEffic, reqVO.getTechEvalPhoEffic())
                .eqIfPresent(SaleOpportunityDO::getTechEvalFiberDiameter, reqVO.getTechEvalFiberDiameter())
                .eqIfPresent(SaleOpportunityDO::getTechEvalFiberLength, reqVO.getTechEvalFiberLength())
                .eqIfPresent(SaleOpportunityDO::getTechEvalPower, reqVO.getTechEvalPower())
                .eqIfPresent(SaleOpportunityDO::getTechEvalHalfHeight, reqVO.getTechEvalHalfHeight())
                .eqIfPresent(SaleOpportunityDO::getTechEvalDimensions, reqVO.getTechEvalDimensions())
                .eqIfPresent(SaleOpportunityDO::getTechEvalWaveLocked, reqVO.getTechEvalWaveLocked())
                .eqIfPresent(SaleOpportunityDO::getTechEvalWaveLength, reqVO.getTechEvalWaveLength())
                .eqIfPresent(SaleOpportunityDO::getTechEvalVoltage, reqVO.getTechEvalVoltage())
                .eqIfPresent(SaleOpportunityDO::getTechEvalCurrent, reqVO.getTechEvalCurrent())
                .eqIfPresent(SaleOpportunityDO::getTechEvalOutputType, reqVO.getTechEvalOutputType())
                .eqIfPresent(SaleOpportunityDO::getTechEvalWeight, reqVO.getTechEvalWeight())
                .eqIfPresent(SaleOpportunityDO::getTechEvalTempRange, reqVO.getTechEvalTempRange())
                .eqIfPresent(SaleOpportunityDO::getTechEvalAntiRefBand, reqVO.getTechEvalAntiRefBand())
                .eqIfPresent(SaleOpportunityDO::getOpticalPublisherId, reqVO.getOpticalPublisherId())
                .likeIfPresent(SaleOpportunityDO::getOpticalPublisherName, reqVO.getOpticalPublisherName())
                .betweenIfPresent(SaleOpportunityDO::getOpticalPublishTime, reqVO.getOpticalPublishTime())
                .eqIfPresent(SaleOpportunityDO::getOpticalReceiverId, reqVO.getOpticalReceiverId())
                .likeIfPresent(SaleOpportunityDO::getOpticalReceiverName, reqVO.getOpticalReceiverName())
                .betweenIfPresent(SaleOpportunityDO::getOpticalReceiveTime, reqVO.getOpticalReceiveTime())
                .eqIfPresent(SaleOpportunityDO::getOpticalRdStatus, reqVO.getOpticalRdStatus())
                .betweenIfPresent(SaleOpportunityDO::getOpticalRdEndTime, reqVO.getOpticalRdEndTime())
                .eqIfPresent(SaleOpportunityDO::getMechanicalPublisherId, reqVO.getMechanicalPublisherId())
                .likeIfPresent(SaleOpportunityDO::getMechanicalPublisherName, reqVO.getMechanicalPublisherName())
                .betweenIfPresent(SaleOpportunityDO::getMechanicalPublishTime, reqVO.getMechanicalPublishTime())
                .eqIfPresent(SaleOpportunityDO::getMechanicalReceiverId, reqVO.getMechanicalReceiverId())
                .likeIfPresent(SaleOpportunityDO::getMechanicalReceiverName, reqVO.getMechanicalReceiverName())
                .betweenIfPresent(SaleOpportunityDO::getMechanicalReceiveTime, reqVO.getMechanicalReceiveTime())
                .eqIfPresent(SaleOpportunityDO::getMechanicalRdStatus, reqVO.getMechanicalRdStatus())
                .betweenIfPresent(SaleOpportunityDO::getMechanicalRdEndTime, reqVO.getMechanicalRdEndTime())
                .eqIfPresent(SaleOpportunityDO::getStatus, reqVO.getStatus())
                .eqIfPresent(SaleOpportunityDO::getRemark, reqVO.getRemark())
                .betweenIfPresent(SaleOpportunityDO::getCreateTime, reqVO.getCreateTime())
//                .orderByDesc(SaleOpportunityDO::getId)
        );
    }

    List<SaleOpportunityDO> selectPageByCustom(SaleOpportunityPageReqVO reqVO);

    long selectCountByCustom(SaleOpportunityPageReqVO reqVO);

     /**
      * @description: 抢单总分排名统计
      * @param:
      * @return:
      * @author xiehuigang
      * @date: 2025/8/29 17:08
      */
    List<SaleOpportunityScoreRespVO> qyOpticsEngineerScoreRanking(SaleOpportunityScoreReqVO reqVO);

    List<SaleOpportunityDO> selectStatisticsData();

    List<SaleOpportunityStatisticsDataVO> statisticsData();

    List<Long> selectWaitingSyncPlmProjectIds();

    List<Long> selectNotSyncPlmProjectIds();

    String getSystemUserNameById(@Param("id") String id);
}