package cn.iocoder.yudao.module.erp.dal.mysql.rmamaterialdetail;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.erp.dal.dataobject.rmamaterialdetail.RmaMaterialDetailDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.erp.controller.admin.rmamaterialdetail.vo.*;
import org.apache.ibatis.annotations.Param;

/**
 * RMA退货申请明细 Mapper
 *
 * @author 星汉管理员
 */
@Mapper
public interface RmaMaterialDetailMapper extends BaseMapperX<RmaMaterialDetailDO> {

    default PageResult<RmaMaterialDetailDO> selectPage(RmaMaterialDetailPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<RmaMaterialDetailDO>()
                .eqIfPresent(RmaMaterialDetailDO::getRcardNo, reqVO.getRcardNo())
                .eqIfPresent(RmaMaterialDetailDO::getCrmRmaNo, reqVO.getCrmRmaNo())
                .eqIfPresent(RmaMaterialDetailDO::getIsAccept, reqVO.getIsAccept())
                .eqIfPresent(RmaMaterialDetailDO::getAcceptOpinion, reqVO.getAcceptOpinion())
                .betweenIfPresent(RmaMaterialDetailDO::getAcceptTime, reqVO.getAcceptTime())
                .eqIfPresent(RmaMaterialDetailDO::getExceptionReason, reqVO.getExceptionReason())
                .eqIfPresent(RmaMaterialDetailDO::getDeterminationStandards, reqVO.getDeterminationStandards())
                .eqIfPresent(RmaMaterialDetailDO::getFlatnessRetest, reqVO.getFlatnessRetest())
                .eqIfPresent(RmaMaterialDetailDO::getInsulationTest, reqVO.getInsulationTest())
                .eqIfPresent(RmaMaterialDetailDO::getDetectMiss, reqVO.getDetectMiss())
                .eqIfPresent(RmaMaterialDetailDO::getDeterminateResult, reqVO.getDeterminateResult())
                .eqIfPresent(RmaMaterialDetailDO::getHandleType, reqVO.getHandleType())
                .eqIfPresent(RmaMaterialDetailDO::getMainReason, reqVO.getMainReason())
                .eqIfPresent(RmaMaterialDetailDO::getHandleMethod, reqVO.getHandleMethod())
                .betweenIfPresent(RmaMaterialDetailDO::getHandleTime, reqVO.getHandleTime())
                .eqIfPresent(RmaMaterialDetailDO::getCompleteTime, reqVO.getCompleteTime())
                .betweenIfPresent(RmaMaterialDetailDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(RmaMaterialDetailDO::getProduceRepair, reqVO.getProduceRepair())
                .eqIfPresent(RmaMaterialDetailDO::getQualityStatus, reqVO.getQualityStatus())
                .eqIfPresent(RmaMaterialDetailDO::getProduceStatus, reqVO.getProduceStatus())
                .eqIfPresent(RmaMaterialDetailDO::getWarehouseStatus, reqVO.getWarehouseStatus())
                .eqIfPresent(RmaMaterialDetailDO::getProductSn, reqVO.getProductSn())
                .eqIfPresent(RmaMaterialDetailDO::getFailedWorkstation, reqVO.getFailedWorkstation())
                .eqIfPresent(RmaMaterialDetailDO::getCustomerMaterialNo, reqVO.getCustomerMaterialNo())
                .eqIfPresent(RmaMaterialDetailDO::getCustomerMaterialDesc, reqVO.getCustomerMaterialDesc())
                .eqIfPresent(RmaMaterialDetailDO::getCustomerMachineSn, reqVO.getCustomerMachineSn())
                .eqIfPresent(RmaMaterialDetailDO::getProblemSearchKey, reqVO.getProblemSearchKey())
                .eqIfPresent(RmaMaterialDetailDO::getProblemDesc, reqVO.getProblemDesc())
                .eqIfPresent(RmaMaterialDetailDO::getIsExpired, reqVO.getIsExpired())
                .eqIfPresent(RmaMaterialDetailDO::getStorageLocation, reqVO.getStorageLocation())
                .orderByDesc(RmaMaterialDetailDO::getId));
    }

    List<RmaMaterialDetailflowRespVO> getRmaMaterialDetailflowPage(@Param("pageReqVO") RmaMaterialDetailPageReqVO pageReqVO);

    List<RmaMaterialDetailflowRespVO> getRmaMaterialDetailByRmaNo(@Param("rmaNo") String rmaNo);

    Long getRmaMaterialDetailflowCount(@Param("pageReqVO") RmaMaterialDetailPageReqVO pageReqVO);

    List<RmaMaterialDetailInfoRespVO>  selectLastHundred();

    /**
     * 查询没入仓库的sn信息
     */
    List<RmaMaterialDetailDO> selectMaterialDetail();

    /**
     * 查询没入生产线的sn信息
     * @return
     */
    List<RmaMaterialDetailDO> selectProduceUnAcceptDetails();

    /**
     * 查询要查仓库状态的sn信息
     * @return
     */
    List<RmaMaterialDetailDO> getWarehouseSnMaterialDetail();

}