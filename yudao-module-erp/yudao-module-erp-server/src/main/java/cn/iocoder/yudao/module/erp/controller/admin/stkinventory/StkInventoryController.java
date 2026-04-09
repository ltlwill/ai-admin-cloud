package cn.iocoder.yudao.module.erp.controller.admin.stkinventory;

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

import cn.iocoder.yudao.module.erp.controller.admin.stkinventory.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.stkinventory.StkInventoryDO;
import cn.iocoder.yudao.module.erp.service.stkinventory.StkInventoryService;

@Tag(name = "管理后台 - 即时库存")
@RestController
@RequestMapping("/erp/stk-inventory")
@Validated
public class StkInventoryController {

    @Resource
    private StkInventoryService stkInventoryService;

    @PostMapping("/create")
    @Operation(summary = "创建即时库存")
    @PreAuthorize("@ss.hasPermission('erp:stk-inventory:create')")
    public CommonResult<String> createStkInventory(@Valid @RequestBody StkInventorySaveReqVO createReqVO) {
        return success(stkInventoryService.createStkInventory(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新即时库存")
    @PreAuthorize("@ss.hasPermission('erp:stk-inventory:update')")
    public CommonResult<Boolean> updateStkInventory(@Valid @RequestBody StkInventorySaveReqVO updateReqVO) {
        stkInventoryService.updateStkInventory(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除即时库存")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('erp:stk-inventory:delete')")
    public CommonResult<Boolean> deleteStkInventory(@RequestParam("id") String id) {
        stkInventoryService.deleteStkInventory(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得即时库存")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('erp:stk-inventory:query')")
    public CommonResult<StkInventoryRespVO> getStkInventory(@RequestParam("id") String id) {
        StkInventoryDO stkInventory = stkInventoryService.getStkInventory(id);
        return success(BeanUtils.toBean(stkInventory, StkInventoryRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得即时库存分页")
    @PreAuthorize("@ss.hasPermission('erp:stk-inventory:query')")
    public CommonResult<PageResult<StkInventoryRespVO>> getStkInventoryPage(@Valid StkInventoryPageReqVO pageReqVO) {
//        PageResult<StkInventoryDO> pageResult = stkInventoryService.getStkInventoryPage(pageReqVO);
        PageResult<StkInventoryRespVO> pageResult = stkInventoryService.qyStkInventoryListPage(pageReqVO);
        return success(pageResult);
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出即时库存 Excel")
    @PreAuthorize("@ss.hasPermission('erp:stk-inventory:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportStkInventoryExcel(@Valid StkInventoryPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<StkInventoryDO> list = stkInventoryService.getStkInventoryPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "即时库存.xls", "数据", StkInventoryRespVO.class,
                        BeanUtils.toBean(list, StkInventoryRespVO.class));
    }

}