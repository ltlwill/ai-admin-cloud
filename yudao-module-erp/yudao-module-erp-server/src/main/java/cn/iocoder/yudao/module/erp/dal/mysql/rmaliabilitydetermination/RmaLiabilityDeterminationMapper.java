package cn.iocoder.yudao.module.erp.dal.mysql.rmaliabilitydetermination;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.erp.dal.dataobject.rmaliabilitydetermination.RmaLiabilityDeterminationDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.erp.controller.admin.rmaliabilitydetermination.vo.*;
import org.apache.ibatis.annotations.Param;

/**
 * 责任判定 Mapper
 *
 * @author 星汉管理员
 */
@Mapper
public interface RmaLiabilityDeterminationMapper extends BaseMapperX<RmaLiabilityDeterminationDO> {

    default PageResult<RmaLiabilityDeterminationDO> selectPage(RmaLiabilityDeterminationPageReqVO reqVO) {
        return selectPage(reqVO, buildLambdaQueryWrapperX(reqVO));
    }

    default List<RmaLiabilityDeterminationDO> selectList(RmaLiabilityDeterminationPageReqVO reqVO) {
        return selectList(buildLambdaQueryWrapperX(reqVO));
    }

    default LambdaQueryWrapperX buildLambdaQueryWrapperX(RmaLiabilityDeterminationPageReqVO reqVO){
        return new LambdaQueryWrapperX<RmaLiabilityDeterminationDO>()
                .eqIfPresent(RmaLiabilityDeterminationDO::getManager, reqVO.getManager())
                .eqIfPresent(RmaLiabilityDeterminationDO::getExceptionReason, reqVO.getExceptionReason())
                .eqIfPresent(RmaLiabilityDeterminationDO::getDeterminationStandards, reqVO.getDeterminationStandards())
                .eqIfPresent(RmaLiabilityDeterminationDO::getDeterminateResult, reqVO.getDeterminateResult())
                .betweenIfPresent(RmaLiabilityDeterminationDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(RmaLiabilityDeterminationDO::getId);
    }


    List<String> getExecptionList();


    List<RmaLiabilityDeterminationDO> getLiabilityDeterminationList(@Param("exceptionReason") String exceptionReason);

}