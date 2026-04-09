package cn.iocoder.yudao.module.erp.service.laserpatentfiles;

import cn.iocoder.yudao.framework.common.enums.FileStoreModuleConstants;
import cn.iocoder.yudao.framework.common.util.io.FileUploadUtils;
import cn.iocoder.yudao.framework.web.config.FileStorageConfig;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.io.File;
import java.util.*;
import cn.iocoder.yudao.module.erp.controller.admin.laserpatentfiles.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.laserpatentfiles.LaserPatentFilesDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.erp.dal.mysql.laserpatentfiles.LaserPatentFilesMapper;
import org.springframework.web.multipart.MultipartFile;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.erp.enums.ErrorCodeConstants.*;

/**
 * 激光专利文件 Service 实现类
 *
 * @author 星汉管理员
 */
@Service
@Validated
@Slf4j
public class LaserPatentFilesServiceImpl implements LaserPatentFilesService {

    @Resource
    private FileStorageConfig fsConfig;

    @Resource
    private LaserPatentFilesMapper laserPatentFilesMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createLaserPatentFiles(LaserPatentFilesSaveReqVO createReqVO) {
        // 插入
        LaserPatentFilesDO laserPatentFiles = BeanUtils.toBean(createReqVO, LaserPatentFilesDO.class);
        laserPatentFilesMapper.insert(laserPatentFiles);
        // 返回
        return laserPatentFiles.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateLaserPatentFiles(LaserPatentFilesSaveReqVO updateReqVO) {
        // 校验存在
        validateLaserPatentFilesExists(updateReqVO.getId());
        // 更新
        LaserPatentFilesDO updateObj = BeanUtils.toBean(updateReqVO, LaserPatentFilesDO.class);
        laserPatentFilesMapper.updateById(updateObj);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteLaserPatentFiles(Long id) {
        // 校验存在
        validateLaserPatentFilesExists(id);
        // 删除
        laserPatentFilesMapper.deleteById(id);
    }

    private void validateLaserPatentFilesExists(Long id) {
        if (laserPatentFilesMapper.selectById(id) == null) {
            throw exception(LASER_PATENT_FILES_NOT_EXISTS);
        }
    }

    @Override
    public LaserPatentFilesDO getLaserPatentFiles(Long id) {
        return laserPatentFilesMapper.selectById(id);
    }

    @Override
    public PageResult<LaserPatentFilesDO> getLaserPatentFilesPage(LaserPatentFilesPageReqVO pageReqVO) {
        return laserPatentFilesMapper.selectPage(pageReqVO);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void uploadFile(MultipartFile file){
        if(file == null || file.isEmpty()){
            throw exception(FILE_IS_NULL);
        }
        LaserPatentFilesDO lpDo = buildLaserPatentFilesDO(file);
        FileUploadUtils.storeFile(file,lpDo.getFileAbsPath());
        laserPatentFilesMapper.insert(lpDo);
    }

    private LaserPatentFilesDO buildLaserPatentFilesDO(MultipartFile file){
        final String moduleName = FileStoreModuleConstants.ERP_PATENT;
        final String baseDir = FileUploadUtils.removeSuffixIfExists(fsConfig.getBaseDir(),"/","\\", File.separator);
        final String baseUrl = FileUploadUtils.removeSuffixIfExists(fsConfig.getBaseUrl(),"/",File.separator);
        final String urlCxtPath = FileUploadUtils.removeSuffixIfExists(fsConfig.getUrlContextPath(),"/",File.separator);

        String orgFileName = file.getOriginalFilename();
        String fileExt = FileUploadUtils.getFileExt(orgFileName);
        String newFileName = FileUploadUtils.generateStorageFileName(fileExt);
        String absPath = FileUploadUtils.buildAbsolutePath(baseDir,moduleName,newFileName);
        String relaPath = FileUploadUtils.buildRelativePath(moduleName,newFileName);
        String fileUrl = FileUploadUtils.buildUrl(baseUrl, urlCxtPath, relaPath);

        return LaserPatentFilesDO.builder()
                .noticeNo(extractNoticeNo(orgFileName))
                .fileName(orgFileName)
                .fileRalePath(relaPath)
                .fileAbsPath(absPath)
                .fileExt(fileExt)
                .fileUrl(fileUrl)
                .fileSize(file.getSize())
                .build();
    }

    private String extractNoticeNo(String fileName){
        if(StringUtils.isBlank(fileName)){
            return null;
        }
        if(fileName.contains("-")){
            fileName = fileName.substring(fileName.indexOf("-") + 1);
        }
        return fileName.substring(0, fileName.indexOf("."));
    }

}