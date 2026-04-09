package cn.iocoder.yudao.module.erp.service.workingprocedure;

import java.util.*;

import jakarta.validation.*;
import cn.iocoder.yudao.module.erp.controller.admin.workingprocedure.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.workingprocedure.WorkingProcedureDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;

/**
 * 工序管理 Service 接口
 *
 * @author 星汉管理员
 */
public interface WorkingProcedureService {

    /**
     * 创建工序管理
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createWorkingProcedure(@Valid WorkingProcedureSaveReqVO createReqVO);

    /**
     * 更新工序管理
     *
     * @param updateReqVO 更新信息
     */
    void updateWorkingProcedure(@Valid WorkingProcedureSaveReqVO updateReqVO);

    /**
     * 更新工序管理状态
     * @param id
     * @param status
     */
    void updateWorkingProcedureStatus(Long id,Integer status);

    /**
     * 删除工序管理
     *
     * @param id 编号
     */
    void deleteWorkingProcedure(Long id);

    /**
     * 获得工序管理
     *
     * @param id 编号
     * @return 工序管理
     */
    WorkingProcedureDO getWorkingProcedure(Long id);

    /**
     * 获得工序管理分页
     *
     * @param pageReqVO 分页查询
     * @return 工序管理分页
     */
    PageResult<WorkingProcedureDO> getWorkingProcedurePage(WorkingProcedurePageReqVO pageReqVO);

    /**
     * 获得工序管理列表
     * @param reqVO
     * @return
     */
    List<WorkingProcedureDO> getWorkingProcedureList(WorkingProcedureReqVO reqVO);

}