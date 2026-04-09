package cn.iocoder.yudao.module.erp.dal.mysql.saleopportunityrdstage;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.erp.dal.dataobject.saleopportunityrdstage.SaleOpportunityRdStageDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.erp.controller.admin.saleopportunityrdstage.vo.*;

/**
 * 销售机会项目研发阶段信息 Mapper
 *
 * @author 星汉管理员
 */
@Mapper
public interface SaleOpportunityRdStageMapper extends BaseMapperX<SaleOpportunityRdStageDO> {

    default PageResult<SaleOpportunityRdStageDO> selectPage(SaleOpportunityRdStagePageReqVO reqVO) {
        return selectPage(reqVO, buildLambdaQueryWrapperX(reqVO));
    }

    default List<SaleOpportunityRdStageDO> selectList(SaleOpportunityRdStagePageReqVO reqVO){
        return selectList(buildLambdaQueryWrapperX(reqVO));
    }

    default List<SaleOpportunityRdStageDO> selectListByOpportunityId(Long opportunityId){
        return selectList(buildLambdaQueryWrapperX(SaleOpportunityRdStagePageReqVO.builder().opportunityId(opportunityId).build()));
    }

    default LambdaQueryWrapperX buildLambdaQueryWrapperX(SaleOpportunityRdStagePageReqVO reqVO){
        return new LambdaQueryWrapperX<SaleOpportunityRdStageDO>()
                .eqIfPresent(SaleOpportunityRdStageDO::getOpportunityId, reqVO.getOpportunityId())
                .eqIfPresent(SaleOpportunityRdStageDO::getDeveloperId, reqVO.getDeveloperId())
                .likeIfPresent(SaleOpportunityRdStageDO::getDeveloperName, reqVO.getDeveloperName())
                .eqIfPresent(SaleOpportunityRdStageDO::getRdType, reqVO.getRdType())
                .eqIfPresent(SaleOpportunityRdStageDO::getRdStage, reqVO.getRdStage())
                .eqIfPresent(SaleOpportunityRdStageDO::getRdStatus, reqVO.getRdStatus())
                .eqIfPresent(SaleOpportunityRdStageDO::getRdDesc, reqVO.getRdDesc())
                .betweenIfPresent(SaleOpportunityRdStageDO::getStartTime, reqVO.getStartTime())
                .betweenIfPresent(SaleOpportunityRdStageDO::getEndTime, reqVO.getEndTime())
                .eqIfPresent(SaleOpportunityRdStageDO::getApproverId, reqVO.getApproverId())
                .likeIfPresent(SaleOpportunityRdStageDO::getApproverName, reqVO.getApproverName())
                .betweenIfPresent(SaleOpportunityRdStageDO::getApproveTime, reqVO.getApproveTime())
                .eqIfPresent(SaleOpportunityRdStageDO::getApproveStatus, reqVO.getApproveStatus())
                .eqIfPresent(SaleOpportunityRdStageDO::getApproveComment, reqVO.getApproveComment())
                .eqIfPresent(SaleOpportunityRdStageDO::getStatus, reqVO.getStatus())
                .eqIfPresent(SaleOpportunityRdStageDO::getRemark, reqVO.getRemark())
                .betweenIfPresent(SaleOpportunityRdStageDO::getCreateTime, reqVO.getCreateTime())
//                .orderByDesc(SaleOpportunityRdStageDO::getId)
                .orderByAsc(SaleOpportunityRdStageDO::getRdStage);
    }

}