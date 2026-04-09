package cn.iocoder.yudao.module.erp.dal.mysql.projectevaluation;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.erp.dal.dataobject.projectevaluation.ProjectEvaluationDO;
import org.apache.commons.lang3.StringUtils;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.erp.controller.admin.projectevaluation.vo.*;
import org.apache.ibatis.annotations.Param;

/**
 * 项目价值评估 Mapper
 *
 * @author 星汉管理员
 */
@Mapper
public interface ProjectEvaluationMapper extends BaseMapperX<ProjectEvaluationDO> {

    default PageResult<ProjectEvaluationDO> selectPage(ProjectEvaluationPageReqVO reqVO) {
        return selectPage(reqVO, buildLambdaQueryWrapperX(reqVO));
    }

    default LambdaQueryWrapperX<ProjectEvaluationDO> buildLambdaQueryWrapperX(ProjectEvaluationPageReqVO reqVO) {
        LambdaQueryWrapperX<ProjectEvaluationDO> queryWrapper = new LambdaQueryWrapperX<ProjectEvaluationDO>()
                .eqIfPresent(ProjectEvaluationDO::getCode, reqVO.getCode())
                .eqIfPresent(ProjectEvaluationDO::getPlmCode, reqVO.getPlmCode())
                .likeIfPresent(ProjectEvaluationDO::getName, reqVO.getName())
                .eqIfPresent(ProjectEvaluationDO::getMoney, reqVO.getMoney())
                .eqIfPresent(ProjectEvaluationDO::getCurrency, reqVO.getCurrency())
                .eqIfPresent(ProjectEvaluationDO::getCustomerCode, reqVO.getCustomerCode())
                .likeIfPresent(ProjectEvaluationDO::getCustomerName, reqVO.getCustomerName())
                .eqIfPresent(ProjectEvaluationDO::getCrmProjectLevel, reqVO.getCrmProjectLevel())
                .eqIfPresent(ProjectEvaluationDO::getProductType, reqVO.getProductType())
                .eqIfPresent(ProjectEvaluationDO::getStatus, reqVO.getStatus())
                .betweenIfPresent(ProjectEvaluationDO::getCloseDate, reqVO.getCloseDate())
                .eqIfPresent(ProjectEvaluationDO::getCreatedBy, reqVO.getCreatedBy())
//                .eqIfPresent(ProjectEvaluationDO::getCreatedAt, reqVO.getCreatedAt())
                .betweenIfPresent(ProjectEvaluationDO::getCreatedAt, reqVO.getCreatedAt())
                .eqIfPresent(ProjectEvaluationDO::getComment, reqVO.getComment())
                .eqIfPresent(ProjectEvaluationDO::getCustomerComment, reqVO.getCustomerComment())
                .eqIfPresent(ProjectEvaluationDO::getBusinessLeaderId, reqVO.getBusinessLeaderId())
                .likeIfPresent(ProjectEvaluationDO::getBusinessLeaderName, reqVO.getBusinessLeaderName())
                .eqIfPresent(ProjectEvaluationDO::getProjectManagerId, reqVO.getProjectManagerId())
                .likeIfPresent(ProjectEvaluationDO::getProjectManagerName, reqVO.getProjectManagerName())
                .eqIfPresent(ProjectEvaluationDO::getSeniorRdId, reqVO.getSeniorRdId())
                .likeIfPresent(ProjectEvaluationDO::getSeniorRdName, reqVO.getSeniorRdName())
                .betweenIfPresent(ProjectEvaluationDO::getSeniorRdCompleteTime, reqVO.getSeniorRdCompleteTime())
                .eqIfPresent(ProjectEvaluationDO::getSeniorRdComment, reqVO.getSeniorRdComment())
                .eqIfPresent(ProjectEvaluationDO::getDesignerId, reqVO.getDesignerId())
                .likeIfPresent(ProjectEvaluationDO::getDesignerName, reqVO.getDesignerName())
                .eqIfPresent(ProjectEvaluationDO::getSpecDocUserId, reqVO.getSpecDocUserId())
                .eqIfPresent(ProjectEvaluationDO::getSpecDocUserName, reqVO.getSpecDocUserName())
                .betweenIfPresent(ProjectEvaluationDO::getSpecDocCompleteTime, reqVO.getSpecDocCompleteTime())
                .eqIfPresent(ProjectEvaluationDO::getMechDesignerId, reqVO.getMechDesignerId())
                .likeIfPresent(ProjectEvaluationDO::getMechDesignerName, reqVO.getMechDesignerName())
                .betweenIfPresent(ProjectEvaluationDO::getDesignCompleteTime, reqVO.getDesignCompleteTime())
                .eqIfPresent(ProjectEvaluationDO::getDesignRdComment, reqVO.getDesignRdComment())
                .eqIfPresent(ProjectEvaluationDO::getSampleProducerId, reqVO.getSampleProducerId())
                .likeIfPresent(ProjectEvaluationDO::getSampleProducerName, reqVO.getSampleProducerName())
                .betweenIfPresent(ProjectEvaluationDO::getSampleProduceCompleteTime, reqVO.getSampleProduceCompleteTime())
                .eqIfPresent(ProjectEvaluationDO::getSampleProduceComment, reqVO.getSampleProduceComment())
                .eqIfPresent(ProjectEvaluationDO::getSellerId, reqVO.getSellerId())
                .likeIfPresent(ProjectEvaluationDO::getSellerName, reqVO.getSellerName())
                .betweenIfPresent(ProjectEvaluationDO::getSellCompleteTime, reqVO.getSellCompleteTime())
                .eqIfPresent(ProjectEvaluationDO::getSellComment, reqVO.getSellComment())
                .eqIfPresent(ProjectEvaluationDO::getRemark, reqVO.getRemark())
                .betweenIfPresent(ProjectEvaluationDO::getCreateTime, reqVO.getCreateTime())
                .betweenIfPresent(ProjectEvaluationDO::getInitiationTime, reqVO.getInitiationTime())
                .likeIfPresent(ProjectEvaluationDO::getInitiationComment, reqVO.getInitiationComment())
                .eqIfPresent(ProjectEvaluationDO::getStage, reqVO.getStage())
                .eqIfPresent(ProjectEvaluationDO::getPlmUserId, reqVO.getPlmUserId())
                .likeIfPresent(ProjectEvaluationDO::getPlmUserName, reqVO.getPlmUserName())
                .eqIfPresent(ProjectEvaluationDO::getSoftwareUserId, reqVO.getSoftwareUserId())
                .likeIfPresent(ProjectEvaluationDO::getSoftwareUserName, reqVO.getSoftwareUserName())
                .eqIfPresent(ProjectEvaluationDO::getElectronicUserId, reqVO.getElectronicUserId())
                .likeIfPresent(ProjectEvaluationDO::getElectronicUserName, reqVO.getElectronicUserName())
                .eqIfPresent(ProjectEvaluationDO::getPmcUserId, reqVO.getPmcUserId())
                .likeIfPresent(ProjectEvaluationDO::getPmcUserName, reqVO.getPmcUserName())
                .eqIfPresent(ProjectEvaluationDO::getLittleOrderUserId, reqVO.getLittleOrderUserId())
                .likeIfPresent(ProjectEvaluationDO::getSpecModel, reqVO.getSpecModel())
                .likeIfPresent(ProjectEvaluationDO::getShellName, reqVO.getShellName())
                .eqIfPresent(ProjectEvaluationDO::getSourceType, reqVO.getSourceType())
                .eqIfPresent(ProjectEvaluationDO::getTerminationStatus, reqVO.getTerminationStatus())
                .likeIfPresent(ProjectEvaluationDO::getLittleOrderUserName, reqVO.getLittleOrderUserName());
        if (StringUtils.isNotBlank(reqVO.getUserId())) {
            queryWrapper.and(i -> i
                            .eq(ProjectEvaluationDO::getBusinessLeaderId, reqVO.getUserId())
                            .or()
                            .eq(ProjectEvaluationDO::getPlmUserId, reqVO.getUserId())
                            .or()
                            .eq(ProjectEvaluationDO::getProjectManagerId, reqVO.getUserId())
                            .or()
                            .eq(ProjectEvaluationDO::getSeniorRdId, reqVO.getUserId())
                            .or()
                            .eq(ProjectEvaluationDO::getDesignerId, reqVO.getUserId())
                            .or()
                            .eq(ProjectEvaluationDO::getMechDesignerId, reqVO.getUserId())
                            .or()
                            .eq(ProjectEvaluationDO::getSoftwareUserId, reqVO.getUserId())
                            .or()
                            .eq(ProjectEvaluationDO::getElectronicUserId, reqVO.getUserId())
                            .or()
                            .eq(ProjectEvaluationDO::getSampleProducerId, reqVO.getUserId())
                            .or()
                            .eq(ProjectEvaluationDO::getSellerId, reqVO.getUserId()))
                    .or()
                    .eq(ProjectEvaluationDO::getPmcUserId, reqVO.getUserId())
                    .or()
                    .eq(ProjectEvaluationDO::getLittleOrderUserId, reqVO.getUserId())
                    .or()
                    .eq(ProjectEvaluationDO::getSpecDocUserId, reqVO.getUserId())
                    .or()
                    .eq(ProjectEvaluationDO::getOrderCreatorId, reqVO.getUserId())
                    .or()
                    .eq(ProjectEvaluationDO::getMaterialSetPersonId, reqVO.getUserId())
                    .or()
                    .eq(ProjectEvaluationDO::getBigOrderUserId, reqVO.getUserId());
        }
        if (StringUtils.isNotBlank(reqVO.getUserName())) {
            queryWrapper.and(i -> i
                            .like(ProjectEvaluationDO::getBusinessLeaderName, reqVO.getUserName())
                            .or()
                            .like(ProjectEvaluationDO::getPlmUserName, reqVO.getUserName())
                            .or()
                            .like(ProjectEvaluationDO::getProjectManagerName, reqVO.getUserName())
                            .or()
                            .like(ProjectEvaluationDO::getSeniorRdName, reqVO.getUserName())
                            .or()
                            .like(ProjectEvaluationDO::getDesignerName, reqVO.getUserName())
                            .or()
                            .like(ProjectEvaluationDO::getMechDesignerName, reqVO.getUserName())
                            .or()
                            .like(ProjectEvaluationDO::getSoftwareUserName, reqVO.getUserName())
                            .or()
                            .like(ProjectEvaluationDO::getElectronicUserName, reqVO.getUserName())
                            .or()
                            .like(ProjectEvaluationDO::getSampleProducerName, reqVO.getUserName())
                            .or()
                            .like(ProjectEvaluationDO::getSellerName, reqVO.getUserName()))
                    .or()
                    .like(ProjectEvaluationDO::getPmcUserName, reqVO.getUserName())
                    .or()
                    .like(ProjectEvaluationDO::getLittleOrderUserName, reqVO.getUserName())
                    .or()
                    .like(ProjectEvaluationDO::getSpecDocUserName, reqVO.getUserName())
                    .or()
                    .like(ProjectEvaluationDO::getOrderCreatorName, reqVO.getUserName())
                    .or()
                    .like(ProjectEvaluationDO::getMaterialSetPersonName, reqVO.getUserName())
                    .or()
                    .like(ProjectEvaluationDO::getBigOrderUserName, reqVO.getUserName());
        }
        queryWrapper.orderByDesc(ProjectEvaluationDO::getId);
        return queryWrapper;
    }

    List<ProjectEvaluationDO> selectListForRdTptView(@Param("stageName") String stageName);

    List<ProjectEvaluationDO> selectListForRdTptViewV2(@Param("stageName") String stageName);

    List<ProjectEvaluationDO> selectListForRdTptViewV3(@Param("stageName") String stageName);

    void resetColumnsInfo(@Param("id") Long id, @Param("columns")List<String> columns);

    List<Long> selectUpgradeProjectIds();
}