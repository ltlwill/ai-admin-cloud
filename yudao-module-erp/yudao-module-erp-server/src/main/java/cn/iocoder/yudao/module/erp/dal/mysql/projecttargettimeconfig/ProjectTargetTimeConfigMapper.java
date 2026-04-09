package cn.iocoder.yudao.module.erp.dal.mysql.projecttargettimeconfig;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.erp.dal.dataobject.projecttargettimeconfig.ProjectTargetTimeConfigDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.erp.controller.admin.projecttargettimeconfig.vo.*;

/**
 * 项目价值评估目标时间配置 Mapper
 *
 * @author 星汉管理员
 */
@Mapper
public interface ProjectTargetTimeConfigMapper extends BaseMapperX<ProjectTargetTimeConfigDO> {

    default PageResult<ProjectTargetTimeConfigDO> selectPage(ProjectTargetTimeConfigPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ProjectTargetTimeConfigDO>()
                .likeIfPresent(ProjectTargetTimeConfigDO::getStageName, reqVO.getStageName())
                .eqIfPresent(ProjectTargetTimeConfigDO::getDays, reqVO.getDays())
                .eqIfPresent(ProjectTargetTimeConfigDO::getStatus, reqVO.getStatus())
                .eqIfPresent(ProjectTargetTimeConfigDO::getRemark, reqVO.getRemark())
                .betweenIfPresent(ProjectTargetTimeConfigDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(ProjectTargetTimeConfigDO::getId));
    }

}