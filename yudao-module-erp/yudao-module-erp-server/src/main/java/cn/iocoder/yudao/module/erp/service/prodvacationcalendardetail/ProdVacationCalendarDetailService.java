package cn.iocoder.yudao.module.erp.service.prodvacationcalendardetail;

import java.util.*;
import jakarta.validation.*;
import cn.iocoder.yudao.module.erp.controller.admin.prodvacationcalendardetail.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.prodvacationcalendardetail.ProdVacationCalendarDetailDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;

/**
 * 生产休假日历明细 Service 接口
 *
 * @author 星汉管理员
 */
public interface ProdVacationCalendarDetailService {

    /**
     * 创建生产休假日历明细
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createProdVacationCalendarDetail(@Valid ProdVacationCalendarDetailSaveReqVO createReqVO);

    /**
     * 更新生产休假日历明细
     *
     * @param updateReqVO 更新信息
     */
    void updateProdVacationCalendarDetail(@Valid ProdVacationCalendarDetailSaveReqVO updateReqVO);

    /**
     * 创建或修改生产休假日历明细
     * @param updateReqVO
     */
    void createOrUpdateProdVacationCalendarDetail(@Valid ProdVacationCalendarDetailSaveReqVO updateReqVO);

    /**
     * 删除生产休假日历明细
     *
     * @param id 编号
     */
    void deleteProdVacationCalendarDetail(Long id);

    /**
     * 按条件删除生产休假日历明细
     * @param reqVO
     */
    void deleteProVacationCalendarDetail(ProdVacationCalendarDetailSaveReqVO reqVO);

    /**
     * 获得生产休假日历明细
     *
     * @param id 编号
     * @return 生产休假日历明细
     */
    ProdVacationCalendarDetailDO getProdVacationCalendarDetail(Long id);

    /**
     * 获得生产休假日历明细分页
     *
     * @param pageReqVO 分页查询
     * @return 生产休假日历明细分页
     */
    PageResult<ProdVacationCalendarDetailDO> getProdVacationCalendarDetailPage(ProdVacationCalendarDetailPageReqVO pageReqVO);

    /**
     *
     * @param pageReqVO
     * @return
     */
    List<ProdVacationCalendarDetailDO> getSimpleProdVacationCalendarDetailPage(ProdVacationCalendarDetailPageReqVO pageReqVO);

    /**
     * 批量保持
     * @param doList
     */
    void batchSaveProdVacationCalendarDetailDO(List<ProdVacationCalendarDetailDO> doList);

    /**
     * 根据日历ID删除
     * @param calendarId
     */
    void deleteByCalendarId(Long calendarId);

}