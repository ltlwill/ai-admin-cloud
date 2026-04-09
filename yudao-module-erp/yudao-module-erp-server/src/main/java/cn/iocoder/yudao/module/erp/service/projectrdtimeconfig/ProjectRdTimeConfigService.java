package cn.iocoder.yudao.module.erp.service.projectrdtimeconfig;

import java.util.*;
import jakarta.validation.*;
import cn.iocoder.yudao.module.erp.controller.admin.projectrdtimeconfig.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.projectrdtimeconfig.ProjectRdTimeConfigDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;

/**
 * 项目研发时间配置 Service 接口
 *
 * @author 星汉管理员
 */
public interface ProjectRdTimeConfigService {

    /**
     * 创建项目研发时间配置
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createProjectRdTimeConfig(@Valid ProjectRdTimeConfigSaveReqVO createReqVO);

    /**
     * 更新项目研发时间配置
     *
     * @param updateReqVO 更新信息
     */
    void updateProjectRdTimeConfig(@Valid ProjectRdTimeConfigSaveReqVO updateReqVO);

    /**
     * 删除项目研发时间配置
     *
     * @param id 编号
     */
    void deleteProjectRdTimeConfig(Long id);

    /**
     * 获得项目研发时间配置
     *
     * @param id 编号
     * @return 项目研发时间配置
     */
    ProjectRdTimeConfigDO getProjectRdTimeConfig(Long id);

    /**
     * 获得项目研发时间配置分页
     *
     * @param pageReqVO 分页查询
     * @return 项目研发时间配置分页
     */
    PageResult<ProjectRdTimeConfigDO> getProjectRdTimeConfigPage(ProjectRdTimeConfigPageReqVO pageReqVO);

    /**
     * 获得项目研发时间配置列表
     *
     * @return 项目研发时间配置列表
     */
    List<ProjectRdTimeConfigRespVO> getProjectRdTimeConfigList();

}