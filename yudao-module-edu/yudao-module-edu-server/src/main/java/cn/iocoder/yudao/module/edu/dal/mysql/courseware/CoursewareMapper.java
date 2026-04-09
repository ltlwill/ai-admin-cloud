package cn.iocoder.yudao.module.edu.dal.mysql.courseware;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.edu.dal.dataobject.courseware.CoursewareDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.edu.controller.admin.courseware.vo.*;

/**
 * 课件管理 Mapper
 *
 * @author 星汉管理员
 */
@Mapper
public interface CoursewareMapper extends BaseMapperX<CoursewareDO> {

    default PageResult<CoursewareDO> selectPage(CoursewarePageReqVO reqVO) {
        return selectPage(reqVO, buildLambdaQueryWrapperX(reqVO));
    }

    default List<CoursewareDO> selectList(CoursewarePageReqVO reqVO) {
        return selectList(buildLambdaQueryWrapperX(reqVO));
    }

    default LambdaQueryWrapperX buildLambdaQueryWrapperX(CoursewarePageReqVO reqVO){
        return new LambdaQueryWrapperX<CoursewareDO>()
//                .eqIfPresent(CoursewareDO::getTitle, reqVO.getTitle())
                .likeIfPresent(CoursewareDO::getTitle, reqVO.getTitle())
                .eqIfPresent(CoursewareDO::getCateId, reqVO.getCateId())
                .likeIfPresent(CoursewareDO::getCateName, reqVO.getCateName())
                .likeIfPresent(CoursewareDO::getFileName, reqVO.getFileName())
                .eqIfPresent(CoursewareDO::getFileRalePath, reqVO.getFileRalePath())
                .eqIfPresent(CoursewareDO::getFileAbsPath, reqVO.getFileAbsPath())
                .eqIfPresent(CoursewareDO::getFileExt, reqVO.getFileExt())
                .eqIfPresent(CoursewareDO::getFileUrl, reqVO.getFileUrl())
                .eqIfPresent(CoursewareDO::getFileSize, reqVO.getFileSize())
                .eqIfPresent(CoursewareDO::getLength, reqVO.getLength())
                .eqIfPresent(CoursewareDO::getStatus, reqVO.getStatus())
                .eqIfPresent(CoursewareDO::getRemark, reqVO.getRemark())
                .betweenIfPresent(CoursewareDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(CoursewareDO::getId);
    }

}