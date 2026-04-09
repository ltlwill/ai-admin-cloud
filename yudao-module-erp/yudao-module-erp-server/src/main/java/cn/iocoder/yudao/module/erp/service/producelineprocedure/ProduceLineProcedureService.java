package cn.iocoder.yudao.module.erp.service.producelineprocedure;

import java.util.*;
import jakarta.validation.*;
import cn.iocoder.yudao.module.erp.controller.admin.producelineprocedure.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.producelineprocedure.ProduceLineProcedureDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;

/**
 * 产线工序关系 Service 接口
 *
 * @author 星汉管理员
 */
public interface ProduceLineProcedureService {

    /**
     * 创建产线工序关系
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createProduceLineProcedure(@Valid ProduceLineProcedureSaveReqVO createReqVO);

    /**
     * 批量创建产线工序关系
     *
     * @param reqVO 创建信息
     * @return 编号
     */
    Integer createProduceLineProcedureList(@Valid ProduceLineProcedureBatchSaveReqVO reqVO);

    /**
     * 更新产线工序关系
     *
     * @param updateReqVO 更新信息
     */
    void updateProduceLineProcedure(@Valid ProduceLineProcedureSaveReqVO updateReqVO);

    /**
     * 删除产线工序关系
     *
     * @param id 编号
     */
    void deleteProduceLineProcedure(Long id);

    /**
     * 获得产线工序关系
     *
     * @param id 编号
     * @return 产线工序关系
     */
    ProduceLineProcedureDO getProduceLineProcedure(Long id);

    /**
     * 获得产线工序关系分页
     *
     * @param pageReqVO 分页查询
     * @return 产线工序关系分页
     */
    PageResult<ProduceLineProcedureDO> getProduceLineProcedurePage(ProduceLineProcedurePageReqVO pageReqVO);

    /**
     * 获得产线工序关系数据
     * @param reqVO
     * @return
     */
    List<ProduceLineProcedureDO> getProduceLineProcedureList(ProduceLineProcedureReqVO reqVO);

}