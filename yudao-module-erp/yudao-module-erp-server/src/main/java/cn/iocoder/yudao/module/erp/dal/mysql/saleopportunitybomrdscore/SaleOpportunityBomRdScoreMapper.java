package cn.iocoder.yudao.module.erp.dal.mysql.saleopportunitybomrdscore;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.erp.dal.dataobject.saleopportunitybomrdscore.SaleOpportunityBomRdScoreDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.erp.controller.admin.saleopportunitybomrdscore.vo.*;

/**
 * 销售机会项目BOM研发积分 Mapper
 *
 * @author 星汉管理员
 */
@Mapper
public interface SaleOpportunityBomRdScoreMapper extends BaseMapperX<SaleOpportunityBomRdScoreDO> {

    default PageResult<SaleOpportunityBomRdScoreDO> selectPage(SaleOpportunityBomRdScorePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<SaleOpportunityBomRdScoreDO>()
                .eqIfPresent(SaleOpportunityBomRdScoreDO::getDeveloperId, reqVO.getDeveloperId())
                .likeIfPresent(SaleOpportunityBomRdScoreDO::getDeveloperName, reqVO.getDeveloperName())
                .eqIfPresent(SaleOpportunityBomRdScoreDO::getYear, reqVO.getYear())
                .eqIfPresent(SaleOpportunityBomRdScoreDO::getMonth, reqVO.getMonth())
                .eqIfPresent(SaleOpportunityBomRdScoreDO::getFullMonth, reqVO.getFullMonth())
                .eqIfPresent(SaleOpportunityBomRdScoreDO::getScore, reqVO.getScore())
                .eqIfPresent(SaleOpportunityBomRdScoreDO::getStatus, reqVO.getStatus())
                .eqIfPresent(SaleOpportunityBomRdScoreDO::getRemark, reqVO.getRemark())
                .betweenIfPresent(SaleOpportunityBomRdScoreDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(SaleOpportunityBomRdScoreDO::getId));
    }

}