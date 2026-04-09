/**
 * @author TianLong Liu
 * @date 2025-11-03 11:49:36
 * @description
 */

package cn.iocoder.yudao.module.erp.service.filemanage;

import cn.hutool.core.io.FileUtil;
import cn.iocoder.yudao.framework.common.enums.FileStoreModuleConstants;
import cn.iocoder.yudao.framework.common.util.io.FileUploadUtils;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.web.config.FileStorageConfig;
import cn.iocoder.yudao.module.erp.controller.admin.filemanage.vo.UploadFileManageRespVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.filemanage.UploadFileManageDO;
import cn.iocoder.yudao.module.erp.dal.mysql.filemanage.UploadFileManageMapper;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.erp.enums.ErrorCodeConstants.*;

/**
 * @author TianLong Liu
 * @date 2025-11-03 11:49:36
 */
@Service
@Slf4j
public class UploadFileManageServiceImpl implements UploadFileManageService {

    @Resource
    private FileStorageConfig fsConfig;

    @Resource
    private UploadFileManageMapper uploadFileManageMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public UploadFileManageRespVO saveUploadFile(MultipartFile file, String type){
        if(file == null || file.isEmpty()){
            throw exception(FILE_IS_NULL);
        }
        return saveUploadFile(file, null, type);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public UploadFileManageRespVO saveUploadFileWithModuleName(MultipartFile file, String moduleName){
        return saveUploadFile(file, moduleName, null);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void physicalDeleteFile(Long id){
        UploadFileManageDO fileDo = uploadFileManageMapper.selectById(id);
        if(fileDo == null){
            return;
        }
        FileUtil.del(fileDo.getFileAbsPath());
        uploadFileManageMapper.deleteById(id);
    }

    private String buildPathByModuleName(String moduleName){
        if(StringUtils.isBlank(moduleName)){
            return FileStoreModuleConstants.ERP_COMMON_FILE;
        }
        StringBuilder sb = new StringBuilder();
        String[] arr = moduleName.split("\\.");
        for (int i = 0; i < arr.length; i++) {
            if(i == 0){
                sb.append(arr[i]);
            }else{
                sb.append(File.separator + arr[i]);
            }
        }
        return sb.toString();
    }

    private UploadFileManageRespVO saveUploadFile(MultipartFile file,String moduleName, String type){
        final String baseDir = FileUploadUtils.removeSuffixIfExists(fsConfig.getBaseDir(),"/","\\", File.separator);
        final String baseUrl = FileUploadUtils.removeSuffixIfExists(fsConfig.getBaseUrl(),"/",File.separator);
        final String urlCxtPath = FileUploadUtils.removeSuffixIfExists(fsConfig.getUrlContextPath(),"/",File.separator);
        moduleName = buildPathByModuleName(moduleName);

        String orgFileName = file.getOriginalFilename();
        String fileExt = FileUploadUtils.getFileExt(orgFileName);
        String newFileName = FileUploadUtils.generateStorageFileName(fileExt);
        String absPath = FileUploadUtils.buildAbsolutePath(baseDir,moduleName,newFileName);
        String relaPath = FileUploadUtils.buildRelativePath(moduleName,newFileName);
        String fileUrl = FileUploadUtils.buildUrl(baseUrl, urlCxtPath, relaPath);

        FileUploadUtils.storeFile(file,absPath);
        UploadFileManageDO uploadFileManageDO = UploadFileManageDO.builder()
                .fileName(orgFileName)
                .fileUrl(fileUrl)
                .fileExt(fileExt)
                .fileAbsPath(absPath)
                .fileRelaPath(relaPath)
                .fileSize(file.getSize())
                .build();
        uploadFileManageMapper.insert(uploadFileManageDO);
        UploadFileManageRespVO respVO = BeanUtils.toBean(uploadFileManageDO, UploadFileManageRespVO.class);
        respVO.setType(type);
        return respVO;
    }
}
