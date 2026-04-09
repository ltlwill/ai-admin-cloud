package cn.iocoder.yudao.module.erp.controller.admin.shopfloor;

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

import cn.iocoder.yudao.module.erp.controller.admin.shopfloor.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.shopfloor.ShopFloorDO;
import cn.iocoder.yudao.module.erp.service.shopfloor.ShopFloorService;

@Tag(name = "管理后台 - 车间管理")
@RestController
@RequestMapping("/erp/shop-floor")
@Validated
public class ShopFloorController {

    @Resource
    private ShopFloorService shopFloorService;

    @PostMapping("/create")
    @Operation(summary = "创建车间管理")
    @PreAuthorize("@ss.hasPermission('erp:shop-floor:create')")
    public CommonResult<Long> createShopFloor(@Valid @RequestBody ShopFloorSaveReqVO createReqVO) {
        return success(shopFloorService.createShopFloor(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新车间管理")
    @PreAuthorize("@ss.hasPermission('erp:shop-floor:update')")
    public CommonResult<Boolean> updateShopFloor(@Valid @RequestBody ShopFloorSaveReqVO updateReqVO) {
        shopFloorService.updateShopFloor(updateReqVO);
        return success(true);
    }

    @PutMapping("/update-status")
    @Operation(summary = "更新车间管理状态")
    @PreAuthorize("@ss.hasPermission('erp:shop-floor:update')")
    public CommonResult<Boolean> updateShopFloorStatus(@Valid @RequestParam("id") Long id,@RequestParam("status") Integer status ) {
        shopFloorService.updateShopFloorStatus(id,status);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除车间管理")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('erp:shop-floor:delete')")
    public CommonResult<Boolean> deleteShopFloor(@RequestParam("id") Long id) {
        shopFloorService.deleteShopFloor(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得车间管理")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('erp:shop-floor:query')")
    public CommonResult<ShopFloorRespVO> getShopFloor(@RequestParam("id") Long id) {
        ShopFloorDO shopFloor = shopFloorService.getShopFloor(id);
        return success(BeanUtils.toBean(shopFloor, ShopFloorRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得车间管理分页")
    @PreAuthorize("@ss.hasPermission('erp:shop-floor:query')")
    public CommonResult<PageResult<ShopFloorRespVO>> getShopFloorPage(@Valid ShopFloorPageReqVO pageReqVO) {
        PageResult<ShopFloorDO> pageResult = shopFloorService.getShopFloorPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ShopFloorRespVO.class));
    }

    @GetMapping(value = {"/list-all-simple", "/simple-list"})
    @Operation(summary = "获取车间精简信息列表", description = "主要用于前端的下拉选项")
    public CommonResult<List<ShopFloorRespVO>> getSimpleShopFloorList(ShopFloorReqVO reqVO) {
        List<ShopFloorDO> list = shopFloorService.getShopFloorList(reqVO);
        return success(BeanUtils.toBean(list, ShopFloorRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出车间管理 Excel")
    @PreAuthorize("@ss.hasPermission('erp:shop-floor:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportShopFloorExcel(@Valid ShopFloorPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ShopFloorDO> list = shopFloorService.getShopFloorPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "车间管理.xls", "数据", ShopFloorRespVO.class,
                        BeanUtils.toBean(list, ShopFloorRespVO.class));
    }

}