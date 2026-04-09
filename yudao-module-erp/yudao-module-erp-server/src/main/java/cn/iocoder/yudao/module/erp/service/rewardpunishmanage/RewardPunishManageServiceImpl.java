package cn.iocoder.yudao.module.erp.service.rewardpunishmanage;

import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import cn.iocoder.yudao.module.erp.controller.admin.rewardpunishmanage.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.rewardpunishmanage.RewardPunishManageDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.erp.dal.mysql.rewardpunishmanage.RewardPunishManageMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.erp.enums.ErrorCodeConstants.*;

/**
 * 奖罚管理 Service 实现类
 *
 * @author 星汉管理员
 */
@Service
@Validated
public class RewardPunishManageServiceImpl implements RewardPunishManageService {

    @Resource
    private RewardPunishManageMapper rewardPunishManageMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createRewardPunishManage(RewardPunishManageSaveReqVO createReqVO) {
        // 插入
        RewardPunishManageDO rewardPunishManage = BeanUtils.toBean(createReqVO, RewardPunishManageDO.class);
        rewardPunishManageMapper.insert(rewardPunishManage);
        // 返回
        return rewardPunishManage.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateRewardPunishManage(RewardPunishManageSaveReqVO updateReqVO) {
        // 校验存在
        validateRewardPunishManageExists(updateReqVO.getId());
        // 更新
        RewardPunishManageDO updateObj = BeanUtils.toBean(updateReqVO, RewardPunishManageDO.class);
        rewardPunishManageMapper.updateById(updateObj);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateRewardPunishManageStatus(Long id,Integer status){
        validateRewardPunishManageExists(id);
        rewardPunishManageMapper.updateById(RewardPunishManageDO.builder().id(id).status(status).build());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteRewardPunishManage(Long id) {
        // 校验存在
        validateRewardPunishManageExists(id);
        // 删除
        rewardPunishManageMapper.deleteById(id);
    }

    private void validateRewardPunishManageExists(Long id) {
        if (rewardPunishManageMapper.selectById(id) == null) {
            throw exception(REWARD_PUNISH_MANAGE_NOT_EXISTS);
        }
    }

    @Override
    public RewardPunishManageDO getRewardPunishManage(Long id) {
        return rewardPunishManageMapper.selectById(id);
    }

    @Override
    public PageResult<RewardPunishManageDO> getRewardPunishManagePage(RewardPunishManagePageReqVO pageReqVO) {
        return rewardPunishManageMapper.selectPage(pageReqVO);
    }

    @Override
    public List<RewardPunishManageDO> getRewardPunishManageSimpleList(RewardPunishManagePageReqVO pageReqVO){
        return rewardPunishManageMapper.selectListWithDefaultSort(pageReqVO);
    }

    @Override
    public Map<String,Object> getInitData(){
        List<Map<String,String>> publishSourceList = rewardPunishManageMapper.getPublishSourceList();
        List<Map<String,String>> titleList = rewardPunishManageMapper.getTitleList();
        return Map.of("publishSourceList",publishSourceList,"titleList",titleList);
    }

}