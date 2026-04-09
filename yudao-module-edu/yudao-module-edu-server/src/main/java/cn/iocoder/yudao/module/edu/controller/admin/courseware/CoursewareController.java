package cn.iocoder.yudao.module.edu.controller.admin.courseware;

import lombok.extern.slf4j.Slf4j;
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

import cn.iocoder.yudao.module.edu.controller.admin.courseware.vo.*;
import cn.iocoder.yudao.module.edu.dal.dataobject.courseware.CoursewareDO;
import cn.iocoder.yudao.module.edu.service.courseware.CoursewareService;
import org.springframework.web.multipart.MultipartFile;

@Tag(name = "管理后台 - 课件管理")
@RestController
@RequestMapping("/edu/courseware")
@Validated
@Slf4j
public class CoursewareController {

    @Resource
    private CoursewareService coursewareService;

    @PostMapping("/create")
    @Operation(summary = "创建课件管理")
    @PreAuthorize("@ss.hasPermission('edu:courseware:create')")
    public CommonResult<Long> createCourseware(@Valid @RequestBody CoursewareSaveReqVO createReqVO) {
        return success(coursewareService.createCourseware(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新课件管理")
    @PreAuthorize("@ss.hasPermission('edu:courseware:update')")
    public CommonResult<Boolean> updateCourseware(@Valid @RequestBody CoursewareSaveReqVO updateReqVO) {
        coursewareService.updateCourseware(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除课件管理")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('edu:courseware:delete')")
    public CommonResult<Boolean> deleteCourseware(@RequestParam("id") Long id) {
        coursewareService.deleteCourseware(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得课件管理")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('edu:courseware:query')")
    public CommonResult<CoursewareRespVO> getCourseware(@RequestParam("id") Long id) {
        CoursewareDO courseware = coursewareService.getCourseware(id);
        return success(BeanUtils.toBean(courseware, CoursewareRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得课件管理分页")
    @PreAuthorize("@ss.hasPermission('edu:courseware:query')")
    public CommonResult<PageResult<CoursewareRespVO>> getCoursewarePage(@Valid CoursewarePageReqVO pageReqVO) {
        PageResult<CoursewareDO> pageResult = coursewareService.getCoursewarePage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, CoursewareRespVO.class));
    }

    @GetMapping("/simple-list")
    @Operation(summary = "获得课件管理列表数据")
    @PreAuthorize("@ss.hasPermission('edu:courseware:query')")
    public CommonResult<List<CoursewareRespVO>> getSimpleCoursewareList(@Valid CoursewarePageReqVO pageReqVO) {
        List<CoursewareDO> list = coursewareService.getSimpleCoursewareList(pageReqVO);
        return success(BeanUtils.toBean(list, CoursewareRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出课件管理 Excel")
    @PreAuthorize("@ss.hasPermission('edu:courseware:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportCoursewareExcel(@Valid CoursewarePageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<CoursewareDO> list = coursewareService.getCoursewarePage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "课件管理.xls", "数据", CoursewareRespVO.class,
                        BeanUtils.toBean(list, CoursewareRespVO.class));
    }

    @PostMapping("/upload")
    @Operation(summary = "上传文件")
    @PreAuthorize("@ss.hasPermission('edu:courseware:create')")
    public CommonResult<Boolean> uploadFile(@RequestParam("file") MultipartFile file, CoursewareSaveReqVO reqVO) {
        try {
            coursewareService.uploadFile(file,reqVO);
            return success(true);
        } catch (Exception e) {
            log.error("课件文件上传失败: " + e.getMessage());
        }
        return success(false);
    }

}