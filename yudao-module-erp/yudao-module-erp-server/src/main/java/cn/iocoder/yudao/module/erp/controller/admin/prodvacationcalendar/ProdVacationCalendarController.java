package cn.iocoder.yudao.module.erp.controller.admin.prodvacationcalendar;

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

import cn.iocoder.yudao.module.erp.controller.admin.prodvacationcalendar.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.prodvacationcalendar.ProdVacationCalendarDO;
import cn.iocoder.yudao.module.erp.service.prodvacationcalendar.ProdVacationCalendarService;

@Tag(name = "管理后台 - 生产休假日历")
@RestController
@RequestMapping("/erp/prod-vacation-calendar")
@Validated
public class ProdVacationCalendarController {

    @Resource
    private ProdVacationCalendarService prodVacationCalendarService;

    @PostMapping("/create")
    @Operation(summary = "创建生产休假日历")
    @PreAuthorize("@ss.hasPermission('erp:prod-vacation-calendar:create')")
    public CommonResult<Long> createProdVacationCalendar(@Valid @RequestBody ProdVacationCalendarSaveReqVO createReqVO) {
        return success(prodVacationCalendarService.createProdVacationCalendar(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新生产休假日历")
    @PreAuthorize("@ss.hasPermission('erp:prod-vacation-calendar:update')")
    public CommonResult<Boolean> updateProdVacationCalendar(@Valid @RequestBody ProdVacationCalendarSaveReqVO updateReqVO) {
        prodVacationCalendarService.updateProdVacationCalendar(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除生产休假日历")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('erp:prod-vacation-calendar:delete')")
    public CommonResult<Boolean> deleteProdVacationCalendar(@RequestParam("id") Long id) {
        prodVacationCalendarService.deleteProdVacationCalendar(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得生产休假日历")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('erp:prod-vacation-calendar:query')")
    public CommonResult<ProdVacationCalendarRespVO> getProdVacationCalendar(@RequestParam("id") Long id) {
        ProdVacationCalendarDO prodVacationCalendar = prodVacationCalendarService.getProdVacationCalendar(id);
        return success(BeanUtils.toBean(prodVacationCalendar, ProdVacationCalendarRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得生产休假日历分页")
    @PreAuthorize("@ss.hasPermission('erp:prod-vacation-calendar:query')")
    public CommonResult<PageResult<ProdVacationCalendarRespVO>> getProdVacationCalendarPage(@Valid ProdVacationCalendarPageReqVO pageReqVO) {
        PageResult<ProdVacationCalendarDO> pageResult = prodVacationCalendarService.getProdVacationCalendarPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ProdVacationCalendarRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出生产休假日历 Excel")
    @PreAuthorize("@ss.hasPermission('erp:prod-vacation-calendar:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportProdVacationCalendarExcel(@Valid ProdVacationCalendarPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ProdVacationCalendarDO> list = prodVacationCalendarService.getProdVacationCalendarPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "生产休假日历.xls", "数据", ProdVacationCalendarRespVO.class,
                        BeanUtils.toBean(list, ProdVacationCalendarRespVO.class));
    }

}