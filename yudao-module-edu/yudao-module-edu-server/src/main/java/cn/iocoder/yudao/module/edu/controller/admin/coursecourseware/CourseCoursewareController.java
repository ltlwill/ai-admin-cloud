package cn.iocoder.yudao.module.edu.controller.admin.coursecourseware;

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

import cn.iocoder.yudao.module.edu.controller.admin.coursecourseware.vo.*;
import cn.iocoder.yudao.module.edu.dal.dataobject.coursecourseware.CourseCoursewareDO;
import cn.iocoder.yudao.module.edu.service.coursecourseware.CourseCoursewareService;

@Tag(name = "管理后台 - 课程与课件关系")
@RestController
@RequestMapping("/edu/course-courseware")
@Validated
public class CourseCoursewareController {

    @Resource
    private CourseCoursewareService courseCoursewareService;

    @PostMapping("/create")
    @Operation(summary = "创建课程与课件关系")
    @PreAuthorize("@ss.hasPermission('edu:course-courseware:create')")
    public CommonResult<Long> createCourseCourseware(@Valid @RequestBody CourseCoursewareSaveReqVO createReqVO) {
        return success(courseCoursewareService.createCourseCourseware(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新课程与课件关系")
    @PreAuthorize("@ss.hasPermission('edu:course-courseware:update')")
    public CommonResult<Boolean> updateCourseCourseware(@Valid @RequestBody CourseCoursewareSaveReqVO updateReqVO) {
        courseCoursewareService.updateCourseCourseware(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除课程与课件关系")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('edu:course-courseware:delete')")
    public CommonResult<Boolean> deleteCourseCourseware(@RequestParam("id") Long id) {
        courseCoursewareService.deleteCourseCourseware(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得课程与课件关系")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('edu:course-courseware:query')")
    public CommonResult<CourseCoursewareRespVO> getCourseCourseware(@RequestParam("id") Long id) {
        CourseCoursewareDO courseCourseware = courseCoursewareService.getCourseCourseware(id);
        return success(BeanUtils.toBean(courseCourseware, CourseCoursewareRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得课程与课件关系分页")
    @PreAuthorize("@ss.hasPermission('edu:course-courseware:query')")
    public CommonResult<PageResult<CourseCoursewareRespVO>> getCourseCoursewarePage(@Valid CourseCoursewarePageReqVO pageReqVO) {
        PageResult<CourseCoursewareDO> pageResult = courseCoursewareService.getCourseCoursewarePage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, CourseCoursewareRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出课程与课件关系 Excel")
    @PreAuthorize("@ss.hasPermission('edu:course-courseware:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportCourseCoursewareExcel(@Valid CourseCoursewarePageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<CourseCoursewareDO> list = courseCoursewareService.getCourseCoursewarePage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "课程与课件关系.xls", "数据", CourseCoursewareRespVO.class,
                        BeanUtils.toBean(list, CourseCoursewareRespVO.class));
    }

}