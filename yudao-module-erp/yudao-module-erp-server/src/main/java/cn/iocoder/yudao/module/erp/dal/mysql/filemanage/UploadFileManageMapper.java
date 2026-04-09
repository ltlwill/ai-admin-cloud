package cn.iocoder.yudao.module.erp.dal.mysql.filemanage;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.erp.controller.admin.filemanage.vo.UploadFileManagePageReqVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.filemanage.UploadFileManageDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * 员工入职登记 Mapper
 *
 * @author 星汉管理员
 */
@Mapper
public interface UploadFileManageMapper extends BaseMapperX<UploadFileManageDO> {

    default PageResult<UploadFileManageDO> selectPage(UploadFileManagePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<UploadFileManageDO>()
                .likeIfPresent(UploadFileManageDO::getFileName, reqVO.getFileName())
                .eqIfPresent(UploadFileManageDO::getFileUrl, reqVO.getFileUrl())
                .eqIfPresent(UploadFileManageDO::getFileExt, reqVO.getFileExt())
                .eqIfPresent(UploadFileManageDO::getFileSize, reqVO.getFileSize())
                .eqIfPresent(UploadFileManageDO::getFileAbsPath, reqVO.getFileAbsPath())
                .eqIfPresent(UploadFileManageDO::getFileRelaPath, reqVO.getFileRelaPath())
                .orderByDesc(UploadFileManageDO::getId));
    }

    void physicalDelete(@Param("id") Long id);
}