package cn.iocoder.yudao.module.erp.controller.admin.projecttargettimeconfig;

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

import cn.iocoder.yudao.module.erp.controller.admin.projecttargettimeconfig.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.projecttargettimeconfig.ProjectTargetTimeConfigDO;
import cn.iocoder.yudao.module.erp.service.projecttargettimeconfig.ProjectTargetTimeConfigService;

@Tag(name = "管理后台 - 项目价值评估目标时间配置")
@RestController
@RequestMapping("/erp/project-target-time-config")
@Validated
public class ProjectTargetTimeConfigController {

    @Resource
    private ProjectTargetTimeConfigService projectTargetTimeConfigService;

    @PostMapping("/create")
    @Operation(summary = "创建项目价值评估目标时间配置")
    @PreAuthorize("@ss.hasPermission('erp:project-target-time-config:create')")
    public CommonResult<Long> createProjectTargetTimeConfig(@Valid @RequestBody ProjectTargetTimeConfigSaveReqVO createReqVO) {
        return success(projectTargetTimeConfigService.createProjectTargetTimeConfig(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新项目价值评估目标时间配置")
    @PreAuthorize("@ss.hasPermission('erp:project-target-time-config:update')")
    public CommonResult<Boolean> updateProjectTargetTimeConfig(@Valid @RequestBody ProjectTargetTimeConfigSaveReqVO updateReqVO) {
        projectTargetTimeConfigService.updateProjectTargetTimeConfig(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除项目价值评估目标时间配置")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('erp:project-target-time-config:delete')")
    public CommonResult<Boolean> deleteProjectTargetTimeConfig(@RequestParam("id") Long id) {
        projectTargetTimeConfigService.deleteProjectTargetTimeConfig(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得项目价值评估目标时间配置")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('erp:project-target-time-config:query')")
    public CommonResult<ProjectTargetTimeConfigRespVO> getProjectTargetTimeConfig(@RequestParam("id") Long id) {
        ProjectTargetTimeConfigDO projectTargetTimeConfig = projectTargetTimeConfigService.getProjectTargetTimeConfig(id);
        return success(BeanUtils.toBean(projectTargetTimeConfig, ProjectTargetTimeConfigRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得项目价值评估目标时间配置分页")
    @PreAuthorize("@ss.hasPermission('erp:project-target-time-config:query')")
    public CommonResult<PageResult<ProjectTargetTimeConfigRespVO>> getProjectTargetTimeConfigPage(@Valid ProjectTargetTimeConfigPageReqVO pageReqVO) {
        PageResult<ProjectTargetTimeConfigDO> pageResult = projectTargetTimeConfigService.getProjectTargetTimeConfigPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ProjectTargetTimeConfigRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出项目价值评估目标时间配置 Excel")
    @PreAuthorize("@ss.hasPermission('erp:project-target-time-config:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportProjectTargetTimeConfigExcel(@Valid ProjectTargetTimeConfigPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ProjectTargetTimeConfigDO> list = projectTargetTimeConfigService.getProjectTargetTimeConfigPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "项目价值评估目标时间配置.xls", "数据", ProjectTargetTimeConfigRespVO.class,
                        BeanUtils.toBean(list, ProjectTargetTimeConfigRespVO.class));
    }

}