package cn.iocoder.yudao.module.erp.dal.mysql.rmamanagerdetail;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.erp.dal.dataobject.rmamanagerdetail.RmaManagerDetailDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.erp.controller.admin.rmamanagerdetail.vo.*;

/**
 * RMA退货管理明细 Mapper
 *
 * @author 星汉管理员
 */
@Mapper
public interface RmaManagerDetailMapper extends BaseMapperX<RmaManagerDetailDO> {

    default PageResult<RmaManagerDetailDO> selectPage(RmaManagerDetailPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<RmaManagerDetailDO>()
                .eqIfPresent(RmaManagerDetailDO::getUserId, reqVO.getUserId())
                .eqIfPresent(RmaManagerDetailDO::getUserAlias, reqVO.getUserAlias())
                .eqIfPresent(RmaManagerDetailDO::getReturnType, reqVO.getReturnType())
                .eqIfPresent(RmaManagerDetailDO::getProductType, reqVO.getProductType())
                .betweenIfPresent(RmaManagerDetailDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(RmaManagerDetailDO::getId));
    }

}