package cn.iocoder.yudao.module.erp.dal.mysql.productionplanorderschedule;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.erp.dal.dataobject.productionplanorderschedule.ProductionPlanOrderScheduleDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.erp.controller.admin.productionplanorderschedule.vo.*;

/**
 * 生产计划单排产 Mapper
 *
 * @author 星汉管理员
 */
@Mapper
public interface ProductionPlanOrderScheduleMapper extends BaseMapperX<ProductionPlanOrderScheduleDO> {

    default PageResult<ProductionPlanOrderScheduleDO> selectPage(ProductionPlanOrderSchedulePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ProductionPlanOrderScheduleDO>()
                .eqIfPresent(ProductionPlanOrderScheduleDO::getPlanOrderId, reqVO.getPlanOrderId())
                .eqIfPresent(ProductionPlanOrderScheduleDO::getProductionPlanNo, reqVO.getProductionPlanNo())
                .eqIfPresent(ProductionPlanOrderScheduleDO::getOrderNo, reqVO.getOrderNo())
                .eqIfPresent(ProductionPlanOrderScheduleDO::getMaterialCode, reqVO.getMaterialCode())
                .likeIfPresent(ProductionPlanOrderScheduleDO::getMaterialName, reqVO.getMaterialName())
                .eqIfPresent(ProductionPlanOrderScheduleDO::getSpecModel, reqVO.getSpecModel())
                .eqIfPresent(ProductionPlanOrderScheduleDO::getScheduledQty, reqVO.getScheduledQty())
                .eqIfPresent(ProductionPlanOrderScheduleDO::getKittedQty, reqVO.getKittedQty())
                .betweenIfPresent(ProductionPlanOrderScheduleDO::getOnlineTime, reqVO.getOnlineTime())
                .betweenIfPresent(ProductionPlanOrderScheduleDO::getOutputTime, reqVO.getOutputTime())
                .eqIfPresent(ProductionPlanOrderScheduleDO::getStatus, reqVO.getStatus())
                .eqIfPresent(ProductionPlanOrderScheduleDO::getRemark, reqVO.getRemark())
                .betweenIfPresent(ProductionPlanOrderScheduleDO::getCreateTime, reqVO.getCreateTime())
//                .orderByDesc(ProductionPlanOrderScheduleDO::getId)
            );
    }

     /**
      * @description:  按日汇总
      * @param:
      * @return:
      * @author xiehuigang
      * @date: 2025/10/20 15:24
      */
    List<ProductionPlanOrderScheduleDailyRespVO> dailySummary(ProductionPlanOrderScheduleDailyReqVO reqVO);
}