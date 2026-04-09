package cn.iocoder.yudao.module.erp.dal.mysql.saleopportunitylevel;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.erp.dal.dataobject.saleopportunitylevel.SaleOpportunityLevelDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.erp.controller.admin.saleopportunitylevel.vo.*;

/**
 * 项目等级 Mapper
 *
 * @author 星汉管理员
 */
@Mapper
public interface SaleOpportunityLevelMapper extends BaseMapperX<SaleOpportunityLevelDO> {

    default PageResult<SaleOpportunityLevelDO> selectPage(SaleOpportunityLevelPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<SaleOpportunityLevelDO>()
                .likeIfPresent(SaleOpportunityLevelDO::getRankName, reqVO.getRankName())
                .eqIfPresent(SaleOpportunityLevelDO::getScore, reqVO.getScore())
                .eqIfPresent(SaleOpportunityLevelDO::getRemark, reqVO.getRemark())
                .eqIfPresent(SaleOpportunityLevelDO::getStatus, reqVO.getStatus())
                .betweenIfPresent(SaleOpportunityLevelDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(SaleOpportunityLevelDO::getId));
    }

}