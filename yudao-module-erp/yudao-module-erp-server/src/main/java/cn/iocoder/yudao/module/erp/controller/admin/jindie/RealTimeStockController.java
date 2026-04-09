/**
 * @author TianLong Liu
 * @date 2025-11-17 16:47:30
 * @description
 */

package cn.iocoder.yudao.module.erp.controller.admin.jindie;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.erp.controller.admin.jindie.vo.RealTimeStockRespVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.jindie.RealTimeStockDO;
import cn.iocoder.yudao.module.erp.service.jindie.RealTimeStockService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import org.springframework.security.access.prepost.PreAuthorize;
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

@Tag(name = "管理后台 - 即时库存")
@RestController
@RequestMapping("/erp/real-time-stock")
@Validated
public class RealTimeStockController {

    @Resource
    private RealTimeStockService realTimeStockService;

    @PostMapping("/query")
    @Operation(summary = "查询即时库存")
    public CommonResult<List<RealTimeStockRespVO>> selectListByMaterialCodes(@RequestBody List<String> materialCodes) {
        List<RealTimeStockDO> realTimeStockDOList = realTimeStockService.selectListByMaterialCodes(materialCodes);
        return CommonResult.success(BeanUtils.toBean(realTimeStockDOList, RealTimeStockRespVO.class));
    }
}
