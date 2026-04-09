package cn.iocoder.yudao.module.erp.controller.admin.producecapacitydetail;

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

import java.math.BigDecimal;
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

import cn.iocoder.yudao.module.erp.controller.admin.producecapacitydetail.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.producecapacitydetail.ProduceCapacityDetailDO;
import cn.iocoder.yudao.module.erp.service.producecapacitydetail.ProduceCapacityDetailService;

@Tag(name = "管理后台 - 生产产能明细")
@RestController
@RequestMapping("/erp/produce-capacity-detail")
@Validated
public class ProduceCapacityDetailController {

    @Resource
    private ProduceCapacityDetailService produceCapacityDetailService;

    @PostMapping("/create")
    @Operation(summary = "创建生产产能明细")
    @PreAuthorize("@ss.hasPermission('erp:produce-capacity-detail:create')")
    public CommonResult<Long> createProduceCapacityDetail(@Valid @RequestBody ProduceCapacityDetailSaveReqVO createReqVO) {
        return success(produceCapacityDetailService.createProduceCapacityDetail(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新生产产能明细")
    @PreAuthorize("@ss.hasPermission('erp:produce-capacity-detail:update')")
    public CommonResult<Boolean> updateProduceCapacityDetail(@Valid @RequestBody ProduceCapacityDetailSaveReqVO updateReqVO) {
        produceCapacityDetailService.updateProduceCapacityDetail(updateReqVO);
        return success(true);
    }

    @PutMapping("/update-capacity")
    @Operation(summary = "修改产能")
    @PreAuthorize("@ss.hasPermission('erp:produce-capacity-detail:update')")
    public CommonResult<ProduceCapacityDetailRespVO> updateProduceCapacity(@Valid Long workShopId,Long produceLineId, String fullDate, BigDecimal produceCapacity) {
        ProduceCapacityDetailDO detailDO = produceCapacityDetailService.updateProduceCapacity(workShopId,produceLineId,fullDate,produceCapacity);
        return success(BeanUtils.toBean(detailDO, ProduceCapacityDetailRespVO.class));
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除生产产能明细")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('erp:produce-capacity-detail:delete')")
    public CommonResult<Boolean> deleteProduceCapacityDetail(@RequestParam("id") Long id) {
        produceCapacityDetailService.deleteProduceCapacityDetail(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得生产产能明细")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('erp:produce-capacity-detail:query')")
    public CommonResult<ProduceCapacityDetailRespVO> getProduceCapacityDetail(@RequestParam("id") Long id) {
        ProduceCapacityDetailDO produceCapacityDetail = produceCapacityDetailService.getProduceCapacityDetail(id);
        return success(BeanUtils.toBean(produceCapacityDetail, ProduceCapacityDetailRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得生产产能明细分页")
    @PreAuthorize("@ss.hasPermission('erp:produce-capacity-detail:query')")
    public CommonResult<PageResult<ProduceCapacityDetailRespVO>> getProduceCapacityDetailPage(@Valid ProduceCapacityDetailPageReqVO pageReqVO) {
        PageResult<ProduceCapacityDetailDO> pageResult = produceCapacityDetailService.getProduceCapacityDetailPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ProduceCapacityDetailRespVO.class));
    }
    @GetMapping("/simple-list")
    @Operation(summary = "获得生产产能明细数据（不分页）")
    @PreAuthorize("@ss.hasPermission('erp:produce-capacity-detail:query')")
    public CommonResult<List<ProduceCapacityDetailRespVO>> getProduceCapacityDetailSimpleList(@Valid ProduceCapacityDetailPageReqVO pageReqVO) {
        List<ProduceCapacityDetailDO> list = produceCapacityDetailService.getProduceCapacityDetailSimpleList(pageReqVO);
        return success(BeanUtils.toBean(list, ProduceCapacityDetailRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出生产产能明细 Excel")
    @PreAuthorize("@ss.hasPermission('erp:produce-capacity-detail:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportProduceCapacityDetailExcel(@Valid ProduceCapacityDetailPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ProduceCapacityDetailDO> list = produceCapacityDetailService.getProduceCapacityDetailPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "生产产能明细.xls", "数据", ProduceCapacityDetailRespVO.class,
                        BeanUtils.toBean(list, ProduceCapacityDetailRespVO.class));
    }

}