package cn.iocoder.yudao.module.erp.service.visitorrecords;

import jakarta.validation.*;
import cn.iocoder.yudao.module.erp.controller.admin.visitorrecords.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.visitorrecords.VisitorRecordsDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;

/**
 * 访客登记 Service 接口
 *
 * @author 星汉管理员
 */
public interface VisitorRecordsService {

    /**
     * 创建访客登记
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createVisitorRecords(@Valid VisitorRecordsSaveReqVO createReqVO);

    /**
     * 创建访客登记
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    VisitorRecordsDO createVisitorRecordsForOpen(@Valid VisitorRecordsSaveReqVO createReqVO);

    /**
     * 更新访客登记
     *
     * @param updateReqVO 更新信息
     */
    void updateVisitorRecords(@Valid VisitorRecordsSaveReqVO updateReqVO);

    /**
     * 删除访客登记
     *
     * @param id 编号
     */
    void deleteVisitorRecords(Long id);

    /**
     * 获得访客登记
     *
     * @param id 编号
     * @return 访客登记
     */
    VisitorRecordsDO getVisitorRecords(Long id);

    /**
     *  根据手机号查询访客登记
     * @param visitorPhone 电话号码
     * @return
     */
    VisitorRecordsDO getVisitorRecordsByPhone(String visitorPhone);

    /**
     * 获得访客登记分页
     *
     * @param pageReqVO 分页查询
     * @return 访客登记分页
     */
    PageResult<VisitorRecordsDO> getVisitorRecordsPage(VisitorRecordsPageReqVO pageReqVO);

}