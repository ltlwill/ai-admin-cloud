package cn.iocoder.yudao.module.erp.service.workingprocedure;

import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import cn.iocoder.yudao.module.erp.controller.admin.workingprocedure.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.workingprocedure.WorkingProcedureDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.erp.dal.mysql.workingprocedure.WorkingProcedureMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.erp.enums.ErrorCodeConstants.*;

/**
 * 工序管理 Service 实现类
 *
 * @author 星汉管理员
 */
@Service
@Validated
public class WorkingProcedureServiceImpl implements WorkingProcedureService {

    @Resource
    private WorkingProcedureMapper workingProcedureMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createWorkingProcedure(WorkingProcedureSaveReqVO createReqVO) {
        // 插入
        WorkingProcedureDO workingProcedure = BeanUtils.toBean(createReqVO, WorkingProcedureDO.class);
        workingProcedureMapper.insert(workingProcedure);
        // 返回
        return workingProcedure.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateWorkingProcedure(WorkingProcedureSaveReqVO updateReqVO) {
        // 校验存在
        validateWorkingProcedureExists(updateReqVO.getId());
        // 更新
        WorkingProcedureDO updateObj = BeanUtils.toBean(updateReqVO, WorkingProcedureDO.class);
        workingProcedureMapper.updateById(updateObj);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateWorkingProcedureStatus(Long id,Integer status){
        validateWorkingProcedureExists(id);
        workingProcedureMapper.updateById(WorkingProcedureDO.builder().id(id).status(status).build());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteWorkingProcedure(Long id) {
        // 校验存在
        validateWorkingProcedureExists(id);
        // 删除
        workingProcedureMapper.deleteById(id);
    }

    private void validateWorkingProcedureExists(Long id) {
        if (workingProcedureMapper.selectById(id) == null) {
            throw exception(BASE_WORKING_PROCEDURE_NOT_EXISTS);
        }
    }

    @Override
    public WorkingProcedureDO getWorkingProcedure(Long id) {
        return workingProcedureMapper.selectById(id);
    }

    @Override
    public PageResult<WorkingProcedureDO> getWorkingProcedurePage(WorkingProcedurePageReqVO pageReqVO) {
        return workingProcedureMapper.selectPage(pageReqVO);
    }

    @Override
    public List<WorkingProcedureDO> getWorkingProcedureList(WorkingProcedureReqVO reqVO){
        return workingProcedureMapper.selectList(reqVO);
    }

}