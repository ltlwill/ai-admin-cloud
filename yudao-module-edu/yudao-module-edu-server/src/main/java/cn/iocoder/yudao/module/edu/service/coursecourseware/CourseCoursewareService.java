package cn.iocoder.yudao.module.edu.service.coursecourseware;

import java.util.*;
import jakarta.validation.*;
import cn.iocoder.yudao.module.edu.controller.admin.coursecourseware.vo.*;
import cn.iocoder.yudao.module.edu.dal.dataobject.coursecourseware.CourseCoursewareDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;

/**
 * 课程与课件关系 Service 接口
 *
 * @author 星汉管理员
 */
public interface CourseCoursewareService {

    /**
     * 创建课程与课件关系
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createCourseCourseware(@Valid CourseCoursewareSaveReqVO createReqVO);

    /**
     * 更新课程与课件关系
     *
     * @param updateReqVO 更新信息
     */
    void updateCourseCourseware(@Valid CourseCoursewareSaveReqVO updateReqVO);

    /**
     * 删除课程与课件关系
     *
     * @param id 编号
     */
    void deleteCourseCourseware(Long id);

    /**
     * 获得课程与课件关系
     *
     * @param id 编号
     * @return 课程与课件关系
     */
    CourseCoursewareDO getCourseCourseware(Long id);

    /**
     * 获得课程与课件关系分页
     *
     * @param pageReqVO 分页查询
     * @return 课程与课件关系分页
     */
    PageResult<CourseCoursewareDO> getCourseCoursewarePage(CourseCoursewarePageReqVO pageReqVO);

}