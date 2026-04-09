package cn.iocoder.yudao.module.erp.dal.mysql.interviewinfo;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.erp.dal.dataobject.interviewinfo.InterviewInfoDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.erp.controller.admin.interviewinfo.vo.*;

/**
 * 面试用户信息 Mapper
 *
 * @author 星汉管理员
 */
@Mapper
public interface InterviewInfoMapper extends BaseMapperX<InterviewInfoDO> {

    default PageResult<InterviewInfoDO> selectPage(InterviewInfoPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<InterviewInfoDO>()
                .likeIfPresent(InterviewInfoDO::getName, reqVO.getName())
                .eqIfPresent(InterviewInfoDO::getEmail, reqVO.getEmail())
                .eqIfPresent(InterviewInfoDO::getMobile, reqVO.getMobile())
                .betweenIfPresent(InterviewInfoDO::getInterviewTime, reqVO.getInterviewTime())
                .eqIfPresent(InterviewInfoDO::getSex, reqVO.getSex())
                .eqIfPresent(InterviewInfoDO::getRemark, reqVO.getRemark())
                .eqIfPresent(InterviewInfoDO::getStatus, reqVO.getStatus())
                .betweenIfPresent(InterviewInfoDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(InterviewInfoDO::getId));
    }

}