package cn.iocoder.yudao.module.erp.service.projectevaluationattachment;

import java.util.*;
import jakarta.validation.*;
import cn.iocoder.yudao.module.erp.controller.admin.projectevaluationattachment.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.projectevaluationattachment.ProjectEvaluationAttachmentDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;

/**
 * 项目价值评估附件 Service 接口
 *
 * @author 星汉管理员
 */
public interface ProjectEvaluationAttachmentService {

    /**
     * 创建项目价值评估附件
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createProjectEvaluationAttachment(@Valid ProjectEvaluationAttachmentSaveReqVO createReqVO);

    /**
     * 更新项目价值评估附件
     *
     * @param updateReqVO 更新信息
     */
    void updateProjectEvaluationAttachment(@Valid ProjectEvaluationAttachmentSaveReqVO updateReqVO);

    /**
     * 删除项目价值评估附件
     *
     * @param id 编号
     */
    void deleteProjectEvaluationAttachment(Long id);

    /**
     * 获得项目价值评估附件
     *
     * @param id 编号
     * @return 项目价值评估附件
     */
    ProjectEvaluationAttachmentDO getProjectEvaluationAttachment(Long id);

    /**
     * 获得项目价值评估附件分页
     *
     * @param pageReqVO 分页查询
     * @return 项目价值评估附件分页
     */
    PageResult<ProjectEvaluationAttachmentDO> getProjectEvaluationAttachmentPage(ProjectEvaluationAttachmentPageReqVO pageReqVO);

}