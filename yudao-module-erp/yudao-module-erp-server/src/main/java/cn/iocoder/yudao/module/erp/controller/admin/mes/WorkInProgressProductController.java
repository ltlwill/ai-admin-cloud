package cn.iocoder.yudao.module.erp.controller.admin.mes;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.erp.controller.admin.mes.vo.WipSummaryPageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.mes.vo.WipSummaryRespVO;
import cn.iocoder.yudao.module.erp.controller.admin.mes.vo.WorkInProgressProductPageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.mes.vo.WorkInProgressProductRespVO;
import cn.iocoder.yudao.module.erp.controller.admin.sale.vo.order.ErpSaleOrderPageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.sale.vo.order.ErpSaleOrderRespVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.mes.WorkInProgressProductDO;
import cn.iocoder.yudao.module.erp.dal.dataobject.mes.WorkInProgressProductViewDO;
import cn.iocoder.yudao.module.erp.dal.dataobject.sale.ErpSaleOrderDO;
import cn.iocoder.yudao.module.erp.service.mes.WorkInProgressProductService;
import cn.iocoder.yudao.module.erp.service.mes.WorkInProgressProductViewServiceImpl;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.util.List;

import static cn.iocoder.yudao.framework.apilog.core.enums.OperateTypeEnum.EXPORT;

@Tag(name = "管理后台 -MES在制品信息")
@RestController
@RequestMapping("/erp/work-in-progress-product")
@Validated
public class WorkInProgressProductController {

    @Resource
    private WorkInProgressProductService workInProgressProductService;
    @Resource
    private WorkInProgressProductViewServiceImpl workInProgressProductViewService;

    @RequestMapping("/page")
    @Operation(summary = "获取在制品信息分页")
//    @PreAuthorize("@ss.hasPermission('erp:wip:export')")
    public CommonResult<PageResult<WorkInProgressProductRespVO>> getWorkInProgressProductPage(@Valid WorkInProgressProductPageReqVO pageReqVO){
        PageResult<WorkInProgressProductDO> pageResult = workInProgressProductService.getWorkInProgressProductPage(pageReqVO);
        return CommonResult.success(BeanUtils.toBean(pageResult, WorkInProgressProductRespVO.class));
    }

    @GetMapping("/summaryWip")
    @Operation(summary = "获取在制品wip信息汇总")
    @PreAuthorize("@ss.hasPermission('erp:wip:query')")
    public CommonResult<List<WipSummaryRespVO>> summaryWip(@Valid WipSummaryPageReqVO pageReqVO){
        List<WipSummaryRespVO> list = workInProgressProductService.summaryWip(pageReqVO);
        return CommonResult.success(list);
    }

    @GetMapping("/editChipChannels")
    @Operation(summary = "获取在制品wip信息汇总")
    @PreAuthorize("@ss.hasPermission('erp:wip:query')")
    public CommonResult<Boolean> editChipChannels(@Valid WipSummaryPageReqVO pageReqVO){
        workInProgressProductService.editChipChannels(pageReqVO);
        return CommonResult.success(true);
    }

    @RequestMapping("/page-view")
    @Operation(summary = "获取在制品信息分页")
//    @PreAuthorize("@ss.hasPermission('erp:work-in-progress-product:query')")
    public CommonResult<PageResult<WorkInProgressProductRespVO>> getWorkInProgressProductPageFromView(@Valid WorkInProgressProductPageReqVO pageReqVO){
        PageResult<WorkInProgressProductViewDO> pageResult = workInProgressProductViewService.getWorkInProgressProductPageFromView(pageReqVO);
        return CommonResult.success(BeanUtils.toBean(pageResult, WorkInProgressProductRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出在制品 Excel")
    @PreAuthorize("@ss.hasPermission('erp:wip:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportWipExcel(@Valid WipSummaryPageReqVO pageReqVO,
                                     HttpServletResponse response) throws IOException {
        List<WipSummaryRespVO> list = workInProgressProductService.summaryWip(pageReqVO);
        // 导出 Excel
        ExcelUtils.write(response, "在制品.xls", "数据", WipSummaryRespVO.class,
                list);
    }

}
