package cn.iocoder.yudao.module.erp.controller.admin.projectevaluation;

import org.apache.commons.lang3.StringUtils;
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

import cn.iocoder.yudao.module.erp.controller.admin.projectevaluation.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.projectevaluation.ProjectEvaluationDO;
import cn.iocoder.yudao.module.erp.service.projectevaluation.ProjectEvaluationService;

@Tag(name = "管理后台 - 项目价值评估")
@RestController
@RequestMapping("/erp/project-evaluation")
@Validated
public class ProjectEvaluationController {

    @Resource
    private ProjectEvaluationService projectEvaluationService;

    @PostMapping("/create")
    @Operation(summary = "创建项目价值评估")
    @PreAuthorize("@ss.hasPermission('erp:project-evaluation:create')")
    public CommonResult<Long> createProjectEvaluation(@Valid @RequestBody ProjectEvaluationSaveReqVO createReqVO) {
        return success(projectEvaluationService.createProjectEvaluation(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新项目价值评估")
    @PreAuthorize("@ss.hasPermission('erp:project-evaluation:update')")
    public CommonResult<Boolean> updateProjectEvaluation(@Valid @RequestBody ProjectEvaluationSaveReqVO updateReqVO) {
        projectEvaluationService.updateProjectEvaluation(updateReqVO);
        return success(true);
    }

    @PutMapping("/update-details")
    @Operation(summary = "更新项目价值评估")
    @PreAuthorize("@ss.hasPermission('erp:project-evaluation:input')")
    public CommonResult<ProjectEvaluationRespVO> updateProjectEvaluationDetails(@Valid @RequestBody ProjectEvaluationUpdateDetailReqVO updateReqVO) {
        ProjectEvaluationRespVO respVO = projectEvaluationService.updateProjectEvaluationDetails(updateReqVO);
        return success(respVO);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除项目价值评估")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('erp:project-evaluation:delete')")
    public CommonResult<Boolean> deleteProjectEvaluation(@RequestParam("id") Long id) {
        projectEvaluationService.deleteProjectEvaluation(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得项目价值评估")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('erp:project-evaluation:query')")
    public CommonResult<ProjectEvaluationRespVO> getProjectEvaluation(@RequestParam("id") Long id) {
        ProjectEvaluationDO projectEvaluation = projectEvaluationService.getProjectEvaluation(id);
        return success(BeanUtils.toBean(projectEvaluation, ProjectEvaluationRespVO.class));
    }

    @GetMapping("/get-detail")
    @Operation(summary = "获得项目价值评估明细")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('erp:project-evaluation:query')")
    public CommonResult<ProjectEvaluationRespVO> getProjectEvaluationDetail(@RequestParam("id") Long id) {
        ProjectEvaluationRespVO respVO = projectEvaluationService.getProjectEvaluationDetailById(id);
        return success(respVO);
    }

    @GetMapping("/page")
    @Operation(summary = "获得项目价值评估分页")
    @PreAuthorize("@ss.hasPermission('erp:project-evaluation:query')")
    public CommonResult<PageResult<ProjectEvaluationRespVO>> getProjectEvaluationPage(@Valid ProjectEvaluationPageReqVO pageReqVO) {
        PageResult<ProjectEvaluationDO> pageResult = projectEvaluationService.getProjectEvaluationPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ProjectEvaluationRespVO.class));
    }

    @GetMapping("/result-page")
    @Operation(summary = "获得项目价值评估分页")
    @PreAuthorize("@ss.hasPermission('erp:project-evaluation:query')")
    public CommonResult<PageResult<ProjectEvaluationResultRespVO>> getProjectEvaluationResultPage(@Valid ProjectEvaluationPageReqVO pageReqVO) {
        PageResult<ProjectEvaluationResultRespVO> pageResult = projectEvaluationService.getProjectEvaluationResultPage(pageReqVO);
        return success(pageResult);
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出项目价值评估 Excel")
    @PreAuthorize("@ss.hasPermission('erp:project-evaluation:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportProjectEvaluationExcel(@Valid ProjectEvaluationPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ProjectEvaluationDO> list = projectEvaluationService.getProjectEvaluationPage(pageReqVO).getList();
        Optional.ofNullable(list).orElse(Collections.emptyList()).forEach(t -> {
            if(StringUtils.isNotBlank(t.getPlmCode())){
                t.setCode(t.getPlmCode());
            }
        });
        // 导出 Excel
        ExcelUtils.write(response, "项目价值评估.xls", "数据", ProjectEvaluationExcelRespVO.class,
                        BeanUtils.toBean(list, ProjectEvaluationExcelRespVO.class));
    }

    @GetMapping("/export-result-excel")
    @Operation(summary = "导出项目价值评估 Excel")
    @PreAuthorize("@ss.hasPermission('erp:project-evaluation:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportProjectEvaluationResultExcel(@Valid ProjectEvaluationPageReqVO pageReqVO,
                                             HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ProjectEvaluationResultRespVO> list = projectEvaluationService.getProjectEvaluationResultPage(pageReqVO).getList();
        Optional.ofNullable(list).orElse(Collections.emptyList()).forEach(t -> {
            if(StringUtils.isNotBlank(t.getPlmCode())){
                t.setCode(t.getPlmCode());
            }
        });
        // 导出 Excel
        ExcelUtils.write(response, "项目价值评估.xls", "数据", ProjectEvaluationResultExcelRespVO.class,
                BeanUtils.toBean(list, ProjectEvaluationResultExcelRespVO.class));
    }

    @GetMapping("/open/init-data")
    @Operation(summary = "初始化数据")
    public CommonResult<Map<String, Object>> getInitData(@Valid ProjectEvaluationPageReqVO pageReqVO) {
        Map<String, Object> result = projectEvaluationService.getInitData();
        return success(result);
    }

    @GetMapping("/open/query-stage-data")
    @Operation(summary = "查询阶段数据")
    public CommonResult<List<ProjectEvaluationRdTptRespVO>> queryStageData(@Valid String stageName) {
        List<ProjectEvaluationRdTptRespVO> list = projectEvaluationService.queryStageData(stageName);
        return success(list);
    }

    @PostMapping("/reset-stage-info")
    @Operation(summary = "重置阶段信息")
    public CommonResult<Boolean> resetStageInfo(Long id, @RequestBody List<String> fieldNames){
        projectEvaluationService.resetStageInfo(id, fieldNames);
        return success(true);
    }

    @GetMapping("/stage-upgrade")
    public CommonResult<Boolean> upgradeProjectStageInfo(){
        projectEvaluationService.upgradeProjectStageInfo();
        return success(true);
    }

    @PutMapping("/terminate")
    @Operation(summary = "终止项目")
    public CommonResult<ProjectEvaluationRespVO> terminateProject(@Valid Long id, String terminationReason) {
        ProjectEvaluationDO projectEvaluationDO = projectEvaluationService.terminateProject(id, terminationReason);
        return success(BeanUtils.toBean(projectEvaluationDO, ProjectEvaluationRespVO.class));
    }

    @PutMapping("/cancel-terminate")
    @Operation(summary = "取消终止项目")
    public CommonResult<ProjectEvaluationRespVO> cancelTerminateProject(@Valid Long id) {
        ProjectEvaluationDO projectEvaluationDO = projectEvaluationService.cancelTerminateProject(id);
        return success(BeanUtils.toBean(projectEvaluationDO, ProjectEvaluationRespVO.class));
    }

}