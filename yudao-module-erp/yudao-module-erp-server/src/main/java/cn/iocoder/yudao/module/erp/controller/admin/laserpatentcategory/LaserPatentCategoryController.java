package cn.iocoder.yudao.module.erp.controller.admin.laserpatentcategory;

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

import cn.iocoder.yudao.module.erp.controller.admin.laserpatentcategory.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.laserpatentcategory.LaserPatentCategoryDO;
import cn.iocoder.yudao.module.erp.service.laserpatentcategory.LaserPatentCategoryService;
import org.springframework.web.multipart.MultipartFile;

@Tag(name = "管理后台 - 激光专利分类信息")
@RestController
@RequestMapping("/erp/laser-patent-category")
@Validated
@Slf4j
public class LaserPatentCategoryController {

    @Resource
    private LaserPatentCategoryService laserPatentCategoryService;

    @PostMapping("/create")
    @Operation(summary = "创建激光专利分类信息")
    @PreAuthorize("@ss.hasPermission('erp:laser-patent-category:create')")
    public CommonResult<Long> createLaserPatentCategory(@Valid @RequestBody LaserPatentCategorySaveReqVO createReqVO) {
        return success(laserPatentCategoryService.createLaserPatentCategory(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新激光专利分类信息")
    @PreAuthorize("@ss.hasPermission('erp:laser-patent-category:update')")
    public CommonResult<Boolean> updateLaserPatentCategory(@Valid @RequestBody LaserPatentCategorySaveReqVO updateReqVO) {
        laserPatentCategoryService.updateLaserPatentCategory(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除激光专利分类信息")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('erp:laser-patent-category:delete')")
    public CommonResult<Boolean> deleteLaserPatentCategory(@RequestParam("id") Long id) {
        laserPatentCategoryService.deleteLaserPatentCategory(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得激光专利分类信息")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('erp:laser-patent-category:query')")
    public CommonResult<LaserPatentCategoryRespVO> getLaserPatentCategory(@RequestParam("id") Long id) {
        LaserPatentCategoryDO laserPatentCategory = laserPatentCategoryService.getLaserPatentCategory(id);
        return success(BeanUtils.toBean(laserPatentCategory, LaserPatentCategoryRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得激光专利分类信息分页")
    @PreAuthorize("@ss.hasPermission('erp:laser-patent-category:query')")
    public CommonResult<PageResult<LaserPatentCategoryRespVO>> getLaserPatentCategoryPage(@Valid LaserPatentCategoryPageReqVO pageReqVO) {
        PageResult<LaserPatentCategoryDO> pageResult = laserPatentCategoryService.getLaserPatentCategoryPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, LaserPatentCategoryRespVO.class));
    }

    @GetMapping("/page2")
    @Operation(summary = "获得激光专利分类信息分页")
    @PreAuthorize("@ss.hasPermission('erp:laser-patent-category:query')")
    public CommonResult<PageResult<LaserPatentCategoryRespVO>> getLaserPatentCategoryVOPage(@Valid LaserPatentCategoryPageReqVO pageReqVO) {
        PageResult<LaserPatentCategoryRespVO> pageResult = laserPatentCategoryService.getLaserPatentCategoryVOPage(pageReqVO);
        return success(pageResult);
    }


    @GetMapping("/patentSpider")
    @Operation(summary = "爬取专利")
    public CommonResult<String> patentSpider() throws IOException {
        String pageResult = laserPatentCategoryService.patentSpider();
        return success(pageResult);
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出激光专利分类信息 Excel")
    @PreAuthorize("@ss.hasPermission('erp:laser-patent-category:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportLaserPatentCategoryExcel(@Valid LaserPatentCategoryPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<LaserPatentCategoryDO> list = laserPatentCategoryService.getLaserPatentCategoryPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "激光专利分类信息.xls", "数据", LaserPatentCategoryRespVO.class,
                        BeanUtils.toBean(list, LaserPatentCategoryRespVO.class));
    }

    @PostMapping("/upload")
    @Operation(summary = "上传文件")
    @PreAuthorize("@ss.hasPermission('erp:laser-patent-category:create')")
    public CommonResult<Boolean> uploadFile(@RequestParam("file") MultipartFile file) {
        if (file.isEmpty()) {
            return success(false);
        }
        try {
            laserPatentCategoryService.uploadFile(file);
            return success(true);
        } catch (Exception e) {
            log.error("专利文件上传失败: " + e.getMessage());
        }
        return success(false);
    }

}