package cn.iocoder.yudao.module.erp.dal.mysql.rmaanalysisconfig;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.erp.dal.dataobject.rmaanalysisconfig.RmaAnalysisConfigDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.erp.controller.admin.rmaanalysisconfig.vo.*;

/**
 * RMA产品分析配置 Mapper
 *
 * @author 星汉管理员
 */
@Mapper
public interface RmaAnalysisConfigMapper extends BaseMapperX<RmaAnalysisConfigDO> {

    default PageResult<RmaAnalysisConfigDO> selectPage(RmaAnalysisConfigPageReqVO reqVO) {
        return selectPage(reqVO, buildLambdaQueryWrapperX(reqVO));
    }

    default List<RmaAnalysisConfigDO> selectList(RmaAnalysisConfigPageReqVO reqVO) {
        return selectList(buildLambdaQueryWrapperX(reqVO));
    }

    default LambdaQueryWrapperX buildLambdaQueryWrapperX(RmaAnalysisConfigPageReqVO reqVO){
        return new LambdaQueryWrapperX<RmaAnalysisConfigDO>()
                .eqIfPresent(RmaAnalysisConfigDO::getTechLeaderId, reqVO.getTechLeaderId())
                .likeIfPresent(RmaAnalysisConfigDO::getTechLeaderName, reqVO.getTechLeaderName())
                .eqIfPresent(RmaAnalysisConfigDO::getReturnType, reqVO.getReturnType())
                .eqIfPresent(RmaAnalysisConfigDO::getProductType, reqVO.getProductType())
                .eqIfPresent(RmaAnalysisConfigDO::getStatus, reqVO.getStatus())
                .eqIfPresent(RmaAnalysisConfigDO::getRemark, reqVO.getRemark())
                .betweenIfPresent(RmaAnalysisConfigDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(RmaAnalysisConfigDO::getId);
    }

}