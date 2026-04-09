package cn.iocoder.yudao.module.erp.dal.mysql.projectevaluationattachment;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.erp.dal.dataobject.projectevaluationattachment.ProjectEvaluationAttachmentDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.erp.controller.admin.projectevaluationattachment.vo.*;
import org.apache.ibatis.annotations.Param;

/**
 * 项目价值评估附件 Mapper
 *
 * @author 星汉管理员
 */
@Mapper
public interface ProjectEvaluationAttachmentMapper extends BaseMapperX<ProjectEvaluationAttachmentDO> {

    default PageResult<ProjectEvaluationAttachmentDO> selectPage(ProjectEvaluationAttachmentPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ProjectEvaluationAttachmentDO>()
                .eqIfPresent(ProjectEvaluationAttachmentDO::getProjectId, reqVO.getProjectId())
                .eqIfPresent(ProjectEvaluationAttachmentDO::getFileUrl, reqVO.getFileUrl())
                .eqIfPresent(ProjectEvaluationAttachmentDO::getType, reqVO.getType())
                .eqIfPresent(ProjectEvaluationAttachmentDO::getStatus, reqVO.getStatus())
                .eqIfPresent(ProjectEvaluationAttachmentDO::getRemark, reqVO.getRemark())
                .betweenIfPresent(ProjectEvaluationAttachmentDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(ProjectEvaluationAttachmentDO::getId));
    }

    void deleteByProjectIdAndTypes(@Param("projectId") Long projectId, @Param("types")List<Integer> types);

}