package cn.iocoder.yudao.module.erp.dal.mysql.rmacustomerinfo;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.erp.dal.dataobject.rmacustomerinfo.RmaCustomerInfoDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.erp.controller.admin.rmacustomerinfo.vo.*;

/**
 * RMA客户信息 Mapper
 *
 * @author 星汉管理员
 */
@Mapper
public interface RmaCustomerInfoMapper extends BaseMapperX<RmaCustomerInfoDO> {

    default PageResult<RmaCustomerInfoDO> selectPage(RmaCustomerInfoPageReqVO reqVO) {
        return selectPage(reqVO, buildLambdaQueryWrapperX(reqVO));
    }

    default List<RmaCustomerInfoDO> selectList(RmaCustomerInfoPageReqVO reqVO) {
        return selectList(buildLambdaQueryWrapperX(reqVO));
    }

    default LambdaQueryWrapperX buildLambdaQueryWrapperX(RmaCustomerInfoPageReqVO reqVO){
        return new LambdaQueryWrapperX<RmaCustomerInfoDO>()
                .eqIfPresent(RmaCustomerInfoDO::getCode, reqVO.getCode())
                .likeIfPresent(RmaCustomerInfoDO::getName, reqVO.getName())
                .eqIfPresent(RmaCustomerInfoDO::getAccount, reqVO.getAccount())
                .eqIfPresent(RmaCustomerInfoDO::getPassword, reqVO.getPassword())
                .eqIfPresent(RmaCustomerInfoDO::getSalerId, reqVO.getSalerId())
                .likeIfPresent(RmaCustomerInfoDO::getSalerName, reqVO.getSalerName())
                .eqIfPresent(RmaCustomerInfoDO::getStatus, reqVO.getStatus())
                .eqIfPresent(RmaCustomerInfoDO::getRemark, reqVO.getRemark())
                .betweenIfPresent(RmaCustomerInfoDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(RmaCustomerInfoDO::getId);
    }

}