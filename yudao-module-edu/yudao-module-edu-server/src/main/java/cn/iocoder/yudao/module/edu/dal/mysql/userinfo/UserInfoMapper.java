package cn.iocoder.yudao.module.edu.dal.mysql.userinfo;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.edu.dal.dataobject.userinfo.UserInfoDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.edu.controller.admin.userinfo.vo.*;

/**
 * 用户 Mapper
 *
 * @author 星汉管理员
 */
@Mapper
public interface UserInfoMapper extends BaseMapperX<UserInfoDO> {

    default PageResult<UserInfoDO> selectPage(UserPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<UserInfoDO>()
                .likeIfPresent(UserInfoDO::getUsername, reqVO.getUsername())
                .eqIfPresent(UserInfoDO::getSex, reqVO.getSex())
                .eqIfPresent(UserInfoDO::getAge, reqVO.getAge())
                .eqIfPresent(UserInfoDO::getAddress, reqVO.getAddress())
                .eqIfPresent(UserInfoDO::getPhone, reqVO.getPhone())
                .eqIfPresent(UserInfoDO::getStatus, reqVO.getStatus())
                .betweenIfPresent(UserInfoDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(UserInfoDO::getId));
    }

}