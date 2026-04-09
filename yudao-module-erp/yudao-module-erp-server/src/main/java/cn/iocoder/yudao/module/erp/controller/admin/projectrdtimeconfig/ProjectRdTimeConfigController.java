package cn.iocoder.yudao.module.erp.controller.admin.projectrdtimeconfig;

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

import cn.iocoder.yudao.module.erp.controller.admin.projectrdtimeconfig.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.projectrdtimeconfig.ProjectRdTimeConfigDO;
import cn.iocoder.yudao.module.erp.service.projectrdtimeconfig.ProjectRdTimeConfigService;

@Tag(name = "管理后台 - 项目研发时间配置")
@RestController
@RequestMapping("/erp/project-rd-time-config")
@Validated
public class ProjectRdTimeConfigController {

    @Resource
    private ProjectRdTimeConfigService projectRdTimeConfigService;

    @PostMapping("/create")
    @Operation(summary = "创建项目研发时间配置")
    @PreAuthorize("@ss.hasPermission('erp:project-rd-time-config:create')")
    public CommonResult<Long> createProjectRdTimeConfig(@Valid @RequestBody ProjectRdTimeConfigSaveReqVO createReqVO) {
        return success(projectRdTimeConfigService.createProjectRdTimeConfig(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新项目研发时间配置")
    @PreAuthorize("@ss.hasPermission('erp:project-rd-time-config:update')")
    public CommonResult<Boolean> updateProjectRdTimeConfig(@Valid @RequestBody ProjectRdTimeConfigSaveReqVO updateReqVO) {
        projectRdTimeConfigService.updateProjectRdTimeConfig(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除项目研发时间配置")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('erp:project-rd-time-config:delete')")
    public CommonResult<Boolean> deleteProjectRdTimeConfig(@RequestParam("id") Long id) {
        projectRdTimeConfigService.deleteProjectRdTimeConfig(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得项目研发时间配置")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('erp:project-rd-time-config:query')")
    public CommonResult<ProjectRdTimeConfigRespVO> getProjectRdTimeConfig(@RequestParam("id") Long id) {
        ProjectRdTimeConfigDO projectRdTimeConfig = projectRdTimeConfigService.getProjectRdTimeConfig(id);
        return success(BeanUtils.toBean(projectRdTimeConfig, ProjectRdTimeConfigRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得项目研发时间配置分页")
    @PreAuthorize("@ss.hasPermission('erp:project-rd-time-config:query')")
    public CommonResult<PageResult<ProjectRdTimeConfigRespVO>> getProjectRdTimeConfigPage(@Valid ProjectRdTimeConfigPageReqVO pageReqVO) {
        PageResult<ProjectRdTimeConfigDO> pageResult = projectRdTimeConfigService.getProjectRdTimeConfigPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ProjectRdTimeConfigRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出项目研发时间配置 Excel")
    @PreAuthorize("@ss.hasPermission('erp:project-rd-time-config:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportProjectRdTimeConfigExcel(@Valid ProjectRdTimeConfigPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ProjectRdTimeConfigDO> list = projectRdTimeConfigService.getProjectRdTimeConfigPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "项目研发时间配置.xls", "数据", ProjectRdTimeConfigRespVO.class,
                        BeanUtils.toBean(list, ProjectRdTimeConfigRespVO.class));
    }

}