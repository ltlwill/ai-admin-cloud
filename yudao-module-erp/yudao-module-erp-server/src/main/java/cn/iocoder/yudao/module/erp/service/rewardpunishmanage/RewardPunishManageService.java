package cn.iocoder.yudao.module.erp.service.rewardpunishmanage;

import java.util.*;
import jakarta.validation.*;
import cn.iocoder.yudao.module.erp.controller.admin.rewardpunishmanage.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.rewardpunishmanage.RewardPunishManageDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;

/**
 * 奖罚管理 Service 接口
 *
 * @author 星汉管理员
 */
public interface RewardPunishManageService {

    /**
     * 创建奖罚管理
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createRewardPunishManage(@Valid RewardPunishManageSaveReqVO createReqVO);

    /**
     * 更新奖罚管理
     *
     * @param updateReqVO 更新信息
     */
    void updateRewardPunishManage(@Valid RewardPunishManageSaveReqVO updateReqVO);

    /**
     * 更新奖罚管理状态
     * @param id
     * @param status
     */
    void updateRewardPunishManageStatus(Long id,Integer status);

    /**
     * 删除奖罚管理
     *
     * @param id 编号
     */
    void deleteRewardPunishManage(Long id);

    /**
     * 获得奖罚管理
     *
     * @param id 编号
     * @return 奖罚管理
     */
    RewardPunishManageDO getRewardPunishManage(Long id);

    /**
     * 获得奖罚管理分页
     *
     * @param pageReqVO 分页查询
     * @return 奖罚管理分页
     */
    PageResult<RewardPunishManageDO> getRewardPunishManagePage(RewardPunishManagePageReqVO pageReqVO);

    /**
     * 获得奖罚管理列表
     * @param pageReqVO
     * @return
     */
    List<RewardPunishManageDO> getRewardPunishManageSimpleList(RewardPunishManagePageReqVO pageReqVO);

    /**
     * 获取初始化数据
     * @return
     */
    Map<String,Object> getInitData();

}