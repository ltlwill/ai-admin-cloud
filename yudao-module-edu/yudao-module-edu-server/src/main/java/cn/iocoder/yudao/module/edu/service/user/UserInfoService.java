package cn.iocoder.yudao.module.edu.service.user;

import jakarta.validation.*;
import cn.iocoder.yudao.module.edu.controller.admin.userinfo.vo.*;
import cn.iocoder.yudao.module.edu.dal.dataobject.userinfo.UserInfoDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;

/**
 * 用户 Service 接口
 *
 * @author 星汉管理员
 */
public interface UserInfoService {

    /**
     * 创建用户
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createUser(@Valid UserSaveReqVO createReqVO);

    /**
     * 更新用户
     *
     * @param updateReqVO 更新信息
     */
    void updateUser(@Valid UserSaveReqVO updateReqVO);

    /**
     * 删除用户
     *
     * @param id 编号
     */
    void deleteUser(Integer id);

    /**
     * 获得用户
     *
     * @param id 编号
     * @return 用户
     */
    UserInfoDO getUser(Integer id);

    /**
     * 获得用户分页
     *
     * @param pageReqVO 分页查询
     * @return 用户分页
     */
    PageResult<UserInfoDO> getUserPage(UserPageReqVO pageReqVO);

}