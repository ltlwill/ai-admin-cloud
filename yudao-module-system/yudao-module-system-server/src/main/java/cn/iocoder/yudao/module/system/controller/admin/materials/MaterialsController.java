package cn.iocoder.yudao.module.system.controller.admin.materials;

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

import cn.iocoder.yudao.module.system.controller.admin.materials.vo.*;
import cn.iocoder.yudao.module.system.dal.dataobject.materials.MaterialsDO;
import cn.iocoder.yudao.module.system.service.materials.MaterialsService;

@Tag(name = "管理后台 - 系统物料")
@RestController
@RequestMapping("/system/materials")
@Validated
public class MaterialsController {

    @Resource
    private MaterialsService materialsService;

    @PostMapping("/create")
    @Operation(summary = "创建系统物料")
    @PreAuthorize("@ss.hasPermission('system:materials:create')")
    public CommonResult<Integer> createMaterials(@Valid @RequestBody MaterialsSaveReqVO createReqVO) {
        return success(materialsService.createMaterials(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新系统物料")
    @PreAuthorize("@ss.hasPermission('system:materials:update')")
    public CommonResult<Boolean> updateMaterials(@Valid @RequestBody MaterialsSaveReqVO updateReqVO) {
        materialsService.updateMaterials(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除系统物料")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('system:materials:delete')")
    public CommonResult<Boolean> deleteMaterials(@RequestParam("id") Integer id) {
        materialsService.deleteMaterials(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得系统物料")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('system:materials:query')")
    public CommonResult<MaterialsRespVO> getMaterials(@RequestParam("id") Integer id) {
        MaterialsDO materials = materialsService.getMaterials(id);
        return success(BeanUtils.toBean(materials, MaterialsRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得系统物料分页")
    @PreAuthorize("@ss.hasPermission('system:materials:query')")
    public CommonResult<PageResult<MaterialsRespVO>> getMaterialsPage(@Valid MaterialsPageReqVO pageReqVO) {
        PageResult<MaterialsDO> pageResult = materialsService.getMaterialsPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, MaterialsRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出系统物料 Excel")
    @PreAuthorize("@ss.hasPermission('system:materials:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportMaterialsExcel(@Valid MaterialsPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<MaterialsDO> list = materialsService.getMaterialsPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "系统物料.xls", "数据", MaterialsRespVO.class,
                        BeanUtils.toBean(list, MaterialsRespVO.class));
    }

}