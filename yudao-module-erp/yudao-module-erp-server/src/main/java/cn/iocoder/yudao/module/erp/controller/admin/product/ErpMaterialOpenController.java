/**
 * @author TianLong Liu
 * @date 2025-08-06 13:48:50
 * @description
 */

package cn.iocoder.yudao.module.erp.controller.admin.product;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.OpenApiConstant;
import cn.iocoder.yudao.module.erp.controller.admin.product.dto.ErpMaterialDTO;
import cn.iocoder.yudao.module.erp.service.product.ErpMaterialService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

/**
 * @author TianLong Liu
 * @date 2025-08-06 13:48:50
 */

@Tag(name = "管理后台 - ERP 基础物料开放接口")
@RestController
@RequestMapping(OpenApiConstant.OPEN_API_PREFIX + "/erp/material")
@Validated
public class ErpMaterialOpenController {

    @Resource
    private ErpMaterialService erpMaterialService;

    @PostMapping("/create")
    @Operation(summary = "创建ERP 基础物料")
    public CommonResult<Boolean> createMaterials(@Valid @RequestBody List<ErpMaterialDTO> list) {
//        erpMaterialService.createMaterials(list);
        erpMaterialService.createOrUpdateMaterials(list);
        return success(true);
    }

    @PostMapping("/update")
    @Operation(summary = "更新ERP 基础物料")
    public CommonResult<Boolean> updateMaterials(@Valid @RequestBody List<ErpMaterialDTO> list) {
//        erpMaterialService.updateMaterials(list);
        erpMaterialService.createOrUpdateMaterials(list);
        return success(true);
    }

    @PostMapping("/delete")
    @Operation(summary = "删除ERP 基础物料")
    @Parameter(name = "codeList", description = "编号", required = true)
    public CommonResult<Boolean> deleteMaterials(@RequestBody List<String> codeList) {
        erpMaterialService.deleteMaterials(codeList);
        return success(true);
    }

    @PostMapping("/disable")
    @Operation(summary = "禁用ERP 基础物料")
    @Parameter(name = "codeList", description = "编号", required = true)
    public CommonResult<Boolean> disableMaterials(@RequestBody List<String> codeList) {
        erpMaterialService.disableMaterials(codeList);
        return success(true);
    }
}
