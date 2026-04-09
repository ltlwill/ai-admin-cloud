package cn.iocoder.yudao.module.erp.dal.mysql.rewardpunishmanage;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.erp.dal.dataobject.rewardpunishmanage.RewardPunishManageDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.erp.controller.admin.rewardpunishmanage.vo.*;

/**
 * 奖罚管理 Mapper
 *
 * @author 星汉管理员
 */
@Mapper
public interface RewardPunishManageMapper extends BaseMapperX<RewardPunishManageDO> {

    default PageResult<RewardPunishManageDO> selectPage(RewardPunishManagePageReqVO reqVO) {
        return selectPage(reqVO, buildeLambdaQueryWrapperX(reqVO));
    }

    default List<RewardPunishManageDO> selectListWithDefaultSort(RewardPunishManagePageReqVO reqVO) {
        return selectList(buildLambdaQueryWrapperXWithDefaultSort(reqVO));
    }

    default LambdaQueryWrapperX<RewardPunishManageDO> buildeLambdaQueryWrapperX(RewardPunishManagePageReqVO reqVO) {
        return new LambdaQueryWrapperX<RewardPunishManageDO>()
                .eqIfPresent(RewardPunishManageDO::getTitle, reqVO.getTitle())
                .likeIfPresent(RewardPunishManageDO::getUserName, reqVO.getUserName())
                .eqIfPresent(RewardPunishManageDO::getSortOrder, reqVO.getSortOrder())
                .eqIfPresent(RewardPunishManageDO::getPersonalDeed, reqVO.getPersonalDeed())
                .eqIfPresent(RewardPunishManageDO::getRewardContent, reqVO.getRewardContent())
                .eqIfPresent(RewardPunishManageDO::getAvatar, reqVO.getAvatar())
                .eqIfPresent(RewardPunishManageDO::getBackgroundImage, reqVO.getBackgroundImage())
                .eqIfPresent(RewardPunishManageDO::getOtherImage, reqVO.getOtherImage())
                .eqIfPresent(RewardPunishManageDO::getStatus, reqVO.getStatus())
                .eqIfPresent(RewardPunishManageDO::getRemark, reqVO.getRemark())
                .eqIfPresent(RewardPunishManageDO::getType, reqVO.getType())
                .eqIfPresent(RewardPunishManageDO::getPublishSource, reqVO.getPublishSource())
                .eqIfPresent(RewardPunishManageDO::getPublishTime, reqVO.getPublishTime())
                .eqIfPresent(RewardPunishManageDO::getAvatarWidthRatio, reqVO.getAvatarWidthRatio())
                .betweenIfPresent(RewardPunishManageDO::getCreateTime, reqVO.getCreateTime());
    }
    default LambdaQueryWrapperX<RewardPunishManageDO> buildLambdaQueryWrapperXWithDefaultSort(RewardPunishManagePageReqVO reqVO) {
        return new LambdaQueryWrapperX<RewardPunishManageDO>()
                .eqIfPresent(RewardPunishManageDO::getTitle, reqVO.getTitle())
                .likeIfPresent(RewardPunishManageDO::getUserName, reqVO.getUserName())
                .eqIfPresent(RewardPunishManageDO::getSortOrder, reqVO.getSortOrder())
                .eqIfPresent(RewardPunishManageDO::getPersonalDeed, reqVO.getPersonalDeed())
                .eqIfPresent(RewardPunishManageDO::getRewardContent, reqVO.getRewardContent())
                .eqIfPresent(RewardPunishManageDO::getAvatar, reqVO.getAvatar())
                .eqIfPresent(RewardPunishManageDO::getBackgroundImage, reqVO.getBackgroundImage())
                .eqIfPresent(RewardPunishManageDO::getOtherImage, reqVO.getOtherImage())
                .eqIfPresent(RewardPunishManageDO::getStatus, reqVO.getStatus())
                .eqIfPresent(RewardPunishManageDO::getRemark, reqVO.getRemark())
                .betweenIfPresent(RewardPunishManageDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(RewardPunishManageDO::getType, reqVO.getType())
                .eqIfPresent(RewardPunishManageDO::getPublishSource, reqVO.getPublishSource())
                .eqIfPresent(RewardPunishManageDO::getPublishTime, reqVO.getPublishTime())
                .geIfPresent(RewardPunishManageDO::getPublishTime, reqVO.getMinPublishTime())
                .eqIfPresent(RewardPunishManageDO::getAvatarWidthRatio, reqVO.getAvatarWidthRatio())
                .orderByDesc(RewardPunishManageDO::getSortOrder);
    }

    List<Map<String, String>> getPublishSourceList();

    List<Map<String, String>> getTitleList();

}