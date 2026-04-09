package cn.iocoder.yudao.module.edu.service.course;

import cn.iocoder.yudao.module.edu.controller.admin.coursecourseware.vo.CourseCoursewarePageReqVO;
import cn.iocoder.yudao.module.edu.controller.admin.coursecourseware.vo.CourseCoursewareSaveReqVO;
import cn.iocoder.yudao.module.edu.dal.dataobject.coursecourseware.CourseCoursewareDO;
import cn.iocoder.yudao.module.edu.dal.dataobject.courseware.CoursewareDO;
import cn.iocoder.yudao.module.edu.dal.mysql.coursecourseware.CourseCoursewareMapper;
import cn.iocoder.yudao.module.edu.dal.mysql.courseware.CoursewareMapper;
import jakarta.validation.Valid;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

import cn.iocoder.yudao.module.edu.controller.admin.course.vo.*;
import cn.iocoder.yudao.module.edu.dal.dataobject.course.CourseDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.edu.dal.mysql.course.CourseMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.edu.enums.ErrorCodeConstants.*;

/**
 * 课程管理 Service 实现类
 *
 * @author 星汉管理员
 */
@Service
@Validated
public class CourseServiceImpl implements CourseService {

    @Resource
    private CourseMapper courseMapper;

    @Resource
    private CoursewareMapper coursewareMapper;

    @Resource
    private CourseCoursewareMapper courseCoursewareMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createCourse(CourseSaveReqVO createReqVO) {
        // 插入
        CourseDO course = BeanUtils.toBean(createReqVO, CourseDO.class);
        courseMapper.insert(course);
        final Long id = course.getId();
        // 保存课程与课件关系
        List<CourseCoursewareSaveReqVO> ccvoList = createReqVO.getCourseCoursewareList();
        if(CollectionUtils.isNotEmpty(ccvoList)){
            ccvoList.forEach(ccvo -> ccvo.setCourseId(id));
            List<CourseCoursewareDO> doList = BeanUtils.toBean(ccvoList,CourseCoursewareDO.class);
            courseCoursewareMapper.insertBatch(doList);
        }
        // 返回
        return id;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateCourse(CourseSaveReqVO updateReqVO) {
        // 校验存在
        validateCourseExists(updateReqVO.getId());
        // 更新
        CourseDO updateObj = BeanUtils.toBean(updateReqVO, CourseDO.class);
        courseMapper.updateById(updateObj);
        courseCoursewareMapper.deleteByCourseId(updateObj.getId());
        List<CourseCoursewareSaveReqVO> ccvoList = updateReqVO.getCourseCoursewareList();
        if(CollectionUtils.isNotEmpty(ccvoList)){
            ccvoList.forEach(ccvo -> ccvo.setCourseId(updateObj.getId()));
            List<CourseCoursewareDO> doList = BeanUtils.toBean(ccvoList,CourseCoursewareDO.class);
            courseCoursewareMapper.insertBatch(doList);
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateCourseStatus(@Valid Long id, Integer courseStatus, boolean validate){
        Objects.requireNonNull(id);
        Objects.requireNonNull(courseStatus);
        validateCourseExists(id);
        if(validate){
            CourseRespVO vo = getCourseEntity(id);
            if(StringUtils.isBlank(vo.getCoverUrl())){
                throw exception(COVER_IMAGE_NOT_ALLOW_NULL);
            }
            if(CollectionUtils.isEmpty(vo.getCourseCoursewareList())){
                throw exception(COURSEWARE_NOT_ALLOW_NULL);
            }
        }
        courseMapper.updateById(CourseDO.builder().id(id).courseStatus(courseStatus).build());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteCourse(Long id) {
        // 校验存在
        validateCourseExists(id);
        // 删除
        courseMapper.deleteById(id);
    }

    private void validateCourseExists(Long id) {
        if (courseMapper.selectById(id) == null) {
            throw exception(COURSE_NOT_EXISTS);
        }
    }

    @Override
    public CourseDO getCourse(Long id) {
        return courseMapper.selectById(id);
    }

    @Override
    public CourseRespVO getCourseEntity(Long id){
        CourseDO courseDO = getCourse(id);
        if(null == courseDO){
            return null;
        }
        CourseRespVO respVO = BeanUtils.toBean(courseDO, CourseRespVO.class);
        List<CourseCoursewareDO> doList = courseCoursewareMapper.selectList(
                CourseCoursewarePageReqVO.builder()
                .courseId(respVO.getId())
                .build());
        if(CollectionUtils.isNotEmpty(doList)){
            List<Long> coursewareIdList = doList
                    .stream()
                    .map(item -> item.getCoursewareId())
                    .collect(Collectors.toList());
            List<CoursewareDO> coursewareDOList = coursewareMapper.selectByIds(coursewareIdList);
            Map<Long,CoursewareDO> coursewareMap = Optional.ofNullable(coursewareDOList).orElse(Collections.emptyList())
                    .stream()
                    .collect(Collectors.toMap(CoursewareDO::getId, Function.identity()));
            List<CourseCoursewareSaveReqVO> voList = BeanUtils.toBean(doList,CourseCoursewareSaveReqVO.class);
            voList.forEach(vo -> {
                CoursewareDO coursewareDO = coursewareMap.get(vo.getCoursewareId());
                if(null != coursewareDO){
                    vo.setCoursewareTitle(coursewareDO.getTitle());
                    vo.setCoursewareUrl(coursewareDO.getFileUrl());
                    vo.setCoursewareExt(coursewareDO.getFileExt());
                }
            });
            respVO.setCourseCoursewareList(voList);
        }
        return respVO;
    }

    @Override
    public PageResult<CourseDO> getCoursePage(CoursePageReqVO pageReqVO) {
        return courseMapper.selectPage(pageReqVO);
    }

}