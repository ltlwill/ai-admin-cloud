/**
 * @author TianLong Liu
 * @date 2025-11-17 16:47:30
 * @description
 */

package cn.iocoder.yudao.module.erp.controller.admin.jindie;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.erp.controller.admin.jindie.vo.MaterialLibraryRespVO;
import cn.iocoder.yudao.module.erp.controller.admin.jindie.vo.RealTimeStockRespVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.jindie.MaterialLibraryDO;
import cn.iocoder.yudao.module.erp.dal.dataobject.jindie.RealTimeStockDO;
import cn.iocoder.yudao.module.erp.service.jindie.MaterialLibraryService;
import cn.iocoder.yudao.module.erp.service.jindie.RealTimeStockService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author TianLong Liu
 * @date 2025-11-17 16:47:30
 */

@Tag(name = "管理后台 - 物料库")
@RestController
@RequestMapping("/erp/material-library")
@Validated
public class MaterialLibraryController {

    @Resource
    private MaterialLibraryService materialLibraryService;

    @GetMapping("/query")
    @Operation(summary = "查询芯片数")
    public CommonResult<MaterialLibraryRespVO> getByMaterialCode(@RequestParam("materialCode") String materialCode) {
        MaterialLibraryDO mlDo = materialLibraryService.getOneByMaterialCode(materialCode);
        return CommonResult.success(BeanUtils.toBean(mlDo, MaterialLibraryRespVO.class));
    }

    @PostMapping("/query-batch")
    @Operation(summary = "批量查询芯片数")
    public CommonResult<List<MaterialLibraryRespVO>> selectListByMaterialCodes(@RequestBody List<String> materialCodes) {
        List<MaterialLibraryDO> list = materialLibraryService.getListByMaterialCodes(materialCodes);
        return CommonResult.success(BeanUtils.toBean(list, MaterialLibraryRespVO.class));
    }
}
