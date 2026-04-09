package cn.iocoder.yudao.module.erp.dal.mysql.laserpatentcategory;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.erp.dal.dataobject.laserpatentcategory.LaserPatentCategoryDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.erp.controller.admin.laserpatentcategory.vo.*;

/**
 * 激光专利分类信息 Mapper
 *
 * @author 星汉管理员
 */
@Mapper
public interface LaserPatentCategoryMapper extends BaseMapperX<LaserPatentCategoryDO> {

    default PageResult<LaserPatentCategoryDO> selectPage(LaserPatentCategoryPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<LaserPatentCategoryDO>()
                .eqIfPresent(LaserPatentCategoryDO::getNoticeNo, reqVO.getNoticeNo())
//                .eqIfPresent(LaserPatentCategoryDO::getNoticeTitle, reqVO.getNoticeTitle())
                .likeIfPresent(LaserPatentCategoryDO::getNoticeTitle, reqVO.getNoticeTitle())
                .betweenIfPresent(LaserPatentCategoryDO::getApplicationDate, reqVO.getApplicationDate())
                .betweenIfPresent(LaserPatentCategoryDO::getNoticeDate, reqVO.getNoticeDate())
                .betweenIfPresent(LaserPatentCategoryDO::getEstimatedMaturityDate, reqVO.getEstimatedMaturityDate())
//                .eqIfPresent(LaserPatentCategoryDO::getPatentee, reqVO.getPatentee())
                .likeIfPresent(LaserPatentCategoryDO::getPatentee, reqVO.getPatentee())
//                .eqIfPresent(LaserPatentCategoryDO::getIpcCategoryNo, reqVO.getIpcCategoryNo())
                .likeIfPresent(LaserPatentCategoryDO::getIpcCategoryNo, reqVO.getIpcCategoryNo())
//                .eqIfPresent(LaserPatentCategoryDO::getInventor, reqVO.getInventor())
                .likeIfPresent(LaserPatentCategoryDO::getInventor, reqVO.getInventor())
                .eqIfPresent(LaserPatentCategoryDO::getSummary, reqVO.getSummary())
                .eqIfPresent(LaserPatentCategoryDO::getFirstClaim, reqVO.getFirstClaim())
                .eqIfPresent(LaserPatentCategoryDO::getApplicationNo, reqVO.getApplicationNo())
//                .eqIfPresent(LaserPatentCategoryDO::getNoticeTitleZh, reqVO.getNoticeTitleZh())
                .likeIfPresent(LaserPatentCategoryDO::getNoticeTitleZh, reqVO.getNoticeTitleZh())
//                .eqIfPresent(LaserPatentCategoryDO::getSummaryZh, reqVO.getSummaryZh())
                .likeIfPresent(LaserPatentCategoryDO::getSummaryZh, reqVO.getSummaryZh())
                .betweenIfPresent(LaserPatentCategoryDO::getAuthDate, reqVO.getAuthDate())
                .eqIfPresent(LaserPatentCategoryDO::getLegalStatus, reqVO.getLegalStatus())
                .eqIfPresent(LaserPatentCategoryDO::getCategoryName, reqVO.getCategoryName())
                .eqIfPresent(LaserPatentCategoryDO::getLaserApplyCategory, reqVO.getLaserApplyCategory())
                .eqIfPresent(LaserPatentCategoryDO::getAcceptingBureau, reqVO.getAcceptingBureau())
                .eqIfPresent(LaserPatentCategoryDO::getPatentValue, reqVO.getPatentValue())
                .eqIfPresent(LaserPatentCategoryDO::getOriginalPatentee, reqVO.getOriginalPatentee())
                .eqIfPresent(LaserPatentCategoryDO::getStatus, reqVO.getStatus())
                .eqIfPresent(LaserPatentCategoryDO::getRemark, reqVO.getRemark())
                .betweenIfPresent(LaserPatentCategoryDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(LaserPatentCategoryDO::getId));
    }

}