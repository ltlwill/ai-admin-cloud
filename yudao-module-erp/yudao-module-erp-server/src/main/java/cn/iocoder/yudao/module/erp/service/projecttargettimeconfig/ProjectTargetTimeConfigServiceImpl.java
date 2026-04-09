package cn.iocoder.yudao.module.erp.service.projecttargettimeconfig;

import cn.hutool.core.collection.CollectionUtil;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.erp.dal.dataobject.projectevaluation.ProjectEvaluationDO;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import cn.iocoder.yudao.module.erp.controller.admin.projecttargettimeconfig.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.projecttargettimeconfig.ProjectTargetTimeConfigDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.erp.dal.mysql.projecttargettimeconfig.ProjectTargetTimeConfigMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.erp.enums.ErrorCodeConstants.*;

/**
 * 项目价值评估目标时间配置 Service 实现类
 *
 * @author 星汉管理员
 */
@Service
@Validated
public class ProjectTargetTimeConfigServiceImpl implements ProjectTargetTimeConfigService {

    @Resource
    private ProjectTargetTimeConfigMapper projectTargetTimeConfigMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createProjectTargetTimeConfig(ProjectTargetTimeConfigSaveReqVO createReqVO) {
        Long count = projectTargetTimeConfigMapper.selectCount(ProjectTargetTimeConfigDO::getStageName,createReqVO.getStageName());
        if(count > 0){
            throw exception(PROJECT_TARGET_TIME_CONFIG_EXISTS);
        }
        // 插入
        ProjectTargetTimeConfigDO projectTargetTimeConfig = BeanUtils.toBean(createReqVO, ProjectTargetTimeConfigDO.class);
        projectTargetTimeConfigMapper.insert(projectTargetTimeConfig);
        // 返回
        return projectTargetTimeConfig.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateProjectTargetTimeConfig(ProjectTargetTimeConfigSaveReqVO updateReqVO) {
        // 校验存在
        validateProjectTargetTimeConfigExists(updateReqVO.getId());
        List<ProjectTargetTimeConfigDO> list = projectTargetTimeConfigMapper.selectList(new LambdaQueryWrapperX<ProjectTargetTimeConfigDO>()
                .ne(ProjectTargetTimeConfigDO::getId, updateReqVO.getId())
                .eq(ProjectTargetTimeConfigDO::getStageName, updateReqVO.getStageName()));
        if(CollectionUtil.isNotEmpty(list)){
            list.forEach(item -> {
                if(StringUtils.isNotBlank(item.getStageName()) && item.getStageName().equals(updateReqVO.getStageName())){
                    throw exception(PROJECT_TARGET_TIME_CONFIG_EXISTS);
                }
            });
        }
        // 更新
        ProjectTargetTimeConfigDO updateObj = BeanUtils.toBean(updateReqVO, ProjectTargetTimeConfigDO.class);
        projectTargetTimeConfigMapper.updateById(updateObj);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteProjectTargetTimeConfig(Long id) {
        // 校验存在
        validateProjectTargetTimeConfigExists(id);
        // 删除
        projectTargetTimeConfigMapper.deleteById(id);
    }

    private void validateProjectTargetTimeConfigExists(Long id) {
        if (projectTargetTimeConfigMapper.selectById(id) == null) {
            throw exception(PROJECT_TARGET_TIME_CONFIG_NOT_EXISTS);
        }
    }

    @Override
    public ProjectTargetTimeConfigDO getProjectTargetTimeConfig(Long id) {
        return projectTargetTimeConfigMapper.selectById(id);
    }

    @Override
    public PageResult<ProjectTargetTimeConfigDO> getProjectTargetTimeConfigPage(ProjectTargetTimeConfigPageReqVO pageReqVO) {
        return projectTargetTimeConfigMapper.selectPage(pageReqVO);
    }

}