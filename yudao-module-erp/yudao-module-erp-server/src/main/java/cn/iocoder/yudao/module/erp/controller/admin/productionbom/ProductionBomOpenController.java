package cn.iocoder.yudao.module.erp.controller.admin.productionbom;

import cn.iocoder.yudao.framework.common.pojo.OpenApiConstant;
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

import cn.iocoder.yudao.module.erp.controller.admin.productionbom.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.productionbom.ProductionBomDO;
import cn.iocoder.yudao.module.erp.service.productionbom.ProductionBomService;

@Tag(name = "管理后台 - 生产用料清单")
@RestController
@RequestMapping(OpenApiConstant.OPEN_API_PREFIX + "/erp/production-bom")
@Validated
public class ProductionBomOpenController {

    @Resource
    private ProductionBomService productionBomService;

    @PostMapping("/create")
    @Operation(summary = "创建生产用料清单")
    @PreAuthorize("@ss.hasPermission('erp:production-bom:create')")
    public CommonResult<Integer> createProductionBom(@Valid @RequestBody ProductionBomSaveReqVO createReqVO) {
        return success(productionBomService.createProductionBom(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新生产用料清单")
    @PreAuthorize("@ss.hasPermission('erp:production-bom:update')")
    public CommonResult<Boolean> updateProductionBom(@Valid @RequestBody ProductionBomSaveReqVO updateReqVO) {
        productionBomService.updateProductionBom(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除生产用料清单")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('erp:production-bom:delete')")
    public CommonResult<Boolean> deleteProductionBom(@RequestParam("id") Integer id) {
        productionBomService.deleteProductionBom(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得生产用料清单")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('erp:production-bom:query')")
    public CommonResult<ProductionBomRespVO> getProductionBom(@RequestParam("id") Integer id) {
        ProductionBomDO productionBom = productionBomService.getProductionBom(id);
        return success(BeanUtils.toBean(productionBom, ProductionBomRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得生产用料清单分页")
    @PreAuthorize("@ss.hasPermission('erp:production-bom:query')")
    public CommonResult<PageResult<ProductionBomRespVO>> getProductionBomPage(@Valid ProductionBomPageReqVO pageReqVO) {
        PageResult<ProductionBomDO> pageResult = productionBomService.getProductionBomPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ProductionBomRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出生产用料清单 Excel")
    @PreAuthorize("@ss.hasPermission('erp:production-bom:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportProductionBomExcel(@Valid ProductionBomPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ProductionBomDO> list = productionBomService.getProductionBomPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "生产用料清单.xls", "数据", ProductionBomRespVO.class,
                        BeanUtils.toBean(list, ProductionBomRespVO.class));
    }

}