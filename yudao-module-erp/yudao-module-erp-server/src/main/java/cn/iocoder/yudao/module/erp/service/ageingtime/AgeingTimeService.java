package cn.iocoder.yudao.module.erp.service.ageingtime;

import java.util.*;
import jakarta.validation.*;
import cn.iocoder.yudao.module.erp.controller.admin.ageingtime.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.ageingtime.AgeingTimeDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;

/**
 * ERP 芯片老化时间 Service 接口
 *
 * @author 星汉管理员
 */
public interface AgeingTimeService {

    /**
     * 创建ERP 芯片老化时间
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createAgeingTime(@Valid AgeingTimeSaveReqVO createReqVO);

    /**
     * 更新ERP 芯片老化时间
     *
     * @param updateReqVO 更新信息
     */
    void updateAgeingTime(@Valid AgeingTimeSaveReqVO updateReqVO);

    /**
     * 删除ERP 芯片老化时间
     *
     * @param id 编号
     */
    void deleteAgeingTime(Long id);

    /**
     * 获得ERP 芯片老化时间
     *
     * @param id 编号
     * @return ERP 芯片老化时间
     */
    AgeingTimeDO getAgeingTime(Long id);

    /**
     * 获得ERP 芯片老化时间分页
     *
     * @param pageReqVO 分页查询
     * @return ERP 芯片老化时间分页
     */
    PageResult<AgeingTimeDO> getAgeingTimePage(AgeingTimePageReqVO pageReqVO);

     /**
      * @description: 查询芯片老化时间列表
      * @param:
      * @return:
      * @author xiehuigang
      * @date: 2025/7/12 10:08
      */
    List<AgeingTimeDO> qyAgeingTimeDOList();
}