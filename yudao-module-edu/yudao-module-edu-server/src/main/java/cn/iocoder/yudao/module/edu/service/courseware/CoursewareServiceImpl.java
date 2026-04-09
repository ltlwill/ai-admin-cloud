package cn.iocoder.yudao.module.edu.service.courseware;

import cn.iocoder.yudao.framework.common.enums.FileStoreModuleConstants;
import cn.iocoder.yudao.framework.common.util.io.FileUploadUtils;
import cn.iocoder.yudao.framework.web.config.FileStorageConfig;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.io.File;
import java.io.IOException;
import java.util.List;

import cn.iocoder.yudao.module.edu.controller.admin.courseware.vo.*;
import cn.iocoder.yudao.module.edu.dal.dataobject.courseware.CoursewareDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.edu.dal.mysql.courseware.CoursewareMapper;
import org.springframework.web.multipart.MultipartFile;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.edu.enums.ErrorCodeConstants.*;

/**
 * 课件管理 Service 实现类
 *
 * @author 星汉管理员
 */
@Slf4j
@Service
@Validated
public class CoursewareServiceImpl implements CoursewareService {

    @Resource
    private FileStorageConfig fsConfig;

    @Resource
    private CoursewareMapper coursewareMapper;

    @Override
    public Long createCourseware(CoursewareSaveReqVO createReqVO) {
        // 插入
        CoursewareDO courseware = BeanUtils.toBean(createReqVO, CoursewareDO.class);
        coursewareMapper.insert(courseware);
        // 返回
        return courseware.getId();
    }

    @Override
    public void updateCourseware(CoursewareSaveReqVO updateReqVO) {
        // 校验存在
        validateCoursewareExists(updateReqVO.getId());
        // 更新
        CoursewareDO updateObj = BeanUtils.toBean(updateReqVO, CoursewareDO.class);
        coursewareMapper.updateById(updateObj);
    }

    @Override
    public void deleteCourseware(Long id) {
        // 校验存在
        validateCoursewareExists(id);
        // 删除
        coursewareMapper.deleteById(id);
    }

    private void validateCoursewareExists(Long id) {
        if (coursewareMapper.selectById(id) == null) {
            throw exception(COURSEWARE_NOT_EXISTS);
        }
    }

    @Override
    public CoursewareDO getCourseware(Long id) {
        return coursewareMapper.selectById(id);
    }

    @Override
    public PageResult<CoursewareDO> getCoursewarePage(CoursewarePageReqVO pageReqVO) {
        return coursewareMapper.selectPage(pageReqVO);
    }

    @Override
    public List<CoursewareDO> getSimpleCoursewareList(CoursewarePageReqVO pageReqVO){
        return coursewareMapper.selectList(pageReqVO);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void uploadFile(MultipartFile file,CoursewareSaveReqVO reqVO) throws IOException {
        if(file == null || file.isEmpty()){
            throw exception(FILE_IS_NULL);
        }
        log.error("file name: {}", file.getOriginalFilename());
        CoursewareDO cwDo = buildCoursewareDO(file,reqVO);
        FileUploadUtils.storeFile(file,cwDo.getFileAbsPath());
        coursewareMapper.insert(cwDo);
    }

    private CoursewareDO buildCoursewareDO(MultipartFile file,CoursewareSaveReqVO reqVO){
        final String moduleName = FileStoreModuleConstants.EDU;
        final String baseDir = FileUploadUtils.removeSuffixIfExists(fsConfig.getBaseDir(),"/","\\",File.separator);
        final String baseUrl = FileUploadUtils.removeSuffixIfExists(fsConfig.getBaseUrl(),"/",File.separator);
        final String urlCxtPath = FileUploadUtils.removeSuffixIfExists(fsConfig.getUrlContextPath(),"/",File.separator);

        String orgFileName = file.getOriginalFilename();
        String fileExt = FileUploadUtils.getFileExt(orgFileName);
        String newFileName = FileUploadUtils.generateStorageFileName(fileExt);
        String absPath = FileUploadUtils.buildAbsolutePath(baseDir,moduleName,newFileName);
        String relaPath = FileUploadUtils.buildRelativePath(moduleName,newFileName);
        String fileUrl = FileUploadUtils.buildUrl(baseUrl, urlCxtPath, relaPath);

        CoursewareDO cwDO = BeanUtils.toBean(reqVO, CoursewareDO.class);
        cwDO.setFileName(orgFileName);
        cwDO.setFileRalePath(relaPath);
        cwDO.setFileAbsPath(absPath);
        cwDO.setFileExt(fileExt);
        cwDO.setFileUrl(fileUrl);
        cwDO.setFileSize(file.getSize());

        return cwDO;
    }


}