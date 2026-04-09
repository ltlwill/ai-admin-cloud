package cn.iocoder.yudao.module.erp.dal.mysql.saleopportunitynpiinfo;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.erp.controller.admin.saleopportunity.vo.SaleOpportunityStatisticsDataVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.saleopportunitynpiinfo.SaleOpportunityNpiInfoDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.erp.controller.admin.saleopportunitynpiinfo.vo.*;

/**
 * 销售机会项目NPI研发信息 Mapper
 *
 * @author 星汉管理员
 */
@Mapper
public interface SaleOpportunityNpiInfoMapper extends BaseMapperX<SaleOpportunityNpiInfoDO> {

    default PageResult<SaleOpportunityNpiInfoDO> selectPage(SaleOpportunityNpiInfoPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<SaleOpportunityNpiInfoDO>()
                .eqIfPresent(SaleOpportunityNpiInfoDO::getOpportunityId, reqVO.getOpportunityId())
                .eqIfPresent(SaleOpportunityNpiInfoDO::getPublisherId, reqVO.getPublisherId())
                .likeIfPresent(SaleOpportunityNpiInfoDO::getPublisherName, reqVO.getPublisherName())
                .betweenIfPresent(SaleOpportunityNpiInfoDO::getPublishTime, reqVO.getPublishTime())
                .eqIfPresent(SaleOpportunityNpiInfoDO::getPubApproverId, reqVO.getPubApproverId())
                .likeIfPresent(SaleOpportunityNpiInfoDO::getPubApproverName, reqVO.getPubApproverName())
                .betweenIfPresent(SaleOpportunityNpiInfoDO::getPubApproveTime, reqVO.getPubApproveTime())
                .eqIfPresent(SaleOpportunityNpiInfoDO::getPubApproveStatus, reqVO.getPubApproveStatus())
                .eqIfPresent(SaleOpportunityNpiInfoDO::getPubApproveComment, reqVO.getPubApproveComment())
                .eqIfPresent(SaleOpportunityNpiInfoDO::getDeveloperId, reqVO.getDeveloperId())
                .likeIfPresent(SaleOpportunityNpiInfoDO::getDeveloperName, reqVO.getDeveloperName())
                .eqIfPresent(SaleOpportunityNpiInfoDO::getRdStatus, reqVO.getRdStatus())
                .eqIfPresent(SaleOpportunityNpiInfoDO::getRdDesc, reqVO.getRdDesc())
                .betweenIfPresent(SaleOpportunityNpiInfoDO::getStartTime, reqVO.getStartTime())
                .betweenIfPresent(SaleOpportunityNpiInfoDO::getEndTime, reqVO.getEndTime())
                .eqIfPresent(SaleOpportunityNpiInfoDO::getRdApproverId, reqVO.getRdApproverId())
                .likeIfPresent(SaleOpportunityNpiInfoDO::getRdApproverName, reqVO.getRdApproverName())
                .betweenIfPresent(SaleOpportunityNpiInfoDO::getRdApproveTime, reqVO.getRdApproveTime())
                .eqIfPresent(SaleOpportunityNpiInfoDO::getRdApproveStatus, reqVO.getRdApproveStatus())
                .eqIfPresent(SaleOpportunityNpiInfoDO::getRdApproveComment, reqVO.getRdApproveComment())
                .eqIfPresent(SaleOpportunityNpiInfoDO::getStatus, reqVO.getStatus())
                .eqIfPresent(SaleOpportunityNpiInfoDO::getRemark, reqVO.getRemark())
                .betweenIfPresent(SaleOpportunityNpiInfoDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(SaleOpportunityNpiInfoDO::getId));
    }

    void cancelGrab(Long id);

    List<SaleOpportunityStatisticsDataVO> statistics();

}