package cn.iocoder.yudao.module.erp.dal.mysql.prodvacationcalendardetail;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.erp.dal.dataobject.prodvacationcalendardetail.ProdVacationCalendarDetailDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.erp.controller.admin.prodvacationcalendardetail.vo.*;

/**
 * 生产休假日历明细 Mapper
 *
 * @author 星汉管理员
 */
@Mapper
public interface ProdVacationCalendarDetailMapper extends BaseMapperX<ProdVacationCalendarDetailDO> {

    default PageResult<ProdVacationCalendarDetailDO> selectPage(ProdVacationCalendarDetailPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ProdVacationCalendarDetailDO>()
                .eqIfPresent(ProdVacationCalendarDetailDO::getCalendarId, reqVO.getCalendarId())
                .eqIfPresent(ProdVacationCalendarDetailDO::getVacationYear, reqVO.getVacationYear())
                .eqIfPresent(ProdVacationCalendarDetailDO::getVacationMonth, reqVO.getVacationMonth())
                .eqIfPresent(ProdVacationCalendarDetailDO::getVacationDay, reqVO.getVacationDay())
                .eqIfPresent(ProdVacationCalendarDetailDO::getVacationDate, reqVO.getVacationDate())
                .betweenIfPresent(ProdVacationCalendarDetailDO::getVacationTime, reqVO.getVacationTime())
                .eqIfPresent(ProdVacationCalendarDetailDO::getStatus, reqVO.getStatus())
                .eqIfPresent(ProdVacationCalendarDetailDO::getRemark, reqVO.getRemark())
                .betweenIfPresent(ProdVacationCalendarDetailDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(ProdVacationCalendarDetailDO::getId));
    }
    default List<ProdVacationCalendarDetailDO> selectList(ProdVacationCalendarDetailPageReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<ProdVacationCalendarDetailDO>()
                .eqIfPresent(ProdVacationCalendarDetailDO::getCalendarId, reqVO.getCalendarId())
                .eqIfPresent(ProdVacationCalendarDetailDO::getVacationYear, reqVO.getVacationYear())
                .eqIfPresent(ProdVacationCalendarDetailDO::getVacationMonth, reqVO.getVacationMonth())
                .eqIfPresent(ProdVacationCalendarDetailDO::getVacationDay, reqVO.getVacationDay())
                .eqIfPresent(ProdVacationCalendarDetailDO::getVacationDate, reqVO.getVacationDate())
                .betweenIfPresent(ProdVacationCalendarDetailDO::getVacationTime, reqVO.getVacationTime())
                .eqIfPresent(ProdVacationCalendarDetailDO::getStatus, reqVO.getStatus())
                .eqIfPresent(ProdVacationCalendarDetailDO::getRemark, reqVO.getRemark())
                .betweenIfPresent(ProdVacationCalendarDetailDO::getCreateTime, reqVO.getCreateTime())
                .orderByAsc(ProdVacationCalendarDetailDO::getVacationDate));
    }

    void deleteByCalendarIdAndVacationDate(Long calendarId, String vacationDate);
}