package cn.iocoder.yudao.module.edu.dal.mysql.coverimage;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.edu.dal.dataobject.coverimage.CoverImageDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.edu.controller.admin.coverimage.vo.*;

/**
 * 封面图 Mapper
 *
 * @author 星汉管理员
 */
@Mapper
public interface CoverImageMapper extends BaseMapperX<CoverImageDO> {

    default PageResult<CoverImageDO> selectPage(CoverImagePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<CoverImageDO>()
                .likeIfPresent(CoverImageDO::getImageName, reqVO.getImageName())
                .eqIfPresent(CoverImageDO::getImageRalePath, reqVO.getImageRalePath())
                .eqIfPresent(CoverImageDO::getImageAbsPath, reqVO.getImageAbsPath())
                .eqIfPresent(CoverImageDO::getImageExt, reqVO.getImageExt())
                .eqIfPresent(CoverImageDO::getImageUrl, reqVO.getImageUrl())
                .eqIfPresent(CoverImageDO::getImageSize, reqVO.getImageSize())
                .eqIfPresent(CoverImageDO::getStatus, reqVO.getStatus())
                .eqIfPresent(CoverImageDO::getRemark, reqVO.getRemark())
                .betweenIfPresent(CoverImageDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(CoverImageDO::getId));
    }

}