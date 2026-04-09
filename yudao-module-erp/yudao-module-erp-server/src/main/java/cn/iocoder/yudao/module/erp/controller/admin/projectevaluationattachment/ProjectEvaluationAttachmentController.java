package cn.iocoder.yudao.module.erp.controller.admin.projectevaluationattachment;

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

import cn.iocoder.yudao.module.erp.controller.admin.projectevaluationattachment.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.projectevaluationattachment.ProjectEvaluationAttachmentDO;
import cn.iocoder.yudao.module.erp.service.projectevaluationattachment.ProjectEvaluationAttachmentService;

@Tag(name = "管理后台 - 项目价值评估附件")
@RestController
@RequestMapping("/erp/project-evaluation-attachment")
@Validated
public class ProjectEvaluationAttachmentController {

    @Resource
    private ProjectEvaluationAttachmentService projectEvaluationAttachmentService;

    @PostMapping("/create")
    @Operation(summary = "创建项目价值评估附件")
    @PreAuthorize("@ss.hasPermission('erp:project-evaluation-attachment:create')")
    public CommonResult<Long> createProjectEvaluationAttachment(@Valid @RequestBody ProjectEvaluationAttachmentSaveReqVO createReqVO) {
        return success(projectEvaluationAttachmentService.createProjectEvaluationAttachment(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新项目价值评估附件")
    @PreAuthorize("@ss.hasPermission('erp:project-evaluation-attachment:update')")
    public CommonResult<Boolean> updateProjectEvaluationAttachment(@Valid @RequestBody ProjectEvaluationAttachmentSaveReqVO updateReqVO) {
        projectEvaluationAttachmentService.updateProjectEvaluationAttachment(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除项目价值评估附件")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('erp:project-evaluation-attachment:delete')")
    public CommonResult<Boolean> deleteProjectEvaluationAttachment(@RequestParam("id") Long id) {
        projectEvaluationAttachmentService.deleteProjectEvaluationAttachment(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得项目价值评估附件")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('erp:project-evaluation-attachment:query')")
    public CommonResult<ProjectEvaluationAttachmentRespVO> getProjectEvaluationAttachment(@RequestParam("id") Long id) {
        ProjectEvaluationAttachmentDO projectEvaluationAttachment = projectEvaluationAttachmentService.getProjectEvaluationAttachment(id);
        return success(BeanUtils.toBean(projectEvaluationAttachment, ProjectEvaluationAttachmentRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得项目价值评估附件分页")
    @PreAuthorize("@ss.hasPermission('erp:project-evaluation-attachment:query')")
    public CommonResult<PageResult<ProjectEvaluationAttachmentRespVO>> getProjectEvaluationAttachmentPage(@Valid ProjectEvaluationAttachmentPageReqVO pageReqVO) {
        PageResult<ProjectEvaluationAttachmentDO> pageResult = projectEvaluationAttachmentService.getProjectEvaluationAttachmentPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ProjectEvaluationAttachmentRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出项目价值评估附件 Excel")
    @PreAuthorize("@ss.hasPermission('erp:project-evaluation-attachment:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportProjectEvaluationAttachmentExcel(@Valid ProjectEvaluationAttachmentPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ProjectEvaluationAttachmentDO> list = projectEvaluationAttachmentService.getProjectEvaluationAttachmentPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "项目价值评估附件.xls", "数据", ProjectEvaluationAttachmentRespVO.class,
                        BeanUtils.toBean(list, ProjectEvaluationAttachmentRespVO.class));
    }

}