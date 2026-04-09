package cn.iocoder.yudao.module.erp.controller.admin.employee;

import org.springframework.core.io.ClassPathResource;
import org.springframework.util.ResourceUtils;
import org.springframework.web.bind.annotation.*;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.security.access.prepost.PreAuthorize;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Operation;

import jakarta.validation.constraints.*;
import jakarta.validation.*;
import jakarta.servlet.http.*;

import java.io.InputStream;
import java.util.*;
import java.io.IOException;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import static cn.iocoder.yudao.framework.apilog.core.enums.OperateTypeEnum.*;

import cn.iocoder.yudao.module.erp.controller.admin.employee.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.employee.EmployeeDO;
import cn.iocoder.yudao.module.erp.service.employee.EmployeeService;

@Tag(name = "管理后台 - 员工入职登记")
@RestController
@RequestMapping("/erp/employee")
@Validated
public class EmployeeController {

    private static final String EMPLOYEE_EXPORT_TEMPLATE_PATH = "employee/export_template.xlsx";

    @Resource
    private EmployeeService employeeService;

    @PostMapping("/create")
    @Operation(summary = "创建员工入职登记")
    @PreAuthorize("@ss.hasPermission('erp:employee:create')")
    public CommonResult<Long> createEmployee(@Valid @RequestBody EmployeeSaveReqVO createReqVO) {
        return success(employeeService.createEmployee(createReqVO));
    }

    @PostMapping("/open/create")
    @Operation(summary = "创建员工入职登记")
//    @PreAuthorize("@ss.hasPermission('erp:employee:create')")
    public CommonResult<EmployeeRespVO> openCreateEmployee(@Valid @RequestBody EmployeeSaveReqVO createReqVO) {
        EmployeeDO employeeDO = employeeService.openCreateEmployee(createReqVO);
        return success(BeanUtils.toBean(employeeDO, EmployeeRespVO.class));
    }

    @PutMapping("/update")
    @Operation(summary = "更新员工入职登记")
    @PreAuthorize("@ss.hasPermission('erp:employee:update')")
    public CommonResult<Boolean> updateEmployee(@Valid @RequestBody EmployeeSaveReqVO updateReqVO) {
        employeeService.updateEmployee(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除员工入职登记")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('erp:employee:delete')")
    public CommonResult<Boolean> deleteEmployee(@RequestParam("id") Long id) {
        employeeService.deleteEmployee(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得员工入职登记")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('erp:employee:query')")
    public CommonResult<EmployeeRespVO> getEmployee(@RequestParam("id") Long id) {
        EmployeeDO employee = employeeService.getEmployee(id);
        return success(BeanUtils.toBean(employee, EmployeeRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得员工入职登记分页")
    @PreAuthorize("@ss.hasPermission('erp:employee:query')")
    public CommonResult<PageResult<EmployeeRespVO>> getEmployeePage(@Valid EmployeePageReqVO pageReqVO) {
        PageResult<EmployeeDO> pageResult = employeeService.getEmployeePage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, EmployeeRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出员工入职登记 Excel")
    @PreAuthorize("@ss.hasPermission('erp:employee:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportEmployeeExcel(@Valid EmployeePageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<EmployeeDO> list = employeeService.getEmployeePage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "员工入职登记.xls", "数据", EmployeeRespVO.class,
                        BeanUtils.toBean(list, EmployeeRespVO.class));
    }

    @GetMapping("/export-template-excel")
    @Operation(summary = "导出员工入职登记 Excel")
    @PreAuthorize("@ss.hasPermission('erp:employee:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportEmployeeExcel4KingDeeTemplate(@Valid EmployeePageReqVO pageReqVO,
                                    HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<EmployeeDO> list = employeeService.getEmployeePage(pageReqVO).getList();

        InputStream templateIns =  new ClassPathResource(EMPLOYEE_EXPORT_TEMPLATE_PATH).getInputStream();
        ExcelUtils.write(response, "员工入职登记.xls", 0,3, templateIns,
                BeanUtils.toBean(list, EmployeeRespVO.class));
    }

}