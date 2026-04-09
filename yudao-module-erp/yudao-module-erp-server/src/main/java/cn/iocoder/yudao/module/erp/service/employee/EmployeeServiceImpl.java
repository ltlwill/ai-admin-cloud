package cn.iocoder.yudao.module.erp.service.employee;

import cn.iocoder.yudao.framework.common.util.date.ChinaTimeUtils;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import jakarta.validation.Valid;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import cn.iocoder.yudao.module.erp.controller.admin.employee.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.employee.EmployeeDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.erp.dal.mysql.employee.EmployeeMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.erp.enums.ErrorCodeConstants.*;

/**
 * 员工入职登记 Service 实现类
 *
 * @author 星汉管理员
 */
@Service
@Validated
public class EmployeeServiceImpl implements EmployeeService {

    private final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy/MM/dd");
    private final DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    @Resource
    private EmployeeMapper employeeMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createEmployee(EmployeeSaveReqVO createReqVO) {
        validateEmployeeNumberNotExists(createReqVO.getId(),createReqVO.getEmpNumber());
        // 插入
        EmployeeDO employee = BeanUtils.toBean(createReqVO, EmployeeDO.class);
        employeeMapper.insert(employee);
        // 返回
        return employee.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public EmployeeDO openCreateEmployee(@Valid EmployeeSaveReqVO createReqVO){
        validateEmployeeNumberNotExists(createReqVO.getId(),createReqVO.getEmpNumber());
        EmployeeDO employee = BeanUtils.toBean(createReqVO, EmployeeDO.class);
        setDefaultEmployeeInfo(employee);
        employeeMapper.insert(employee);
        return employee;
    }

    private void validateEmployeeNumberNotExists(Long id,String empNo){
        if(StringUtils.isBlank(empNo)){
            return;
        }
        Long count = employeeMapper.selectCount(new LambdaQueryWrapperX<EmployeeDO>()
                .neIfPresent(EmployeeDO::getId, id)
                .eq(EmployeeDO::getEmpNumber, empNo));
        if(count > 0){
            throw exception(EMPLOYEE_NO_IS_EXISTS);
        }
    }

    private EmployeeDO setDefaultEmployeeInfo(EmployeeDO employeeDO){
        final LocalDateTime now = ChinaTimeUtils.getCurrentChinaTime();
        employeeDO.setBizDate(now.format(DATE_FORMATTER));
        employeeDO.setSubmitTime(now.format(DATE_TIME_FORMATTER));
//        employeeDO.setPosition("");
        employeeDO.setEmpType("002##试用员工");
        employeeDO.setJxbz("JX02##计加班费");
        employeeDO.setLx("01##DL");
        employeeDO.setXxz("02##加班费");
        return employeeDO;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateEmployee(EmployeeSaveReqVO updateReqVO) {
        // 校验存在
        validateEmployeeExists(updateReqVO.getId());
        validateEmployeeNumberNotExists(updateReqVO.getId(),updateReqVO.getEmpNumber());
        // 更新
        EmployeeDO updateObj = BeanUtils.toBean(updateReqVO, EmployeeDO.class);
        employeeMapper.updateById(updateObj);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteEmployee(Long id) {
        // 校验存在
        validateEmployeeExists(id);
        // 删除
        employeeMapper.deleteById(id);
    }

    private void validateEmployeeExists(Long id) {
        if (employeeMapper.selectById(id) == null) {
            throw exception(EMPLOYEE_NOT_EXISTS);
        }
    }

    @Override
    public EmployeeDO getEmployee(Long id) {
        return employeeMapper.selectById(id);
    }

    @Override
    public PageResult<EmployeeDO> getEmployeePage(EmployeePageReqVO pageReqVO) {
        return employeeMapper.selectPage(pageReqVO);
    }

}