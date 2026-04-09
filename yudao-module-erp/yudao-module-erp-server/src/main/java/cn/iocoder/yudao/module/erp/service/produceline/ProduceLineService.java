package cn.iocoder.yudao.module.erp.service.produceline;

import java.util.*;
import jakarta.validation.*;
import cn.iocoder.yudao.module.erp.controller.admin.produceline.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.produceline.ProduceLineDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;

/**
 * 产线管理 Service 接口
 *
 * @author 星汉管理员
 */
public interface ProduceLineService {

    /**
     * 创建产线管理
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createProduceLine(@Valid ProduceLineSaveReqVO createReqVO);

    /**
     * 更新产线管理
     *
     * @param updateReqVO 更新信息
     */
    void updateProduceLine(@Valid ProduceLineSaveReqVO updateReqVO);

    /**
     * 更新产线管理状态
     * @param id
     * @param status
     */
    void updateProduceLineStatus(Long id, Integer status);

    /**
     * 删除产线管理
     *
     * @param id 编号
     */
    void deleteProduceLine(Long id);

    /**
     * 获得产线管理
     *
     * @param id 编号
     * @return 产线管理
     */
    ProduceLineDO getProduceLine(Long id);

    /**
     * 获得产线管理分页
     *
     * @param pageReqVO 分页查询
     * @return 产线管理分页
     */
    PageResult<ProduceLineDO> getProduceLinePage(ProduceLinePageReqVO pageReqVO);

    /**
     * 获得产线管理列表
     * @param reqVO
     * @return
     */
    List<ProduceLineDO> getProduceLineList(ProduceLineReqVO reqVO);

    /**
     * 查询查询产能信息
     * @param shopFloorId
     * @param produceLineId
     * @param productCircuitQty
     * @return
     */
    List<ProduceLineCapacityVO> getProduceLineCapacityList(Long shopFloorId,Long produceLineId,Integer productCircuitQty);

    /**
     * 查询最小产能信息
     * @param shopFloorId
     * @param produceLineId
     * @param productCircuitQty
     * @return
     */
    ProduceLineCapacityVO getMinimalProduceLineCapacity(Long shopFloorId,Long produceLineId,Integer productCircuitQty);

     /**
      * @description: 查询生产线
      * @param:
      * @return:
      * @author xiehuigang
      * @date: 2025/7/2 17:22
      */
    List<ProduceLineDO> qyProduceLineList();
}