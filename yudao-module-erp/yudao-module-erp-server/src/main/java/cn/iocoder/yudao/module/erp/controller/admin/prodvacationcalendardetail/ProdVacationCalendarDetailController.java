package cn.iocoder.yudao.module.erp.controller.admin.prodvacationcalendardetail;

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

import cn.iocoder.yudao.module.erp.controller.admin.prodvacationcalendardetail.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.prodvacationcalendardetail.ProdVacationCalendarDetailDO;
import cn.iocoder.yudao.module.erp.service.prodvacationcalendardetail.ProdVacationCalendarDetailService;

@Tag(name = "管理后台 - 生产休假日历明细")
@RestController
@RequestMapping("/erp/prod-vacation-calendar-detail")
@Validated
public class ProdVacationCalendarDetailController {

    @Resource
    private ProdVacationCalendarDetailService prodVacationCalendarDetailService;

    @PostMapping("/create")
    @Operation(summary = "创建生产休假日历明细")
    @PreAuthorize("@ss.hasPermission('erp:prod-vacation-calendar-detail:create')")
    public CommonResult<Long> createProdVacationCalendarDetail(@Valid @RequestBody ProdVacationCalendarDetailSaveReqVO createReqVO) {
        return success(prodVacationCalendarDetailService.createProdVacationCalendarDetail(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新生产休假日历明细")
    @PreAuthorize("@ss.hasPermission('erp:prod-vacation-calendar-detail:update')")
    public CommonResult<Boolean> updateProdVacationCalendarDetail(@Valid @RequestBody ProdVacationCalendarDetailSaveReqVO updateReqVO) {
        prodVacationCalendarDetailService.updateProdVacationCalendarDetail(updateReqVO);
        return success(true);
    }

    @PutMapping("/create-or-update")
    @Operation(summary = "更新生产休假日历明细")
    @PreAuthorize("@ss.hasPermission('erp:prod-vacation-calendar-detail:update')")
    public CommonResult<Boolean> createOrUpdateProdVacationCalendarDetail(@Valid @RequestBody ProdVacationCalendarDetailSaveReqVO updateReqVO) {
        prodVacationCalendarDetailService.createOrUpdateProdVacationCalendarDetail(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除生产休假日历明细")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('erp:prod-vacation-calendar-detail:delete')")
    public CommonResult<Boolean> deleteProdVacationCalendarDetail(@RequestParam("id") Long id) {
        prodVacationCalendarDetailService.deleteProdVacationCalendarDetail(id);
        return success(true);
    }

    @DeleteMapping("/delete-by-params")
    @Operation(summary = "批按条件删除生产休假日历明细")
    @PreAuthorize("@ss.hasPermission('erp:prod-vacation-calendar-detail:delete')")
    public CommonResult<Boolean> deleteProVacationCalendarDetail(ProdVacationCalendarDetailSaveReqVO reqVO) {
        prodVacationCalendarDetailService.deleteProVacationCalendarDetail(reqVO);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得生产休假日历明细")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('erp:prod-vacation-calendar-detail:query')")
    public CommonResult<ProdVacationCalendarDetailRespVO> getProdVacationCalendarDetail(@RequestParam("id") Long id) {
        ProdVacationCalendarDetailDO prodVacationCalendarDetail = prodVacationCalendarDetailService.getProdVacationCalendarDetail(id);
        return success(BeanUtils.toBean(prodVacationCalendarDetail, ProdVacationCalendarDetailRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得生产休假日历明细分页")
    @PreAuthorize("@ss.hasPermission('erp:prod-vacation-calendar-detail:query')")
    public CommonResult<PageResult<ProdVacationCalendarDetailRespVO>> getProdVacationCalendarDetailPage(@Valid ProdVacationCalendarDetailPageReqVO pageReqVO) {
        PageResult<ProdVacationCalendarDetailDO> pageResult = prodVacationCalendarDetailService.getProdVacationCalendarDetailPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ProdVacationCalendarDetailRespVO.class));
    }

    @GetMapping("/simple-list")
    @Operation(summary = "获得生产休假日历明细")
    @PreAuthorize("@ss.hasPermission('erp:prod-vacation-calendar-detail:query')")
    public CommonResult<List<ProdVacationCalendarDetailRespVO>> getSimpleProdVacationCalendarDetailPage(@Valid ProdVacationCalendarDetailPageReqVO pageReqVO) {
        List<ProdVacationCalendarDetailDO> doList = prodVacationCalendarDetailService.getSimpleProdVacationCalendarDetailPage(pageReqVO);
        return success(BeanUtils.toBean(doList, ProdVacationCalendarDetailRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出生产休假日历明细 Excel")
    @PreAuthorize("@ss.hasPermission('erp:prod-vacation-calendar-detail:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportProdVacationCalendarDetailExcel(@Valid ProdVacationCalendarDetailPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ProdVacationCalendarDetailDO> list = prodVacationCalendarDetailService.getProdVacationCalendarDetailPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "生产休假日历明细.xls", "数据", ProdVacationCalendarDetailRespVO.class,
                        BeanUtils.toBean(list, ProdVacationCalendarDetailRespVO.class));
    }

}