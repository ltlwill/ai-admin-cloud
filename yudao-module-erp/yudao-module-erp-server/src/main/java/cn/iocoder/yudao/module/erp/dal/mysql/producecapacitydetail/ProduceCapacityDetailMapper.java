package cn.iocoder.yudao.module.erp.dal.mysql.producecapacitydetail;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.erp.dal.dataobject.producecapacitydetail.ProduceCapacityDetailDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.erp.controller.admin.producecapacitydetail.vo.*;

/**
 * 生产产能明细 Mapper
 *
 * @author 星汉管理员
 */
@Mapper
public interface ProduceCapacityDetailMapper extends BaseMapperX<ProduceCapacityDetailDO> {

    default PageResult<ProduceCapacityDetailDO> selectPage(ProduceCapacityDetailPageReqVO reqVO) {
        return selectPage(reqVO, buildQueryWrapper(reqVO));
    }

    default List<ProduceCapacityDetailDO> selectList(ProduceCapacityDetailPageReqVO reqVO) {
        return selectList(buildQueryWrapper(reqVO));
    }

    default LambdaQueryWrapperX buildQueryWrapper(ProduceCapacityDetailPageReqVO reqVO) {
        return new LambdaQueryWrapperX<ProduceCapacityDetailDO>()
                .eqIfPresent(ProduceCapacityDetailDO::getWorkShopId, reqVO.getWorkShopId())
                .eqIfPresent(ProduceCapacityDetailDO::getProduceLineId, reqVO.getProduceLineId())
                .eqIfPresent(ProduceCapacityDetailDO::getYear, reqVO.getYear())
                .eqIfPresent(ProduceCapacityDetailDO::getMonth, reqVO.getMonth())
                .eqIfPresent(ProduceCapacityDetailDO::getDay, reqVO.getDay())
                .betweenIfPresent(ProduceCapacityDetailDO::getFullDate, reqVO.getFullDate())
                .eqIfPresent(ProduceCapacityDetailDO::getStatus, reqVO.getStatus())
                .eqIfPresent(ProduceCapacityDetailDO::getRemark, reqVO.getRemark())
                .betweenIfPresent(ProduceCapacityDetailDO::getCreateTime, reqVO.getCreateTime())
                .gtIfPresent(ProduceCapacityDetailDO::getYear, reqVO.getMinYear())
                .gtIfPresent(ProduceCapacityDetailDO::getMonth, reqVO.getMinMonth())
                .gtIfPresent(ProduceCapacityDetailDO::getFullDate, reqVO.getMinFullDate())
                .orderByAsc(ProduceCapacityDetailDO::getFullDate);
    }

}