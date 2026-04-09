package cn.iocoder.yudao.module.edu.service.coursecourseware;

import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import cn.iocoder.yudao.module.edu.controller.admin.coursecourseware.vo.*;
import cn.iocoder.yudao.module.edu.dal.dataobject.coursecourseware.CourseCoursewareDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.edu.dal.mysql.coursecourseware.CourseCoursewareMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.edu.enums.ErrorCodeConstants.*;

/**
 * 课程与课件关系 Service 实现类
 *
 * @author 星汉管理员
 */
@Service
@Validated
public class CourseCoursewareServiceImpl implements CourseCoursewareService {

    @Resource
    private CourseCoursewareMapper courseCoursewareMapper;

    @Override
    public Long createCourseCourseware(CourseCoursewareSaveReqVO createReqVO) {
        // 插入
        CourseCoursewareDO courseCourseware = BeanUtils.toBean(createReqVO, CourseCoursewareDO.class);
        courseCoursewareMapper.insert(courseCourseware);
        // 返回
        return courseCourseware.getId();
    }

    @Override
    public void updateCourseCourseware(CourseCoursewareSaveReqVO updateReqVO) {
        // 校验存在
        validateCourseCoursewareExists(updateReqVO.getId());
        // 更新
        CourseCoursewareDO updateObj = BeanUtils.toBean(updateReqVO, CourseCoursewareDO.class);
        courseCoursewareMapper.updateById(updateObj);
    }

    @Override
    public void deleteCourseCourseware(Long id) {
        // 校验存在
        validateCourseCoursewareExists(id);
        // 删除
        courseCoursewareMapper.deleteById(id);
    }

    private void validateCourseCoursewareExists(Long id) {
        if (courseCoursewareMapper.selectById(id) == null) {
            throw exception(COURSE_COURSEWARE_NOT_EXISTS);
        }
    }

    @Override
    public CourseCoursewareDO getCourseCourseware(Long id) {
        return courseCoursewareMapper.selectById(id);
    }

    @Override
    public PageResult<CourseCoursewareDO> getCourseCoursewarePage(CourseCoursewarePageReqVO pageReqVO) {
        return courseCoursewareMapper.selectPage(pageReqVO);
    }

}