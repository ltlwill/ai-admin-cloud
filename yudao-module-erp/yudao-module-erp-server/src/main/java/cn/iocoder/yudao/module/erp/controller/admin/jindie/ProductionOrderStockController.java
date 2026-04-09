/**
 * @author TianLong Liu
 * @date 2025-11-17 16:47:30
 * @description
 */

package cn.iocoder.yudao.module.erp.controller.admin.jindie;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.erp.controller.admin.jindie.vo.ProductionOrderStockRespVO;
import cn.iocoder.yudao.module.erp.controller.admin.jindie.vo.RealTimeStockRespVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.jindie.ProductionOrderStockDO;
import cn.iocoder.yudao.module.erp.service.jindie.ProductionOrderStockService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * @author TianLong Liu
 * @date 2025-11-17 16:47:30
 */

@Tag(name = "管理后台 - 未入库数量")
@RestController
@RequestMapping("/erp/production-order-stock")
@Validated
public class ProductionOrderStockController {

    @Resource
    private ProductionOrderStockService productionOrderStockService;

    @PostMapping("/query")
    @Operation(summary = "查询未入库数量")
    public CommonResult<List<ProductionOrderStockRespVO>> selectListByMaterialCodes(@RequestBody List<String> materialCodes) {
        List<ProductionOrderStockDO> realTimeStockDOList = productionOrderStockService.selectListByMaterialCodes(null, materialCodes);
        return CommonResult.success(BeanUtils.toBean(realTimeStockDOList, ProductionOrderStockRespVO.class));
    }
}
