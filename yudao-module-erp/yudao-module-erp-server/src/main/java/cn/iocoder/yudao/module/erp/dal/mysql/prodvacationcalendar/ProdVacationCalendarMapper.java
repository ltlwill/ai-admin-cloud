package cn.iocoder.yudao.module.erp.dal.mysql.prodvacationcalendar;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.erp.dal.dataobject.prodvacationcalendar.ProdVacationCalendarDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.erp.controller.admin.prodvacationcalendar.vo.*;

/**
 * 生产休假日历 Mapper
 *
 * @author 星汉管理员
 */
@Mapper
public interface ProdVacationCalendarMapper extends BaseMapperX<ProdVacationCalendarDO> {

    default PageResult<ProdVacationCalendarDO> selectPage(ProdVacationCalendarPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ProdVacationCalendarDO>()
                .eqIfPresent(ProdVacationCalendarDO::getShopFloorId, reqVO.getShopFloorId())
                .eqIfPresent(ProdVacationCalendarDO::getProduceLineId, reqVO.getProduceLineId())
                .eqIfPresent(ProdVacationCalendarDO::getYear, reqVO.getYear())
                .eqIfPresent(ProdVacationCalendarDO::getWorkDateInfo, reqVO.getWorkDateInfo())
                .eqIfPresent(ProdVacationCalendarDO::getStatus, reqVO.getStatus())
                .eqIfPresent(ProdVacationCalendarDO::getRemark, reqVO.getRemark())
                .betweenIfPresent(ProdVacationCalendarDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(ProdVacationCalendarDO::getId));
    }

}