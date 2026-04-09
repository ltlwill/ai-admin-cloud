package cn.iocoder.yudao.module.erp.service.projecttargettimeconfig;

import java.util.*;
import jakarta.validation.*;
import cn.iocoder.yudao.module.erp.controller.admin.projecttargettimeconfig.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.projecttargettimeconfig.ProjectTargetTimeConfigDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;

/**
 * 项目价值评估目标时间配置 Service 接口
 *
 * @author 星汉管理员
 */
public interface ProjectTargetTimeConfigService {

    /**
     * 创建项目价值评估目标时间配置
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createProjectTargetTimeConfig(@Valid ProjectTargetTimeConfigSaveReqVO createReqVO);

    /**
     * 更新项目价值评估目标时间配置
     *
     * @param updateReqVO 更新信息
     */
    void updateProjectTargetTimeConfig(@Valid ProjectTargetTimeConfigSaveReqVO updateReqVO);

    /**
     * 删除项目价值评估目标时间配置
     *
     * @param id 编号
     */
    void deleteProjectTargetTimeConfig(Long id);

    /**
     * 获得项目价值评估目标时间配置
     *
     * @param id 编号
     * @return 项目价值评估目标时间配置
     */
    ProjectTargetTimeConfigDO getProjectTargetTimeConfig(Long id);

    /**
     * 获得项目价值评估目标时间配置分页
     *
     * @param pageReqVO 分页查询
     * @return 项目价值评估目标时间配置分页
     */
    PageResult<ProjectTargetTimeConfigDO> getProjectTargetTimeConfigPage(ProjectTargetTimeConfigPageReqVO pageReqVO);

}