package cn.iocoder.yudao.module.erp.controller.admin.producelineprocedure;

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

import cn.iocoder.yudao.module.erp.controller.admin.producelineprocedure.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.producelineprocedure.ProduceLineProcedureDO;
import cn.iocoder.yudao.module.erp.service.producelineprocedure.ProduceLineProcedureService;

@Tag(name = "管理后台 - 产线工序关系")
@RestController
@RequestMapping("/erp/produce-line-procedure")
@Validated
public class ProduceLineProcedureController {

    @Resource
    private ProduceLineProcedureService produceLineProcedureService;

    @PostMapping("/create")
    @Operation(summary = "创建产线工序关系")
    @PreAuthorize("@ss.hasPermission('erp:produce-line-procedure:create')")
    public CommonResult<Long> createProduceLineProcedure(@Valid @RequestBody ProduceLineProcedureSaveReqVO createReqVO) {
        return success(produceLineProcedureService.createProduceLineProcedure(createReqVO));
    }

    @PostMapping("/create-list")
    @Operation(summary = "批量创建产线工序关系")
    @PreAuthorize("@ss.hasPermission('erp:produce-line-procedure:create')")
    public CommonResult<Integer> createProduceLineProcedure(@Valid @RequestBody ProduceLineProcedureBatchSaveReqVO reqVO) {
        return success(produceLineProcedureService.createProduceLineProcedureList(reqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新产线工序关系")
    @PreAuthorize("@ss.hasPermission('erp:produce-line-procedure:update')")
    public CommonResult<Boolean> updateProduceLineProcedure(@Valid @RequestBody ProduceLineProcedureSaveReqVO updateReqVO) {
        produceLineProcedureService.updateProduceLineProcedure(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除产线工序关系")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('erp:produce-line-procedure:delete')")
    public CommonResult<Boolean> deleteProduceLineProcedure(@RequestParam("id") Long id) {
        produceLineProcedureService.deleteProduceLineProcedure(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得产线工序关系")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('erp:produce-line-procedure:query')")
    public CommonResult<ProduceLineProcedureRespVO> getProduceLineProcedure(@RequestParam("id") Long id) {
        ProduceLineProcedureDO produceLineProcedure = produceLineProcedureService.getProduceLineProcedure(id);
        return success(BeanUtils.toBean(produceLineProcedure, ProduceLineProcedureRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得产线工序关系分页")
    @PreAuthorize("@ss.hasPermission('erp:produce-line-procedure:query')")
    public CommonResult<PageResult<ProduceLineProcedureRespVO>> getProduceLineProcedurePage(@Valid ProduceLineProcedurePageReqVO pageReqVO) {
        PageResult<ProduceLineProcedureDO> pageResult = produceLineProcedureService.getProduceLineProcedurePage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ProduceLineProcedureRespVO.class));
    }

    @GetMapping(value = {"/list-all-simple", "/simple-list"})
    @Operation(summary = "获取精简信息列表", description = "主要用于前端的下拉选项")
    public CommonResult<List<ProduceLineProcedureRespVO>> getProduceLineProcedureList(@Valid ProduceLineProcedureReqVO reqVO) {
        List<ProduceLineProcedureDO> list = produceLineProcedureService.getProduceLineProcedureList(reqVO);
        return success(BeanUtils.toBean(list, ProduceLineProcedureRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出产线工序关系 Excel")
    @PreAuthorize("@ss.hasPermission('erp:produce-line-procedure:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportProduceLineProcedureExcel(@Valid ProduceLineProcedurePageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ProduceLineProcedureDO> list = produceLineProcedureService.getProduceLineProcedurePage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "产线工序关系.xls", "数据", ProduceLineProcedureRespVO.class,
                        BeanUtils.toBean(list, ProduceLineProcedureRespVO.class));
    }

}