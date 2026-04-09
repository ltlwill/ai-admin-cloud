package cn.iocoder.yudao.module.erp.service.prodvacationcalendar;

import jakarta.validation.*;
import cn.iocoder.yudao.module.erp.controller.admin.prodvacationcalendar.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.prodvacationcalendar.ProdVacationCalendarDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;

/**
 * 生产休假日历 Service 接口
 *
 * @author 星汉管理员
 */
public interface ProdVacationCalendarService {

    /**
     * 创建生产休假日历
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createProdVacationCalendar(@Valid ProdVacationCalendarSaveReqVO createReqVO);

    /**
     * 更新生产休假日历
     *
     * @param updateReqVO 更新信息
     */
    void updateProdVacationCalendar(@Valid ProdVacationCalendarSaveReqVO updateReqVO);

    /**
     * 删除生产休假日历
     *
     * @param id 编号
     */
    void deleteProdVacationCalendar(Long id);

    /**
     * 获得生产休假日历
     *
     * @param id 编号
     * @return 生产休假日历
     */
    ProdVacationCalendarDO getProdVacationCalendar(Long id);

    /**
     * 获得生产休假日历分页
     *
     * @param pageReqVO 分页查询
     * @return 生产休假日历分页
     */
    PageResult<ProdVacationCalendarDO> getProdVacationCalendarPage(ProdVacationCalendarPageReqVO pageReqVO);

}