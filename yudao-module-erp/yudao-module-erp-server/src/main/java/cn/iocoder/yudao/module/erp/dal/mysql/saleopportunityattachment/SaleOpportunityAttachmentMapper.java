package cn.iocoder.yudao.module.erp.dal.mysql.saleopportunityattachment;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.erp.dal.dataobject.saleopportunityattachment.SaleOpportunityAttachmentDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.erp.controller.admin.saleopportunityattachment.vo.*;
import org.apache.ibatis.annotations.Param;

/**
 * 销售机会附件 Mapper
 *
 * @author 星汉管理员
 */
@Mapper
public interface SaleOpportunityAttachmentMapper extends BaseMapperX<SaleOpportunityAttachmentDO> {

    default PageResult<SaleOpportunityAttachmentDO> selectPage(SaleOpportunityAttachmentPageReqVO reqVO) {
        return selectPage(reqVO, buildLambdaQueryWrapperX(reqVO));
    }

    default List<SaleOpportunityAttachmentDO> selectListByOpportunityId(Long opportunityId) {
        return selectList(buildLambdaQueryWrapperX(SaleOpportunityAttachmentPageReqVO.builder().opportunityId(opportunityId).build()));
    }

    default LambdaQueryWrapperX buildLambdaQueryWrapperX(SaleOpportunityAttachmentPageReqVO reqVO){
        return new LambdaQueryWrapperX<SaleOpportunityAttachmentDO>()
                .eqIfPresent(SaleOpportunityAttachmentDO::getOpportunityId, reqVO.getOpportunityId())
                .eqIfPresent(SaleOpportunityAttachmentDO::getFileId, reqVO.getFileId())
                .likeIfPresent(SaleOpportunityAttachmentDO::getFileName, reqVO.getFileName())
                .eqIfPresent(SaleOpportunityAttachmentDO::getFileUrl, reqVO.getFileUrl())
                .eqIfPresent(SaleOpportunityAttachmentDO::getFileSize, reqVO.getFileSize())
                .eqIfPresent(SaleOpportunityAttachmentDO::getStatus, reqVO.getStatus())
                .eqIfPresent(SaleOpportunityAttachmentDO::getRemark, reqVO.getRemark())
                .betweenIfPresent(SaleOpportunityAttachmentDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(SaleOpportunityAttachmentDO::getId);
    }

    void deleteByOpportunityId(Long opportunityId);

    void deleteByOpportunityIdAndTypes(@Param("opportunityId") Long opportunityId, @Param("types")List<Integer> types);

    void deleteAttachmentById(@Param("id")Long id);

}