package cn.iocoder.yudao.module.erp.controller.admin.saleopportunity;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.OpenApiConstant;
import cn.iocoder.yudao.module.erp.controller.admin.saleopportunity.dto.SaleOpportunityDTO;
import cn.iocoder.yudao.module.erp.service.saleopportunity.SaleOpportunityService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - 销售机会")
@RestController
@RequestMapping(OpenApiConstant.OPEN_API_PREFIX + "/erp/sale-opportunity")
@Validated
public class SaleOpportunityOpenController {

    @Resource
    private SaleOpportunityService saleOpportunityService;

    @PostMapping("/sync")
    @Operation(summary = "同步销售机会信息")
    public CommonResult<Boolean> sync(@Valid @RequestBody List<SaleOpportunityDTO> dtoList) {
        saleOpportunityService.sync(dtoList);
        return success(true);
    }

    @PostMapping("/delete")
    @Operation(summary = "删除销售机会信息")
    @Parameter(name = "codeList", description = "项目编号", required = true)
    public CommonResult<Boolean> deleteSaleOpportunity(@RequestBody List<String> codeList) {
        saleOpportunityService.deleteSaleOpportunity(codeList);
        return success(true);
    }

}