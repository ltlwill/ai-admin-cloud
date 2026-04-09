package cn.iocoder.yudao.module.erp.controller.admin.produceline;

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

import cn.iocoder.yudao.module.erp.controller.admin.produceline.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.produceline.ProduceLineDO;
import cn.iocoder.yudao.module.erp.service.produceline.ProduceLineService;

@Tag(name = "管理后台 - 产线管理")
@RestController
@RequestMapping("/erp/produce-line")
@Validated
public class ProduceLineController {

    @Resource
    private ProduceLineService produceLineService;

    @PostMapping("/create")
    @Operation(summary = "创建产线管理")
    @PreAuthorize("@ss.hasPermission('erp:produce-line:create')")
    public CommonResult<Long> createProduceLine(@Valid @RequestBody ProduceLineSaveReqVO createReqVO) {
        return success(produceLineService.createProduceLine(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新产线管理")
    @PreAuthorize("@ss.hasPermission('erp:produce-line:update')")
    public CommonResult<Boolean> updateProduceLine(@Valid @RequestBody ProduceLineSaveReqVO updateReqVO) {
        produceLineService.updateProduceLine(updateReqVO);
        return success(true);
    }

    @PutMapping("/update-status")
    @Operation(summary = "更新车间管理状态")
    @PreAuthorize("@ss.hasPermission('erp:shop-floor:update')")
    public CommonResult<Boolean> updateProduceLineStatus(@Valid @RequestParam("id") Long id,@RequestParam("status") Integer status ) {
        produceLineService.updateProduceLineStatus(id,status);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除产线管理")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('erp:produce-line:delete')")
    public CommonResult<Boolean> deleteProduceLine(@RequestParam("id") Long id) {
        produceLineService.deleteProduceLine(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得产线管理")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('erp:produce-line:query')")
    public CommonResult<ProduceLineRespVO> getProduceLine(@RequestParam("id") Long id) {
        ProduceLineDO produceLine = produceLineService.getProduceLine(id);
        return success(BeanUtils.toBean(produceLine, ProduceLineRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得产线管理分页")
    @PreAuthorize("@ss.hasPermission('erp:produce-line:query')")
    public CommonResult<PageResult<ProduceLineRespVO>> getProduceLinePage(@Valid ProduceLinePageReqVO pageReqVO) {
        PageResult<ProduceLineDO> pageResult = produceLineService.getProduceLinePage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ProduceLineRespVO.class));
    }

    @GetMapping(value = {"/list-all-simple", "/simple-list"})
    @Operation(summary = "获取产线精简信息列表", description = "主要用于前端的下拉选项")
    public CommonResult<List<ProduceLineRespVO>> getSimpleProduceLineList(ProduceLineReqVO reqVO) {
        List<ProduceLineDO> list = produceLineService.getProduceLineList(reqVO);
        return success(BeanUtils.toBean(list, ProduceLineRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出产线管理 Excel")
    @PreAuthorize("@ss.hasPermission('erp:produce-line:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportProduceLineExcel(@Valid ProduceLinePageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ProduceLineDO> list = produceLineService.getProduceLinePage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "产线管理.xls", "数据", ProduceLineRespVO.class,
                        BeanUtils.toBean(list, ProduceLineRespVO.class));
    }

    @GetMapping("/get-capacity")
    @Operation(summary = "查询产线产能数据")
    public List<ProduceLineCapacityVO> getProduceLineCapacityList(Long shopFloorId,Long produceLineId,Integer productCircuitQty){
        return produceLineService.getProduceLineCapacityList(shopFloorId, produceLineId, productCircuitQty);
    }

    @GetMapping("/get-minimal-capacity")
    @Operation(summary = "查询产线最小产能数据")
    public ProduceLineCapacityVO getMinimalProduceLineCapacity(Long shopFloorId,Long produceLineId,Integer productCircuitQty){
        return produceLineService.getMinimalProduceLineCapacity(shopFloorId, produceLineId, productCircuitQty);
    }

}