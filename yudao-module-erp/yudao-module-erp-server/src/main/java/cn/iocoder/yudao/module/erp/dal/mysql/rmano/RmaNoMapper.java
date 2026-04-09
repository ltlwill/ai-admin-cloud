package cn.iocoder.yudao.module.erp.dal.mysql.rmano;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.erp.dal.dataobject.rmano.RmaNoDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.erp.controller.admin.rmano.vo.*;

/**
 * RMA客退申请编号 Mapper
 *
 * @author 星汉管理员
 */
@Mapper
public interface RmaNoMapper extends BaseMapperX<RmaNoDO> {

    default PageResult<RmaNoDO> selectPage(RmaNoPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<RmaNoDO>()
                .eqIfPresent(RmaNoDO::getDay, reqVO.getDay())
                .eqIfPresent(RmaNoDO::getNo, reqVO.getNo())
                .eqIfPresent(RmaNoDO::getFullNo, reqVO.getFullNo())
                .eqIfPresent(RmaNoDO::getStatus, reqVO.getStatus())
                .eqIfPresent(RmaNoDO::getRemark, reqVO.getRemark())
                .betweenIfPresent(RmaNoDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(RmaNoDO::getId));
    }

}