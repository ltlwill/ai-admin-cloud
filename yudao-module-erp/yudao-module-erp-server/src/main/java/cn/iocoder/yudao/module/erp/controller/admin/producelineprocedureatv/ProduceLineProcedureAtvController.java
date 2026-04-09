package cn.iocoder.yudao.module.erp.controller.admin.producelineprocedureatv;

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

import cn.iocoder.yudao.module.erp.controller.admin.producelineprocedureatv.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.producelineprocedureatv.ProduceLineProcedureAtvDO;
import cn.iocoder.yudao.module.erp.service.producelineprocedureatv.ProduceLineProcedureAtvService;

@Tag(name = "管理后台 - 产线工序ATV工序明细")
@RestController
@RequestMapping("/erp/produce-line-procedure-atv")
@Validated
public class ProduceLineProcedureAtvController {

    @Resource
    private ProduceLineProcedureAtvService produceLineProcedureAtvService;

    @PostMapping("/create")
    @Operation(summary = "创建产线工序ATV工序明细")
    @PreAuthorize("@ss.hasPermission('erp:produce-line-procedure-atv:create')")
    public CommonResult<Long> createProduceLineProcedureAtv(@Valid @RequestBody ProduceLineProcedureAtvSaveReqVO createReqVO) {
        return success(produceLineProcedureAtvService.createProduceLineProcedureAtv(createReqVO));
    }

    @PostMapping("/create-list")
    @Operation(summary = "批量创建产线工序关系")
    @PreAuthorize("@ss.hasPermission('erp:produce-line-procedure:create')")
    public CommonResult<Integer> createProduceLineProcedure(@Valid @RequestBody ProduceLineProcedureAtvBatchSaveReqVO reqVO) {
        return success(produceLineProcedureAtvService.createProduceLineProcedureAtvList(reqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新产线工序ATV工序明细")
    @PreAuthorize("@ss.hasPermission('erp:produce-line-procedure-atv:update')")
    public CommonResult<Boolean> updateProduceLineProcedureAtv(@Valid @RequestBody ProduceLineProcedureAtvSaveReqVO updateReqVO) {
        produceLineProcedureAtvService.updateProduceLineProcedureAtv(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除产线工序ATV工序明细")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('erp:produce-line-procedure-atv:delete')")
    public CommonResult<Boolean> deleteProduceLineProcedureAtv(@RequestParam("id") Long id) {
        produceLineProcedureAtvService.deleteProduceLineProcedureAtv(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得产线工序ATV工序明细")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('erp:produce-line-procedure-atv:query')")
    public CommonResult<ProduceLineProcedureAtvRespVO> getProduceLineProcedureAtv(@RequestParam("id") Long id) {
        ProduceLineProcedureAtvDO produceLineProcedureAtv = produceLineProcedureAtvService.getProduceLineProcedureAtv(id);
        return success(BeanUtils.toBean(produceLineProcedureAtv, ProduceLineProcedureAtvRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得产线工序ATV工序明细分页")
    @PreAuthorize("@ss.hasPermission('erp:produce-line-procedure-atv:query')")
    public CommonResult<PageResult<ProduceLineProcedureAtvRespVO>> getProduceLineProcedureAtvPage(@Valid ProduceLineProcedureAtvPageReqVO pageReqVO) {
        PageResult<ProduceLineProcedureAtvDO> pageResult = produceLineProcedureAtvService.getProduceLineProcedureAtvPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ProduceLineProcedureAtvRespVO.class));
    }

    @GetMapping(value = {"/list-all-simple", "/simple-list"})
    @Operation(summary = "获取精简信息列表", description = "主要用于前端的下拉选项")
    public CommonResult<List<ProduceLineProcedureAtvRespVO>> getProduceLineProcedureAtvList(@Valid ProduceLineProcedureAtvReqVO reqVO) {
        List<ProduceLineProcedureAtvDO> list = produceLineProcedureAtvService.getProduceLineProcedureAtvList(reqVO);
        return success(BeanUtils.toBean(list, ProduceLineProcedureAtvRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出产线工序ATV工序明细 Excel")
    @PreAuthorize("@ss.hasPermission('erp:produce-line-procedure-atv:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportProduceLineProcedureAtvExcel(@Valid ProduceLineProcedureAtvPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ProduceLineProcedureAtvDO> list = produceLineProcedureAtvService.getProduceLineProcedureAtvPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "产线工序ATV工序明细.xls", "数据", ProduceLineProcedureAtvRespVO.class,
                        BeanUtils.toBean(list, ProduceLineProcedureAtvRespVO.class));
    }

}