package cn.iocoder.yudao.module.erp.service.projectevaluationattachment;

import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import cn.iocoder.yudao.module.erp.controller.admin.projectevaluationattachment.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.projectevaluationattachment.ProjectEvaluationAttachmentDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.erp.dal.mysql.projectevaluationattachment.ProjectEvaluationAttachmentMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.erp.enums.ErrorCodeConstants.*;

/**
 * 项目价值评估附件 Service 实现类
 *
 * @author 星汉管理员
 */
@Service
@Validated
public class ProjectEvaluationAttachmentServiceImpl implements ProjectEvaluationAttachmentService {

    @Resource
    private ProjectEvaluationAttachmentMapper projectEvaluationAttachmentMapper;

    @Override
    public Long createProjectEvaluationAttachment(ProjectEvaluationAttachmentSaveReqVO createReqVO) {
        // 插入
        ProjectEvaluationAttachmentDO projectEvaluationAttachment = BeanUtils.toBean(createReqVO, ProjectEvaluationAttachmentDO.class);
        projectEvaluationAttachmentMapper.insert(projectEvaluationAttachment);
        // 返回
        return projectEvaluationAttachment.getId();
    }

    @Override
    public void updateProjectEvaluationAttachment(ProjectEvaluationAttachmentSaveReqVO updateReqVO) {
        // 校验存在
        validateProjectEvaluationAttachmentExists(updateReqVO.getId());
        // 更新
        ProjectEvaluationAttachmentDO updateObj = BeanUtils.toBean(updateReqVO, ProjectEvaluationAttachmentDO.class);
        projectEvaluationAttachmentMapper.updateById(updateObj);
    }

    @Override
    public void deleteProjectEvaluationAttachment(Long id) {
        // 校验存在
        validateProjectEvaluationAttachmentExists(id);
        // 删除
        projectEvaluationAttachmentMapper.deleteById(id);
    }

    private void validateProjectEvaluationAttachmentExists(Long id) {
        if (projectEvaluationAttachmentMapper.selectById(id) == null) {
            throw exception(PROJECT_EVALUATION_ATTACHMENT_NOT_EXISTS);
        }
    }

    @Override
    public ProjectEvaluationAttachmentDO getProjectEvaluationAttachment(Long id) {
        return projectEvaluationAttachmentMapper.selectById(id);
    }

    @Override
    public PageResult<ProjectEvaluationAttachmentDO> getProjectEvaluationAttachmentPage(ProjectEvaluationAttachmentPageReqVO pageReqVO) {
        return projectEvaluationAttachmentMapper.selectPage(pageReqVO);
    }

}