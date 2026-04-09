package cn.iocoder.yudao.module.erp.controller.admin.workingprocedure;

import org.springframework.web.bind.annotation.*;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.security.access.prepost.PreAuthorize;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Operation;

import jakarta.validation.*;
import jakarta.servlet.http.*;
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

import cn.iocoder.yudao.module.erp.controller.admin.workingprocedure.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.workingprocedure.WorkingProcedureDO;
import cn.iocoder.yudao.module.erp.service.workingprocedure.WorkingProcedureService;

@Tag(name = "管理后台 - 工序管理")
@RestController
@RequestMapping("/erp/working-procedure")
@Validated
public class WorkingProcedureController {

    @Resource
    private WorkingProcedureService workingProcedureService;

    @PostMapping("/create")
    @Operation(summary = "创建工序管理")
    @PreAuthorize("@ss.hasPermission('erp:working-procedure:create')")
    public CommonResult<Long> createWorkingProcedure(@Valid @RequestBody WorkingProcedureSaveReqVO createReqVO) {
        return success(workingProcedureService.createWorkingProcedure(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新工序管理")
    @PreAuthorize("@ss.hasPermission('erp:working-procedure:update')")
    public CommonResult<Boolean> updateWorkingProcedure(@Valid @RequestBody WorkingProcedureSaveReqVO updateReqVO) {
        workingProcedureService.updateWorkingProcedure(updateReqVO);
        return success(true);
    }

    @PutMapping("/update-status")
    @Operation(summary = "更新车间管理状态")
    @PreAuthorize("@ss.hasPermission('erp:working-procedure:update')")
    public CommonResult<Boolean> updateWorkingProcedureStatus(@Valid @RequestParam("id") Long id,@RequestParam("status") Integer status ) {
        workingProcedureService.updateWorkingProcedureStatus(id,status);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除工序管理")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('erp:working-procedure:delete')")
    public CommonResult<Boolean> deleteWorkingProcedure(@RequestParam("id") Long id) {
        workingProcedureService.deleteWorkingProcedure(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得工序管理")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('erp:working-procedure:query')")
    public CommonResult<WorkingProcedureRespVO> getWorkingProcedure(@RequestParam("id") Long id) {
        WorkingProcedureDO workingProcedure = workingProcedureService.getWorkingProcedure(id);
        return success(BeanUtils.toBean(workingProcedure, WorkingProcedureRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得工序管理分页")
    @PreAuthorize("@ss.hasPermission('erp:working-procedure:query')")
    public CommonResult<PageResult<WorkingProcedureRespVO>> getWorkingProcedurePage(@Valid WorkingProcedurePageReqVO pageReqVO) {
        PageResult<WorkingProcedureDO> pageResult = workingProcedureService.getWorkingProcedurePage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, WorkingProcedureRespVO.class));
    }

    @GetMapping(value = {"/list-all-simple", "/simple-list"})
    @Operation(summary = "获取工序精简信息列表", description = "主要用于前端的下拉选项")
    public CommonResult<List<WorkingProcedureRespVO>> getSimpleWorkingProcedureList(WorkingProcedureReqVO reqVO) {
        List<WorkingProcedureDO> list = workingProcedureService.getWorkingProcedureList(reqVO);
        return success(BeanUtils.toBean(list, WorkingProcedureRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出工序管理 Excel")
    @PreAuthorize("@ss.hasPermission('erp:working-procedure:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportWorkingProcedureExcel(@Valid WorkingProcedurePageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<WorkingProcedureDO> list = workingProcedureService.getWorkingProcedurePage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "工序管理.xls", "数据", WorkingProcedureRespVO.class,
                        BeanUtils.toBean(list, WorkingProcedureRespVO.class));
    }

}