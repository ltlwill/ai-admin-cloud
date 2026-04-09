package cn.iocoder.yudao.module.erp.dal.mysql.rmareturndetail;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.erp.dal.dataobject.rmareturndetail.RmaReturnDetailDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.erp.controller.admin.rmareturndetail.vo.*;

/**
 * RMA客退明细 Mapper
 *
 * @author 星汉管理员
 */
@Mapper
public interface RmaReturnDetailMapper extends BaseMapperX<RmaReturnDetailDO> {

    default PageResult<RmaReturnDetailDO> selectPage(RmaReturnDetailPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<RmaReturnDetailDO>()
                .eqIfPresent(RmaReturnDetailDO::getBillNo, reqVO.getBillNo())
                .eqIfPresent(RmaReturnDetailDO::getSalesStaff, reqVO.getSalesStaff())
                .eqIfPresent(RmaReturnDetailDO::getCustomer, reqVO.getCustomer())
                .eqIfPresent(RmaReturnDetailDO::getStorageLocation, reqVO.getStorageLocation())
                .eqIfPresent(RmaReturnDetailDO::getSpecModel, reqVO.getSpecModel())
                .eqIfPresent(RmaReturnDetailDO::getSn, reqVO.getSn())
                .eqIfPresent(RmaReturnDetailDO::getRmaNo, reqVO.getRmaNo())
                .eqIfPresent(RmaReturnDetailDO::getAppearancePhenomenon, reqVO.getAppearancePhenomenon())
                .eqIfPresent(RmaReturnDetailDO::getCustomerFeedbackFailure, reqVO.getCustomerFeedbackFailure())
                .eqIfPresent(RmaReturnDetailDO::getFailureCategory, reqVO.getFailureCategory())
                .eqIfPresent(RmaReturnDetailDO::getNeedRmaAnalysis, reqVO.getNeedRmaAnalysis())
                .eqIfPresent(RmaReturnDetailDO::getShippingSpecialRequirements, reqVO.getShippingSpecialRequirements())
                .eqIfPresent(RmaReturnDetailDO::getReturnedProductType, reqVO.getReturnedProductType())
                .betweenIfPresent(RmaReturnDetailDO::getReturnDate, reqVO.getReturnDate())
                .betweenIfPresent(RmaReturnDetailDO::getShipmentDate, reqVO.getShipmentDate())
                .eqIfPresent(RmaReturnDetailDO::getNeedPriorityAnalysis, reqVO.getNeedPriorityAnalysis())
                .eqIfPresent(RmaReturnDetailDO::getTrackingNumber, reqVO.getTrackingNumber())
                .likeIfPresent(RmaReturnDetailDO::getCustomerName, reqVO.getCustomerName())
                .eqIfPresent(RmaReturnDetailDO::getProductionLine, reqVO.getProductionLine())
                .eqIfPresent(RmaReturnDetailDO::getSubmittedToEngineering, reqVO.getSubmittedToEngineering())
                .betweenIfPresent(RmaReturnDetailDO::getEngineeringReceivedDate, reqVO.getEngineeringReceivedDate())
                .eqIfPresent(RmaReturnDetailDO::getFlatnessRetestResult, reqVO.getFlatnessRetestResult())
                .eqIfPresent(RmaReturnDetailDO::getInsulationTestResult, reqVO.getInsulationTestResult())
                .eqIfPresent(RmaReturnDetailDO::getLeakageTestResult, reqVO.getLeakageTestResult())
                .eqIfPresent(RmaReturnDetailDO::getDeadChipRetestResult, reqVO.getDeadChipRetestResult())
                .eqIfPresent(RmaReturnDetailDO::getCurrentLocation, reqVO.getCurrentLocation())
                .eqIfPresent(RmaReturnDetailDO::getResponsibleParty, reqVO.getResponsibleParty())
                .eqIfPresent(RmaReturnDetailDO::getFailureType, reqVO.getFailureType())
//                .eqIfPresent(RmaReturnDetailDO::getSpecificCauseAnalysis, reqVO.getSpecificCauseAnalysis())
                .likeIfPresent(RmaReturnDetailDO::getSpecificCauseAnalysis, reqVO.getSpecificCauseAnalysis())
                .eqIfPresent(RmaReturnDetailDO::getHandlingMethod, reqVO.getHandlingMethod())
                .eqIfPresent(RmaReturnDetailDO::getStatus, reqVO.getStatus())
                .eqIfPresent(RmaReturnDetailDO::getRemark, reqVO.getRemark())
                .betweenIfPresent(RmaReturnDetailDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(RmaReturnDetailDO::getId));
    }

}