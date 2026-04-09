package cn.iocoder.yudao.module.erp.service.producelineprocedureatv;

import java.util.*;

import jakarta.validation.*;
import cn.iocoder.yudao.module.erp.controller.admin.producelineprocedureatv.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.producelineprocedureatv.ProduceLineProcedureAtvDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;

/**
 * 产线工序ATV工序明细 Service 接口
 *
 * @author 星汉管理员
 */
public interface ProduceLineProcedureAtvService {

    /**
     * 创建产线工序ATV工序明细
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createProduceLineProcedureAtv(@Valid ProduceLineProcedureAtvSaveReqVO createReqVO);

    /**
     * 批量创建产线工序关系
     *
     * @param reqVO 创建信息
     * @return 数量
     */
    int createProduceLineProcedureAtvList(@Valid ProduceLineProcedureAtvBatchSaveReqVO reqVO);

    /**
     * 批量创建产线工序关系
     *
     * @param list 创建信息
     * @return 数量
     */
    int createProduceLineProcedureAtvList(@Valid List<ProduceLineProcedureAtvSaveReqVO> list);

    /**
     * 更新产线工序ATV工序明细
     *
     * @param updateReqVO 更新信息
     */
    void updateProduceLineProcedureAtv(@Valid ProduceLineProcedureAtvSaveReqVO updateReqVO);

    /**
     * 删除产线工序ATV工序明细
     *
     * @param id 编号
     */
    void deleteProduceLineProcedureAtv(Long id);

    /**
     * 获得产线工序ATV工序明细
     *
     * @param id 编号
     * @return 产线工序ATV工序明细
     */
    ProduceLineProcedureAtvDO getProduceLineProcedureAtv(Long id);

    /**
     * 获得产线工序ATV工序明细分页
     *
     * @param pageReqVO 分页查询
     * @return 产线工序ATV工序明细分页
     */
    PageResult<ProduceLineProcedureAtvDO> getProduceLineProcedureAtvPage(ProduceLineProcedureAtvPageReqVO pageReqVO);

    /**
     * 获得产线工序ATV工序明细列表, 用于 Excel 导出
     *
     * @param reqVo 查询条件
     * @return 产线工序ATV工序明细列表
     */
    List<ProduceLineProcedureAtvDO> getProduceLineProcedureAtvList(ProduceLineProcedureAtvReqVO reqVo);


}