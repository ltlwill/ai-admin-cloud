package cn.iocoder.yudao.module.erp.dal.mysql.laserpatentfiles;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.erp.dal.dataobject.laserpatentfiles.LaserPatentFilesDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.erp.controller.admin.laserpatentfiles.vo.*;

/**
 * 激光专利文件 Mapper
 *
 * @author 星汉管理员
 */
@Mapper
public interface LaserPatentFilesMapper extends BaseMapperX<LaserPatentFilesDO> {

    default PageResult<LaserPatentFilesDO> selectPage(LaserPatentFilesPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<LaserPatentFilesDO>()
                .eqIfPresent(LaserPatentFilesDO::getNoticeNo, reqVO.getNoticeNo())
                .likeIfPresent(LaserPatentFilesDO::getFileName, reqVO.getFileName())
                .eqIfPresent(LaserPatentFilesDO::getFileRalePath, reqVO.getFileRalePath())
                .eqIfPresent(LaserPatentFilesDO::getFileAbsPath, reqVO.getFileAbsPath())
                .eqIfPresent(LaserPatentFilesDO::getFileExt, reqVO.getFileExt())
                .eqIfPresent(LaserPatentFilesDO::getFileUrl, reqVO.getFileUrl())
                .eqIfPresent(LaserPatentFilesDO::getFileSize, reqVO.getFileSize())
                .eqIfPresent(LaserPatentFilesDO::getStatus, reqVO.getStatus())
                .eqIfPresent(LaserPatentFilesDO::getRemark, reqVO.getRemark())
                .betweenIfPresent(LaserPatentFilesDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(LaserPatentFilesDO::getId));
    }

}