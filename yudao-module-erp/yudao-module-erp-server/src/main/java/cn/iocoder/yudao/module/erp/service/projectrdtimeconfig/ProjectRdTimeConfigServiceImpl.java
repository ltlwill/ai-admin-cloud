package cn.iocoder.yudao.module.erp.service.projectrdtimeconfig;

import cn.hutool.core.collection.CollectionUtil;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.erp.dal.dataobject.projecttargettimeconfig.ProjectTargetTimeConfigDO;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import cn.iocoder.yudao.module.erp.controller.admin.projectrdtimeconfig.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.projectrdtimeconfig.ProjectRdTimeConfigDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.erp.dal.mysql.projectrdtimeconfig.ProjectRdTimeConfigMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.erp.enums.ErrorCodeConstants.*;

/**
 * 项目研发时间配置 Service 实现类
 *
 * @author 星汉管理员
 */
@Service
@Validated
public class ProjectRdTimeConfigServiceImpl implements ProjectRdTimeConfigService {

    @Resource
    private ProjectRdTimeConfigMapper projectRdTimeConfigMapper;

    @Override
    public Long createProjectRdTimeConfig(ProjectRdTimeConfigSaveReqVO createReqVO) {
        Long count = projectRdTimeConfigMapper.selectCount(ProjectRdTimeConfigDO::getStageName,createReqVO.getStageName());
        if(count > 0){
            throw exception(PROJECT_TARGET_TIME_CONFIG_EXISTS);
        }
        // 插入
        ProjectRdTimeConfigDO projectRdTimeConfig = BeanUtils.toBean(createReqVO, ProjectRdTimeConfigDO.class);
        projectRdTimeConfigMapper.insert(projectRdTimeConfig);
        // 返回
        return projectRdTimeConfig.getId();
    }

    @Override
    public void updateProjectRdTimeConfig(ProjectRdTimeConfigSaveReqVO updateReqVO) {
        List<ProjectRdTimeConfigDO> list = projectRdTimeConfigMapper.selectList(new LambdaQueryWrapperX<ProjectRdTimeConfigDO>()
                .ne(ProjectRdTimeConfigDO::getId, updateReqVO.getId())
                .eq(ProjectRdTimeConfigDO::getStageName, updateReqVO.getStageName()));
        if(CollectionUtil.isNotEmpty(list)){
            list.forEach(item -> {
                if(StringUtils.isNotBlank(item.getStageName()) && item.getStageName().equals(updateReqVO.getStageName())){
                    throw exception(PROJECT_TARGET_TIME_CONFIG_EXISTS);
                }
            });
        }
//        // 校验存在
//        validateProjectRdTimeConfigExists(updateReqVO.getId());
        // 更新
        ProjectRdTimeConfigDO updateObj = BeanUtils.toBean(updateReqVO, ProjectRdTimeConfigDO.class);
        projectRdTimeConfigMapper.updateById(updateObj);
    }

    @Override
    public void deleteProjectRdTimeConfig(Long id) {
        // 校验存在
        validateProjectRdTimeConfigExists(id);
        // 删除
        projectRdTimeConfigMapper.deleteById(id);
    }

    private void validateProjectRdTimeConfigExists(Long id) {
        if (projectRdTimeConfigMapper.selectById(id) == null) {
            throw exception(PROJECT_RD_TIME_CONFIG_NOT_EXISTS);
        }
    }

    @Override
    public ProjectRdTimeConfigDO getProjectRdTimeConfig(Long id) {
        return projectRdTimeConfigMapper.selectById(id);
    }

    @Override
    public PageResult<ProjectRdTimeConfigDO> getProjectRdTimeConfigPage(ProjectRdTimeConfigPageReqVO pageReqVO) {
        return projectRdTimeConfigMapper.selectPage(pageReqVO);
    }

    @Override
    public List<ProjectRdTimeConfigRespVO> getProjectRdTimeConfigList(){
        List<ProjectRdTimeConfigDO> list = projectRdTimeConfigMapper.selectList(new LambdaQueryWrapperX<ProjectRdTimeConfigDO>()
                .eq(ProjectRdTimeConfigDO::getStatus, 0)
                .orderByAsc(ProjectRdTimeConfigDO::getStageName));
        return BeanUtils.toBean(list, ProjectRdTimeConfigRespVO.class);
    }

}