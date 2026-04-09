package cn.iocoder.yudao.module.edu.service.courseware;

import java.io.IOException;
import java.util.*;
import jakarta.validation.*;
import cn.iocoder.yudao.module.edu.controller.admin.courseware.vo.*;
import cn.iocoder.yudao.module.edu.dal.dataobject.courseware.CoursewareDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

/**
 * 课件管理 Service 接口
 *
 * @author 星汉管理员
 */
public interface CoursewareService {

    /**
     * 创建课件管理
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createCourseware(@Valid CoursewareSaveReqVO createReqVO);

    /**
     * 更新课件管理
     *
     * @param updateReqVO 更新信息
     */
    void updateCourseware(@Valid CoursewareSaveReqVO updateReqVO);

    /**
     * 删除课件管理
     *
     * @param id 编号
     */
    void deleteCourseware(Long id);

    /**
     * 获得课件管理
     *
     * @param id 编号
     * @return 课件管理
     */
    CoursewareDO getCourseware(Long id);

    /**
     * 获得课件管理分页
     *
     * @param pageReqVO 分页查询
     * @return 课件管理分页
     */
    PageResult<CoursewareDO> getCoursewarePage(CoursewarePageReqVO pageReqVO);

    /**
     * 获得课件管理列表
     *
     * @param pageReqVO 查询参数
     * @return 课件管理列表
     */
    List<CoursewareDO> getSimpleCoursewareList(CoursewarePageReqVO pageReqVO);

    /**
     * 上传文件
     *
     **/
    void uploadFile(MultipartFile file,CoursewareSaveReqVO reqVO) throws IOException;

}