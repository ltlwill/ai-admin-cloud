package cn.iocoder.yudao.module.edu.dal.mysql.course;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.edu.dal.dataobject.course.CourseDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.edu.controller.admin.course.vo.*;

/**
 * 课程管理 Mapper
 *
 * @author 星汉管理员
 */
@Mapper
public interface CourseMapper extends BaseMapperX<CourseDO> {

    default PageResult<CourseDO> selectPage(CoursePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<CourseDO>()
//                .eqIfPresent(CourseDO::getTitle, reqVO.getTitle())
                .likeIfPresent(CourseDO::getTitle, reqVO.getTitle())
                .eqIfPresent(CourseDO::getCateId, reqVO.getCateId())
                .likeIfPresent(CourseDO::getCateName, reqVO.getCateName())
                .eqIfPresent(CourseDO::getCoverUrl, reqVO.getCoverUrl())
                .eqIfPresent(CourseDO::getCoursewareQty, reqVO.getCoursewareQty())
                .eqIfPresent(CourseDO::getLength, reqVO.getLength())
                .eqIfPresent(CourseDO::getLearnProgress, reqVO.getLearnProgress())
                .eqIfPresent(CourseDO::getLearnUserQty, reqVO.getLearnUserQty())
                .eqIfPresent(CourseDO::getLearnCompleteUserQty, reqVO.getLearnCompleteUserQty())
                .eqIfPresent(CourseDO::getCourseStatus, reqVO.getCourseStatus())
                .eqIfPresent(CourseDO::getStatus, reqVO.getStatus())
                .eqIfPresent(CourseDO::getRemark, reqVO.getRemark())
                .betweenIfPresent(CourseDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(CourseDO::getId));
    }

}