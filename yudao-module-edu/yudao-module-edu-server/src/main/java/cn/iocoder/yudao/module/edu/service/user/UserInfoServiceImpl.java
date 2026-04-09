package cn.iocoder.yudao.module.edu.service.user;

import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;

import cn.iocoder.yudao.module.edu.controller.admin.userinfo.vo.*;
import cn.iocoder.yudao.module.edu.dal.dataobject.userinfo.UserInfoDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.edu.dal.mysql.userinfo.UserInfoMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.edu.enums.ErrorCodeConstants.*;

/**
 * 用户 Service 实现类
 *
 * @author 星汉管理员
 */
@Service
@Validated
public class UserInfoServiceImpl implements UserInfoService {

    @Resource
    private UserInfoMapper userInfoMapper;

    @Override
    public Integer createUser(UserSaveReqVO createReqVO) {
        // 插入
        UserInfoDO user = BeanUtils.toBean(createReqVO, UserInfoDO.class);
        userInfoMapper.insert(user);
        // 返回
        return user.getId();
    }

    @Override
    public void updateUser(UserSaveReqVO updateReqVO) {
        // 校验存在
        validateUserExists(updateReqVO.getId());
        // 更新
        UserInfoDO updateObj = BeanUtils.toBean(updateReqVO, UserInfoDO.class);
        userInfoMapper.updateById(updateObj);
    }

    @Override
    public void deleteUser(Integer id) {
        // 校验存在
        validateUserExists(id);
        // 删除
        userInfoMapper.deleteById(id);
    }

    private void validateUserExists(Integer id) {
        if (userInfoMapper.selectById(id) == null) {
            throw exception(USER_NOT_EXISTS);
        }
    }

    @Override
    public UserInfoDO getUser(Integer id) {
        return userInfoMapper.selectById(id);
    }

    @Override
    public PageResult<UserInfoDO> getUserPage(UserPageReqVO pageReqVO) {
        return userInfoMapper.selectPage(pageReqVO);
    }

}