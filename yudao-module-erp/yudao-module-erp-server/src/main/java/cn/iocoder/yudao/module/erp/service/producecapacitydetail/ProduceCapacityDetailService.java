package cn.iocoder.yudao.module.erp.service.producecapacitydetail;

import java.math.BigDecimal;
import java.util.*;
import jakarta.validation.*;
import cn.iocoder.yudao.module.erp.controller.admin.producecapacitydetail.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.producecapacitydetail.ProduceCapacityDetailDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;

/**
 * 生产产能明细 Service 接口
 *
 * @author 星汉管理员
 */
public interface ProduceCapacityDetailService {

    /**
     * 创建生产产能明细
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createProduceCapacityDetail(@Valid ProduceCapacityDetailSaveReqVO createReqVO);

    /**
     * 更新生产产能明细
     *
     * @param updateReqVO 更新信息
     */
    void updateProduceCapacityDetail(@Valid ProduceCapacityDetailSaveReqVO updateReqVO);

    /**
     * 更新生产产能
     * @param workShopId
     * @param produceLineId
     * @param fullDate
     * @param produceCapacity
     * @return
     */
    ProduceCapacityDetailDO updateProduceCapacity(Long workShopId, Long produceLineId, String fullDate, BigDecimal produceCapacity);

    /**
     * 删除生产产能明细
     *
     * @param id 编号
     */
    void deleteProduceCapacityDetail(Long id);

    /**
     * 获得生产产能明细
     *
     * @param id 编号
     * @return 生产产能明细
     */
    ProduceCapacityDetailDO getProduceCapacityDetail(Long id);

    /**
     * 获得生产产能明细分页
     *
     * @param pageReqVO 分页查询
     * @return 生产产能明细分页
     */
    PageResult<ProduceCapacityDetailDO> getProduceCapacityDetailPage(ProduceCapacityDetailPageReqVO pageReqVO);

    /**
     * 获得生产产能明细列表
     * @param pageReqVO
     * @return
     */
    List<ProduceCapacityDetailDO> getProduceCapacityDetailSimpleList(ProduceCapacityDetailPageReqVO pageReqVO);


}