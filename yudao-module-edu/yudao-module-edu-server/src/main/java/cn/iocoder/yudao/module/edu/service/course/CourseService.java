package cn.iocoder.yudao.module.edu.service.course;

import java.util.*;
import jakarta.validation.*;
import cn.iocoder.yudao.module.edu.controller.admin.course.vo.*;
import cn.iocoder.yudao.module.edu.dal.dataobject.course.CourseDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;

/**
 * 课程管理 Service 接口
 *
 * @author 星汉管理员
 */
public interface CourseService {

    /**
     * 创建课程管理
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createCourse(@Valid CourseSaveReqVO createReqVO);

    /**
     * 更新课程管理
     *
     * @param updateReqVO 更新信息
     */
    void updateCourse(@Valid CourseSaveReqVO updateReqVO);

    /**
     * 更新课程状态
     */
    void updateCourseStatus(@Valid Long id,Integer courseStatus,boolean validate);

    /**
     * 删除课程管理
     *
     * @param id 编号
     */
    void deleteCourse(Long id);

    /**
     * 获得课程管理
     *
     * @param id 编号
     * @return 课程管理
     */
    CourseDO getCourse(Long id);


    CourseRespVO getCourseEntity(Long id);

    /**
     * 获得课程管理分页
     *
     * @param pageReqVO 分页查询
     * @return 课程管理分页
     */
    PageResult<CourseDO> getCoursePage(CoursePageReqVO pageReqVO);

}