package cn.iocoder.yudao.module.erp.service.employee;

import java.util.*;
import jakarta.validation.*;
import cn.iocoder.yudao.module.erp.controller.admin.employee.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.employee.EmployeeDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;

/**
 * 员工入职登记 Service 接口
 *
 * @author 星汉管理员
 */
public interface EmployeeService {

    /**
     * 创建员工入职登记
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createEmployee(@Valid EmployeeSaveReqVO createReqVO);

    /**
     * 创建员工入职登记
     *
     * @param createReqVO 创建信息
     * @return 员工信息
     */
    EmployeeDO openCreateEmployee(@Valid EmployeeSaveReqVO createReqVO);

    /**
     * 更新员工入职登记
     *
     * @param updateReqVO 更新信息
     */
    void updateEmployee(@Valid EmployeeSaveReqVO updateReqVO);

    /**
     * 删除员工入职登记
     *
     * @param id 编号
     */
    void deleteEmployee(Long id);

    /**
     * 获得员工入职登记
     *
     * @param id 编号
     * @return 员工入职登记
     */
    EmployeeDO getEmployee(Long id);

    /**
     * 获得员工入职登记分页
     *
     * @param pageReqVO 分页查询
     * @return 员工入职登记分页
     */
    PageResult<EmployeeDO> getEmployeePage(EmployeePageReqVO pageReqVO);

}