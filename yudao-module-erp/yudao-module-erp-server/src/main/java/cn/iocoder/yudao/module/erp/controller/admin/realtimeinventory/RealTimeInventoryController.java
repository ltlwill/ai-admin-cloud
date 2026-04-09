package cn.iocoder.yudao.module.erp.controller.admin.realtimeinventory;

import cn.iocoder.yudao.framework.common.pojo.OpenApiConstant;
import org.springframework.web.bind.annotation.*;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.security.access.prepost.PreAuthorize;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Operation;

import jakarta.validation.constraints.*;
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

import cn.iocoder.yudao.module.erp.controller.admin.realtimeinventory.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.realtimeinventory.RealTimeInventoryDO;
import cn.iocoder.yudao.module.erp.service.realtimeinventory.RealTimeInventoryService;

@Tag(name = "管理后台 - 即时库存")
@RestController
@RequestMapping(value={OpenApiConstant.OPEN_API_PREFIX + "/erp/real-time-inventory","/erp/real-time-inventory"})
@Validated
public class RealTimeInventoryController {

    @Resource
    private RealTimeInventoryService realTimeInventoryService;

    @PostMapping("/create")
    @Operation(summary = "创建即时库存")
    @PreAuthorize("@ss.hasPermission('erp:real-time-inventory:create')")
    public CommonResult<Integer> createRealTimeInventory(@Valid @RequestBody RealTimeInventorySaveReqVO createReqVO) {
        return success(realTimeInventoryService.createRealTimeInventory(createReqVO));
    }

    @PostMapping("/create-list")
    @Operation(summary = "创建即时库存")
    @PreAuthorize("@ss.hasPermission('erp:real-time-inventory:create')")
    public CommonResult<Boolean> createRealTimeInventoryList(@Valid @RequestBody List<RealTimeInventorySaveReqVO> createReqVOList) {
        realTimeInventoryService.createRealTimeInventoryList(createReqVOList);
        return success(true);
    }

    @PutMapping("/update")
    @Operation(summary = "更新即时库存")
    @PreAuthorize("@ss.hasPermission('erp:real-time-inventory:update')")
    public CommonResult<Boolean> updateRealTimeInventory(@Valid @RequestBody RealTimeInventorySaveReqVO updateReqVO) {
        realTimeInventoryService.updateRealTimeInventory(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除即时库存")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('erp:real-time-inventory:delete')")
    public CommonResult<Boolean> deleteRealTimeInventory(@RequestParam("id") Integer id) {
        realTimeInventoryService.deleteRealTimeInventory(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得即时库存")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('erp:real-time-inventory:query')")
    public CommonResult<RealTimeInventoryRespVO> getRealTimeInventory(@RequestParam("id") Integer id) {
        RealTimeInventoryDO realTimeInventory = realTimeInventoryService.getRealTimeInventory(id);
        return success(BeanUtils.toBean(realTimeInventory, RealTimeInventoryRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得即时库存分页")
    @PreAuthorize("@ss.hasPermission('erp:real-time-inventory:query')")
    public CommonResult<PageResult<RealTimeInventoryRespVO>> getRealTimeInventoryPage(@Valid RealTimeInventoryPageReqVO pageReqVO) {
        PageResult<RealTimeInventoryDO> pageResult = realTimeInventoryService.getRealTimeInventoryPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, RealTimeInventoryRespVO.class));
    }

    @GetMapping("/get-warehouse-list")
    @Operation(summary = "获得即时库存分页")
    @PreAuthorize("@ss.hasPermission('erp:real-time-inventory:query')")
    public CommonResult<List<String>> getWarehouseNameList() {
        List<String> nameList = realTimeInventoryService.getWarehouseNameList();
        return success(nameList);
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出即时库存 Excel")
    @PreAuthorize("@ss.hasPermission('erp:real-time-inventory:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportRealTimeInventoryExcel(@Valid RealTimeInventoryPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<RealTimeInventoryDO> list = realTimeInventoryService.getRealTimeInventoryPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "即时库存.xls", "数据", RealTimeInventoryRespVO.class,
                        BeanUtils.toBean(list, RealTimeInventoryRespVO.class));
    }

}