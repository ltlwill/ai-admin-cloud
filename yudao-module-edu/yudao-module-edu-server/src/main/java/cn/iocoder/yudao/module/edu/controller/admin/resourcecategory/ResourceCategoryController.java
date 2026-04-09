package cn.iocoder.yudao.module.edu.controller.admin.resourcecategory;

import cn.hutool.core.lang.tree.TreeNode;
import cn.hutool.core.lang.tree.TreeUtil;
import cn.iocoder.yudao.module.edu.util.TreeUtils;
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

import cn.iocoder.yudao.module.edu.controller.admin.resourcecategory.vo.*;
import cn.iocoder.yudao.module.edu.dal.dataobject.resourcecategory.ResourceCategoryDO;
import cn.iocoder.yudao.module.edu.service.resourcecategory.ResourceCategoryService;

@Tag(name = "管理后台 - EDU培训教育资源分类")
@RestController
@RequestMapping("/edu/resource-category")
@Validated
public class ResourceCategoryController {

    @Resource
    private ResourceCategoryService resourceCategoryService;

    @PostMapping("/create")
    @Operation(summary = "创建EDU培训教育资源分类")
    @PreAuthorize("@ss.hasPermission('edu:resource-category:create')")
    public CommonResult<Long> createResourceCategory(@Valid @RequestBody ResourceCategorySaveReqVO createReqVO) {
        return success(resourceCategoryService.createResourceCategory(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新EDU培训教育资源分类")
    @PreAuthorize("@ss.hasPermission('edu:resource-category:update')")
    public CommonResult<Boolean> updateResourceCategory(@Valid @RequestBody ResourceCategorySaveReqVO updateReqVO) {
        resourceCategoryService.updateResourceCategory(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除EDU培训教育资源分类")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('edu:resource-category:delete')")
    public CommonResult<Boolean> deleteResourceCategory(@RequestParam("id") Long id) {
        resourceCategoryService.deleteResourceCategory(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得EDU培训教育资源分类")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('edu:resource-category:query')")
    public CommonResult<ResourceCategoryRespVO> getResourceCategory(@RequestParam("id") Long id) {
        ResourceCategoryDO resourceCategory = resourceCategoryService.getResourceCategory(id);
        return success(BeanUtils.toBean(resourceCategory, ResourceCategoryRespVO.class));
    }

    @GetMapping("/tree-data")
    @Operation(summary = "获得EDU培训教育资源分类")
    @PreAuthorize("@ss.hasPermission('edu:resource-category:query')")
    public CommonResult<List<TreeUtils.ResourceCategoryTreeNode>> getResourceCategoryTreeData(Long parentId,Integer type) {
        List<TreeUtils.ResourceCategoryTreeNode> nodes = resourceCategoryService.getResourceCategoryTreeData(parentId,type);
        return success(nodes);
    }

    @GetMapping("/page")
    @Operation(summary = "获得EDU培训教育资源分类分页")
    @PreAuthorize("@ss.hasPermission('edu:resource-category:query')")
    public CommonResult<PageResult<ResourceCategoryRespVO>> getResourceCategoryPage(@Valid ResourceCategoryPageReqVO pageReqVO) {
        PageResult<ResourceCategoryDO> pageResult = resourceCategoryService.getResourceCategoryPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ResourceCategoryRespVO.class));
    }

    @GetMapping("/simple-list")
    @Operation(summary = "获得EDU培训教育资源分类")
    @PreAuthorize("@ss.hasPermission('edu:resource-category:query')")
    public CommonResult<List<ResourceCategoryRespVO>> getSimpleResourceCategoryList(@Valid ResourceCategoryPageReqVO pageReqVO) {
        List<ResourceCategoryDO> list = resourceCategoryService.getSimpleResourceCategoryList(pageReqVO);
        return success(BeanUtils.toBean(list, ResourceCategoryRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出EDU培训教育资源分类 Excel")
    @PreAuthorize("@ss.hasPermission('edu:resource-category:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportResourceCategoryExcel(@Valid ResourceCategoryPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ResourceCategoryDO> list = resourceCategoryService.getResourceCategoryPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "EDU培训教育资源分类.xls", "数据", ResourceCategoryRespVO.class,
                        BeanUtils.toBean(list, ResourceCategoryRespVO.class));
    }

}