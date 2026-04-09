package cn.iocoder.yudao.module.edu.service.coverimage;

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
import cn.iocoder.yudao.module.edu.controller.admin.coverimage.vo.*;
import cn.iocoder.yudao.module.edu.dal.dataobject.coverimage.CoverImageDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.edu.dal.mysql.coverimage.CoverImageMapper;
import org.springframework.web.multipart.MultipartFile;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.edu.enums.ErrorCodeConstants.*;

/**
 * 封面图 Service 实现类
 *
 * @author 星汉管理员
 */
@Service
@Validated
@Slf4j
public class CoverImageServiceImpl implements CoverImageService {

    @Resource
    private FileStorageConfig fsConfig;

    @Resource
    private CoverImageMapper coverImageMapper;

    @Override
    public Long createCoverImage(CoverImageSaveReqVO createReqVO) {
        // 插入
        CoverImageDO coverImage = BeanUtils.toBean(createReqVO, CoverImageDO.class);
        coverImageMapper.insert(coverImage);
        // 返回
        return coverImage.getId();
    }

    @Override
    public void updateCoverImage(CoverImageSaveReqVO updateReqVO) {
        // 校验存在
        validateCoverImageExists(updateReqVO.getId());
        // 更新
        CoverImageDO updateObj = BeanUtils.toBean(updateReqVO, CoverImageDO.class);
        coverImageMapper.updateById(updateObj);
    }

    @Override
    public void deleteCoverImage(Long id) {
        // 校验存在
        validateCoverImageExists(id);
        // 删除
        coverImageMapper.deleteById(id);
    }

    private void validateCoverImageExists(Long id) {
        if (coverImageMapper.selectById(id) == null) {
            throw exception(COVER_IMAGE_NOT_EXISTS);
        }
    }

    @Override
    public CoverImageDO getCoverImage(Long id) {
        return coverImageMapper.selectById(id);
    }

    @Override
    public PageResult<CoverImageDO> getCoverImagePage(CoverImagePageReqVO pageReqVO) {
        return coverImageMapper.selectPage(pageReqVO);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public CoverImageDO uploadFile(MultipartFile file) throws IOException{
        if(file == null || file.isEmpty()){
            throw exception(FILE_IS_NULL);
        }
        log.error("file name: {}", file.getOriginalFilename());
        CoverImageDO cDo = buildCoverImageDO(file);
        FileUploadUtils.storeFile(file,cDo.getImageAbsPath());
        coverImageMapper.insert(cDo);
        return cDo;
    }

    private CoverImageDO buildCoverImageDO(MultipartFile file){
        final String moduleName = FileStoreModuleConstants.EDU;
        final String baseDir = FileUploadUtils.removeSuffixIfExists(fsConfig.getBaseDir(),"/","\\", File.separator);
        final String baseUrl = FileUploadUtils.removeSuffixIfExists(fsConfig.getBaseUrl(),"/",File.separator);
        final String urlCxtPath = FileUploadUtils.removeSuffixIfExists(fsConfig.getUrlContextPath(),"/",File.separator);

        String orgFileName = file.getOriginalFilename();
        String fileExt = FileUploadUtils.getFileExt(orgFileName);
        String newFileName = FileUploadUtils.generateStorageFileName(fileExt);
        String absPath = FileUploadUtils.buildAbsolutePath(baseDir,moduleName,newFileName);
        String ralePath = FileUploadUtils.buildRelativePath(moduleName,newFileName);
        String fileUrl = FileUploadUtils.buildUrl(baseUrl, urlCxtPath, ralePath);

        return CoverImageDO.builder()
                .imageName(orgFileName)
                .imageRalePath(ralePath)
                .imageAbsPath(absPath)
                .imageExt(fileExt)
                .imageUrl(fileUrl)
                .imageSize(file.getSize())
                .build();
    }
}