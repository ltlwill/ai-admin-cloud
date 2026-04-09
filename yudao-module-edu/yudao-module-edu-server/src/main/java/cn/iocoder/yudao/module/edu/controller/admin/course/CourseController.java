package cn.iocoder.yudao.module.edu.controller.admin.course;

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

import cn.iocoder.yudao.module.edu.controller.admin.course.vo.*;
import cn.iocoder.yudao.module.edu.dal.dataobject.course.CourseDO;
import cn.iocoder.yudao.module.edu.service.course.CourseService;

@Tag(name = "管理后台 - 课程管理")
@RestController
@RequestMapping("/edu/course")
@Validated
public class CourseController {

    @Resource
    private CourseService courseService;

    @PostMapping("/create")
    @Operation(summary = "创建课程管理")
    @PreAuthorize("@ss.hasPermission('edu:course:create')")
    public CommonResult<Long> createCourse(@Valid @RequestBody CourseSaveReqVO createReqVO) {
        return success(courseService.createCourse(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新课程管理")
    @PreAuthorize("@ss.hasPermission('edu:course:update')")
    public CommonResult<Boolean> updateCourse(@Valid @RequestBody CourseSaveReqVO updateReqVO) {
        courseService.updateCourse(updateReqVO);
        return success(true);
    }

    @PutMapping("/update-status")
    @Operation(summary = "更新课程管理")
    @PreAuthorize("@ss.hasPermission('edu:course:update')")
    public CommonResult<Boolean> updateCourseStatus(@Valid Long id,Integer courseStatus,boolean validate) {
        courseService.updateCourseStatus(id,courseStatus,validate);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除课程管理")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('edu:course:delete')")
    public CommonResult<Boolean> deleteCourse(@RequestParam("id") Long id) {
        courseService.deleteCourse(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得课程管理")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('edu:course:query')")
    public CommonResult<CourseRespVO> getCourse(@RequestParam("id") Long id) {
        CourseDO course = courseService.getCourse(id);
        return success(BeanUtils.toBean(course, CourseRespVO.class));
    }

    @GetMapping("/get-entity")
    @Operation(summary = "获得课程管理")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('edu:course:query')")
    public CommonResult<CourseRespVO> getCourseEntity(@RequestParam("id") Long id) {
        CourseRespVO course = courseService.getCourseEntity(id);
        return success(course);
    }

    @GetMapping("/page")
    @Operation(summary = "获得课程管理分页")
    @PreAuthorize("@ss.hasPermission('edu:course:query')")
    public CommonResult<PageResult<CourseRespVO>> getCoursePage(@Valid CoursePageReqVO pageReqVO) {
        PageResult<CourseDO> pageResult = courseService.getCoursePage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, CourseRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出课程管理 Excel")
    @PreAuthorize("@ss.hasPermission('edu:course:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportCourseExcel(@Valid CoursePageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<CourseDO> list = courseService.getCoursePage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "课程管理.xls", "数据", CourseRespVO.class,
                        BeanUtils.toBean(list, CourseRespVO.class));
    }

}