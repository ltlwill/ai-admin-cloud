/**
 * @author TianLong Liu
 * @date 2026-01-08 16:05:08
 * @description
 */

package cn.iocoder.yudao.module.erp.controller.admin.rmaapplyreturn;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.OpenApiConstant;
import cn.iocoder.yudao.module.erp.controller.admin.rmaapplyreturn.dto.RmaApplyReturnDTO;
import cn.iocoder.yudao.module.erp.service.rmaapplyreturn.RmaApplyReturnService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

/**
 * @author TianLong Liu
 * @date 2026-01-08 16:05:08
 */
@Tag(name = "管理后台 - RMA客退申请开放API")
@RestController
@RequestMapping(OpenApiConstant.OPEN_API_PREFIX + "/erp/rma-apply-return")
@Validated
public class RmaApplyReturnOpenController {

    @Resource
    private RmaApplyReturnService rmaApplyReturnService;

    @PostMapping("/sync")
    @Operation(summary = "同步RMA客退申请")
    public CommonResult<Boolean> sync(@Valid @RequestBody RmaApplyReturnDTO dto) {
        rmaApplyReturnService.sync(dto);
        return success(true);
    }

    @PostMapping("/delete/{code}")
    @Operation(summary = "删除RMA客退申请")
    public CommonResult<Boolean> deleteByCrmCode(@PathVariable("code") String code) {
        rmaApplyReturnService.deleteByCrmCode(code);
        return success(true);
    }
}
