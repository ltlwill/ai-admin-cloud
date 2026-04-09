package cn.iocoder.yudao.module.erp.dal.mysql.cloudstorage;

import java.util.*;

import cn.hutool.core.collection.CollectionUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.SortingField;
import cn.iocoder.yudao.framework.datapermission.core.annotation.DataPermission;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.security.core.LoginUser;
import cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils;
import cn.iocoder.yudao.module.erp.dal.dataobject.cloudstorage.CloudStorageDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.erp.controller.admin.cloudstorage.vo.*;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

/**
 * 网盘 Mapper
 *
 * @author 星汉管理员
 */
@Mapper
public interface CloudStorageMapper extends BaseMapperX<CloudStorageDO> {

    @DataPermission
    default PageResult<CloudStorageDO> selectPage(CloudStoragePageReqVO reqVO) {
        return selectPage(reqVO, buildQueryWrapper(reqVO));
    }

    default LambdaQueryWrapperX buildQueryWrapper(CloudStoragePageReqVO reqVO) {
        final LambdaQueryWrapperX<CloudStorageDO> wrapper = new LambdaQueryWrapperX<CloudStorageDO>()
                .eqIfPresent(CloudStorageDO::getFileId, reqVO.getFileId())
                .likeIfPresent(CloudStorageDO::getFileName, reqVO.getFileName())
                .eqIfPresent(CloudStorageDO::getFileUrl, reqVO.getFileUrl())
                .eqIfPresent(CloudStorageDO::getFileExt, reqVO.getFileExt())
                .eqIfPresent(CloudStorageDO::getFileSize, reqVO.getFileSize())
                .eqIfPresent(CloudStorageDO::getFileType, reqVO.getFileType())
                .eqIfPresent(CloudStorageDO::getParentId, reqVO.getParentId())
                .likeIfPresent(CloudStorageDO::getParentName, reqVO.getParentName())
                .eqIfPresent(CloudStorageDO::getDeptId, reqVO.getDeptId())
                .likeIfPresent(CloudStorageDO::getDeptName, reqVO.getDeptName())
                .eqIfPresent(CloudStorageDO::getFolderFullPath, reqVO.getFolderFullPath())
                .likeIfPresent(CloudStorageDO::getCreatorName, reqVO.getCreatorName())
                .likeIfPresent(CloudStorageDO::getUpdaterName, reqVO.getUpdaterName())
                .eqIfPresent(CloudStorageDO::getStatus, reqVO.getStatus())
                .eq(CloudStorageDO::getDeleted, reqVO.getDeleted() == null ? 0 : reqVO.getDeleted())
                .eqIfPresent(CloudStorageDO::getRemark, reqVO.getRemark())
                .betweenIfPresent(CloudStorageDO::getCreateTime, reqVO.getCreateTime())
                .betweenIfPresent(CloudStorageDO::getUpdateTime, reqVO.getUpdateTime());
        String[] includeExts = reqVO.getIncludeExts();
        String[] excludeExts = reqVO.getExcludeExts();
        if(includeExts != null && includeExts.length > 0){
            wrapper.in(CloudStorageDO::getFileExt, includeExts);
        }
        if(excludeExts != null && excludeExts.length > 0){
            wrapper.notIn(CloudStorageDO::getFileExt, excludeExts);
        }
//        if(reqVO.getUserType() != null){
//            LoginUser loginUser = SecurityFrameworkUtils.getLoginUser();
//            final String userId = loginUser == null ? null : loginUser.getId() + "";
//            final String deptId = loginUser == null ? null : loginUser.getInfo().get("deptId");
//            if(reqVO.getUserType() == CloudStoragePageReqVO.UserType.DEPT_ADMIN){
//                wrapper.eq(CloudStorageDO::getDeptId, deptId);
//            }else if(reqVO.getUserType() == CloudStoragePageReqVO.UserType.REGULAR_USER){
//                wrapper.eq(CloudStorageDO::getCreator, userId);
//            }
//        }
        List<SortingField> sortingFields = reqVO.getSortingFields();
        if(CollectionUtil.isEmpty(sortingFields)){
            wrapper.orderByDesc(CloudStorageDO::getUpdateTime);
        }
        return wrapper;
    }

    void updateDeletedStatus(@Param("id") Long id, @Param("deleted") Boolean deleted);
}