package cn.iocoder.yudao.module.edu.dal.mysql.coursecourseware;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.edu.dal.dataobject.coursecourseware.CourseCoursewareDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.edu.controller.admin.coursecourseware.vo.*;

import java.util.List;

/**
 * 课程与课件关系 Mapper
 *
 * @author 星汉管理员
 */
@Mapper
public interface CourseCoursewareMapper extends BaseMapperX<CourseCoursewareDO> {

    default PageResult<CourseCoursewareDO> selectPage(CourseCoursewarePageReqVO reqVO) {
        return selectPage(reqVO, buildLambdaQueryWrapperX(reqVO));
    }

    default List<CourseCoursewareDO> selectList(CourseCoursewarePageReqVO reqVO){
        return selectList(buildLambdaQueryWrapperX(reqVO));
    }

    default LambdaQueryWrapperX buildLambdaQueryWrapperX(CourseCoursewarePageReqVO reqVO) {
         return new LambdaQueryWrapperX<CourseCoursewareDO>()
                .eqIfPresent(CourseCoursewareDO::getCourseId, reqVO.getCourseId())
                .eqIfPresent(CourseCoursewareDO::getCoursewareId, reqVO.getCoursewareId())
                .eqIfPresent(CourseCoursewareDO::getSortOrder, reqVO.getSortOrder())
                .eqIfPresent(CourseCoursewareDO::getStatus, reqVO.getStatus())
                .eqIfPresent(CourseCoursewareDO::getRemark, reqVO.getRemark())
                .betweenIfPresent(CourseCoursewareDO::getCreateTime, reqVO.getCreateTime())
                 .orderByAsc(CourseCoursewareDO::getSortOrder);
    }

    void deleteByCourseId(Long courseId);

}