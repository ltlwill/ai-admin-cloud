package cn.iocoder.yudao.module.erp.dal.mysql.rmaapplyreturn;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.erp.controller.admin.rmaanalysisconfig.vo.RmaAnalysisConfigSaveReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.rmacustomerinfo.vo.RmaCustomerInfoSaveReqVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.rmaapplyreturn.RmaApplyReturnDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.erp.controller.admin.rmaapplyreturn.vo.*;
import org.apache.ibatis.annotations.Param;

/**
 * RMA客退申请 Mapper
 *
 * @author 星汉管理员
 */
@Mapper
public interface RmaApplyReturnMapper extends BaseMapperX<RmaApplyReturnDO> {

    default PageResult<RmaApplyReturnDO> selectPage(RmaApplyReturnPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<RmaApplyReturnDO>()
                .eqIfPresent(RmaApplyReturnDO::getCrmRmaNo, reqVO.getCrmRmaNo())
                .likeIfPresent(RmaApplyReturnDO::getCustomerName, reqVO.getCustomerName())
                .eqIfPresent(RmaApplyReturnDO::getCustomerCode, reqVO.getCustomerCode())
                .eqIfPresent(RmaApplyReturnDO::getSalesPerson, reqVO.getSalesPerson())
                .eqIfPresent(RmaApplyReturnDO::getPoCode, reqVO.getPoCode())
                .eqIfPresent(RmaApplyReturnDO::getSpecificationModel, reqVO.getSpecificationModel())
                .likeIfPresent(RmaApplyReturnDO::getSpecificationName, reqVO.getSpecificationName())
                .eqIfPresent(RmaApplyReturnDO::getReturnCount, reqVO.getReturnCount())
                .eqIfPresent(RmaApplyReturnDO::getMaterialType, reqVO.getMaterialType())
                .betweenIfPresent(RmaApplyReturnDO::getApplyTime, reqVO.getApplyTime())
                .betweenIfPresent(RmaApplyReturnDO::getReturnTime, reqVO.getReturnTime())
                .eqIfPresent(RmaApplyReturnDO::getTrackNumber, reqVO.getTrackNumber())
                .eqIfPresent(RmaApplyReturnDO::getItem, reqVO.getItem())
                .eqIfPresent(RmaApplyReturnDO::getCustomerReturnType, reqVO.getCustomerReturnType())
                .eqIfPresent(RmaApplyReturnDO::getStorageLocation, reqVO.getStorageLocation())
                .eqIfPresent(RmaApplyReturnDO::getHandleMethod, reqVO.getHandleMethod())
                .eqIfPresent(RmaApplyReturnDO::getIsExpired, reqVO.getIsExpired())
                .eqIfPresent(RmaApplyReturnDO::getIsAnalysisReport, reqVO.getIsAnalysisReport())
                .eqIfPresent(RmaApplyReturnDO::getFailureDescription, reqVO.getFailureDescription())
                .eqIfPresent(RmaApplyReturnDO::getCreateUser, reqVO.getCreateUser())
                .eqIfPresent(RmaApplyReturnDO::getUpdateUser, reqVO.getUpdateUser())
                .betweenIfPresent(RmaApplyReturnDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(RmaApplyReturnDO::getVerify, reqVO.getVerify())
                .eqIfPresent(RmaApplyReturnDO::getVerifyPeopleId, reqVO.getVerifyPeopleId())
                .eqIfPresent(RmaApplyReturnDO::getVerifyPeople, reqVO.getVerifyPeople())
                .betweenIfPresent(RmaApplyReturnDO::getVerifyTime, reqVO.getVerifyTime())
                .eqIfPresent(RmaApplyReturnDO::getClosePeople, reqVO.getClosePeople())
                .eqIfPresent(RmaApplyReturnDO::getReasonAnalysis, reqVO.getReasonAnalysis())
                .eqIfPresent(RmaApplyReturnDO::getCorrectiveAction, reqVO.getCorrectiveAction())
                .eqIfPresent(RmaApplyReturnDO::getOrderStatus, reqVO.getOrderStatus())
                .eqIfPresent(RmaApplyReturnDO::getCustomerCfgId, reqVO.getCustomerCfgId())
                .eqIfPresent(RmaApplyReturnDO::getSalesLeaderId, reqVO.getSalesLeaderId())
                .eqIfPresent(RmaApplyReturnDO::getSalesLeaderName, reqVO.getSalesLeaderName())
                .eqIfPresent(RmaApplyReturnDO::getAnalysisCfgId, reqVO.getAnalysisCfgId())
                .eqIfPresent(RmaApplyReturnDO::getTechLeaderId, reqVO.getTechLeaderId())
                .eqIfPresent(RmaApplyReturnDO::getTechLeaderName, reqVO.getTechLeaderName())
                .orderByDesc(RmaApplyReturnDO::getId));
    }

    List<String> getRmaNoList();

    /**
     * 批量更新技术负责人信息
     * @param updateReqVO
     */
    void batchUpdateRmaApplyReturnTechInfo(RmaAnalysisConfigSaveReqVO updateReqVO);

    /**
     * 批量更新销售负责人信息
     * @param updateReqVO
     */
    void batchUpdateRmaApplyReturnSaleInfo(RmaCustomerInfoSaveReqVO updateReqVO);

    List<Map<String,Object>> statisticsByReturnType(@Param("customerCode") String customerCode);

    List<Map<String,Object>> statisticsByReturnStatus(@Param("customerCode") String customerCode);

    List<Map<String,Object>> statisticsByReturnSnStatus(@Param("customerCode") String customerCode);

}