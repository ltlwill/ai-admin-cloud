package cn.iocoder.yudao.module.erp.service.cloudstorage;

import cn.hutool.core.collection.CollectionUtil;
import cn.iocoder.yudao.framework.common.util.date.ChinaTimeUtils;
import cn.iocoder.yudao.framework.security.core.LoginUser;
import cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils;
import cn.iocoder.yudao.module.erp.controller.admin.filemanage.vo.UploadFileManageRespVO;
import cn.iocoder.yudao.module.erp.service.filemanage.UploadFileManageService;
import jakarta.validation.Valid;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import cn.iocoder.yudao.module.erp.controller.admin.cloudstorage.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.cloudstorage.CloudStorageDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.erp.dal.mysql.cloudstorage.CloudStorageMapper;
import org.springframework.web.multipart.MultipartFile;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.erp.enums.ErrorCodeConstants.*;

/**
 * 网盘 Service 实现类
 *
 * @author 星汉管理员
 */
@Service
@Validated
public class CloudStorageServiceImpl implements CloudStorageService {

    private static final String MODULE_NAME = "erp.cloud-storage";

    @Resource
    private CloudStorageMapper cloudStorageMapper;

    @Resource
    private UploadFileManageService uploadFileManageService;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createCloudStorage(CloudStorageSaveReqVO createReqVO) {
        // 插入
        CloudStorageDO cloudStorage = BeanUtils.toBean(createReqVO, CloudStorageDO.class);
        cloudStorageMapper.insert(cloudStorage);
        // 返回
        return cloudStorage.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createFolder(@Valid CloudStorageSaveReqVO createReqVO){
        CloudStorageDO cloudStorageDo = BeanUtils.toBean(createReqVO, CloudStorageDO.class);
        setUserAndDeptInfo(cloudStorageDo);
        cloudStorageMapper.insert(cloudStorageDo);
        return cloudStorageDo.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateCloudStorage(CloudStorageSaveReqVO updateReqVO) {
        // 校验存在
        validateCloudStorageExists(updateReqVO.getId());
        // 更新
        CloudStorageDO updateObj = BeanUtils.toBean(updateReqVO, CloudStorageDO.class);
        cloudStorageMapper.updateById(updateObj);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateFolder(@Valid CloudStorageSaveReqVO createReqVO){
        validateCloudStorageExists(createReqVO.getId());
        CloudStorageDO cloudStorageDo = BeanUtils.toBean(createReqVO, CloudStorageDO.class);
        setUserAndDeptInfo(cloudStorageDo);
        cloudStorageMapper.updateById(cloudStorageDo);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteCloudStorage(Long id, boolean realDelete) {
        // 校验存在
        validateCloudStorageExists(id);
        // 删除
        if(realDelete) {
            recursivePhysicalDeleteFile(id);
        }else{
            recursiveLogicDeletedFile(id);
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void batchDeleteCloudStorage(List<Long> ids, boolean realDelete){
        if(CollectionUtil.isEmpty(ids)){
            return;
        }
        ids.forEach(id -> deleteCloudStorage(id, realDelete));
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void recursiveLogicDeletedFile(Long id){
        CloudStorageDO cloudStorageDo = validateAndGetCloudStorageDO(id);
        if(cloudStorageDo.getFileType() != null && cloudStorageDo.getFileType() == CloudStorageDO.FileType.FOLDER){
            List<CloudStorageDO> children = cloudStorageMapper.selectList(CloudStorageDO::getParentId, id);
            Optional.ofNullable(children).orElse(Collections.emptyList())
                    .forEach(child -> recursiveLogicDeletedFile(child.getId()));
        }
        LoginUser loginUser = SecurityFrameworkUtils.getLoginUser();
        final String userId = loginUser == null ? null : loginUser.getId() + "";
        final String userName = loginUser == null ? null : loginUser.getInfo().get("nickname");
        CloudStorageDO newDo = CloudStorageDO.builder()
                .id(id)
                .deletedBy(userId)
                .deletedName(userName)
                .deletedTime(ChinaTimeUtils.getCurrentChinaTime())
                .build();
        cloudStorageMapper.updateById(newDo);
        cloudStorageMapper.updateDeletedStatus(id ,true);
    }
    /**
     * 递归物理删除文件
     * @param id
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void recursivePhysicalDeleteFile(Long id){
        CloudStorageDO cloudStorageDo = validateAndGetCloudStorageDO(id);
        if(cloudStorageDo.getFileType() != null && cloudStorageDo.getFileType() == CloudStorageDO.FileType.FOLDER){
            List<CloudStorageDO> children = cloudStorageMapper.selectList(CloudStorageDO::getParentId, id);
            Optional.ofNullable(children).orElse(Collections.emptyList())
                    .forEach(child -> recursivePhysicalDeleteFile(child.getId()));
        }else{
            uploadFileManageService.physicalDeleteFile(cloudStorageDo.getFileId());
        }
        cloudStorageMapper.deleteById(id);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void recoverCloudStorage(Long id){
        recursiveRecoverFile(id);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void batchRecoverCloudStorage(List<Long> ids){
        if(CollectionUtil.isEmpty(ids)){
            return;
        }
        ids.forEach(this::recursiveRecoverFile);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void recursiveRecoverFile(Long id){
        CloudStorageDO cloudStorageDo = validateAndGetCloudStorageDO(id);
        if(cloudStorageDo.getFileType() != null && cloudStorageDo.getFileType() == CloudStorageDO.FileType.FOLDER){
            List<CloudStorageDO> children = cloudStorageMapper.selectList(CloudStorageDO::getParentId, id);
            Optional.ofNullable(children).orElse(Collections.emptyList())
                    .forEach(child -> recursiveRecoverFile(child.getId()));
        }
        cloudStorageMapper.updateDeletedStatus(id ,false);
    }

    private CloudStorageDO validateAndGetCloudStorageDO(Long id){
        CloudStorageDO cloudStorageDo = cloudStorageMapper.selectById(id);
        if(cloudStorageDo == null){
            throw exception(CLOUD_STORAGE_NOT_EXISTS);
        }
        return cloudStorageDo;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void clearRecycleBin(List<Long> ids){
        if(CollectionUtil.isEmpty(ids)){
            return;
        }
        ids.forEach(id -> recursivePhysicalDeleteFile(id));
    }

    private void validateCloudStorageExists(Long id) {
        if (cloudStorageMapper.selectById(id) == null) {
            throw exception(CLOUD_STORAGE_NOT_EXISTS);
        }
    }

    @Override
    public CloudStorageDO getCloudStorage(Long id) {
        return cloudStorageMapper.selectById(id);
    }

    @Override
    public PageResult<CloudStorageDO> getCloudStoragePage(CloudStoragePageReqVO pageReqVO) {
        return cloudStorageMapper.selectPage(pageReqVO);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public CloudStorageRespVO uploadFile(MultipartFile file, CloudStorageSaveReqVO reqVO){
        UploadFileManageRespVO uploadVo = uploadFileManageService.saveUploadFileWithModuleName(file, MODULE_NAME);
        CloudStorageDO cloudStorageDo = BeanUtils.toBean(uploadVo, CloudStorageDO.class);
        cloudStorageDo.setId(null);
        cloudStorageDo.setFileId(uploadVo.getId());
        cloudStorageDo.setFileExt(StringUtils.isNotBlank(cloudStorageDo.getFileExt())
                ? cloudStorageDo.getFileExt().toLowerCase() : "");
        cloudStorageDo.setParentId(reqVO.getParentId());
        cloudStorageDo.setParentName(reqVO.getParentName());
        cloudStorageDo.setFolderFullPath(reqVO.getFolderFullPath());
        setUserAndDeptInfo(cloudStorageDo);
        cloudStorageMapper.insert(cloudStorageDo);
        return BeanUtils.toBean(cloudStorageDo, CloudStorageRespVO.class);
    }

    private void setUserAndDeptInfo(CloudStorageDO cloudStorageDo){
        LoginUser loginUser = SecurityFrameworkUtils.getLoginUser();
        final String userId = loginUser == null ? null : loginUser.getId() + "";
        final String userName = loginUser == null ? null : loginUser.getInfo().get("nickname");
        final String deptId = loginUser == null ? null : loginUser.getInfo().get("deptId");
        cloudStorageDo.setCreatorName(userName);
        cloudStorageDo.setUpdaterName(userName);
        cloudStorageDo.setDeptId(StringUtils.isBlank(deptId) ? null : Long.parseLong(deptId));
    }

}