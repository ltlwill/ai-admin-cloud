package cn.iocoder.yudao.module.erp.dal.mysql.projectrdtimeconfig;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.erp.dal.dataobject.projectrdtimeconfig.ProjectRdTimeConfigDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.erp.controller.admin.projectrdtimeconfig.vo.*;

/**
 * 项目研发时间配置 Mapper
 *
 * @author 星汉管理员
 */
@Mapper
public interface ProjectRdTimeConfigMapper extends BaseMapperX<ProjectRdTimeConfigDO> {

    default PageResult<ProjectRdTimeConfigDO> selectPage(ProjectRdTimeConfigPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ProjectRdTimeConfigDO>()
                .likeIfPresent(ProjectRdTimeConfigDO::getStageName, reqVO.getStageName())
                .eqIfPresent(ProjectRdTimeConfigDO::getDays, reqVO.getDays())
                .eqIfPresent(ProjectRdTimeConfigDO::getResponsibleUserId, reqVO.getResponsibleUserId())
                .likeIfPresent(ProjectRdTimeConfigDO::getResponsibleUserName, reqVO.getResponsibleUserName())
                .eqIfPresent(ProjectRdTimeConfigDO::getStatus, reqVO.getStatus())
                .eqIfPresent(ProjectRdTimeConfigDO::getRemark, reqVO.getRemark())
                .betweenIfPresent(ProjectRdTimeConfigDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(ProjectRdTimeConfigDO::getId));
    }

}