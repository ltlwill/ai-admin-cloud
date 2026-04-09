package cn.iocoder.yudao.module.erp.controller.admin.receiptnote;

import cn.iocoder.yudao.framework.common.pojo.OpenApiConstant;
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

import cn.iocoder.yudao.module.erp.controller.admin.receiptnote.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.receiptnote.ReceiptNoteDO;
import cn.iocoder.yudao.module.erp.service.receiptnote.ReceiptNoteService;

@Tag(name = "管理后台 - 收料通知单")
@RestController
@RequestMapping(OpenApiConstant.OPEN_API_PREFIX + "/erp/receipt-note")
@Validated
public class ReceiptNoteController {

    @Resource
    private ReceiptNoteService receiptNoteService;

    @PostMapping("/create")
    @Operation(summary = "创建收料通知单")
    @PreAuthorize("@ss.hasPermission('erp:receipt-note:create')")
    public CommonResult<Integer> createReceiptNote(@Valid @RequestBody ReceiptNoteSaveReqVO createReqVO) {
        return success(receiptNoteService.createReceiptNote(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新收料通知单")
    @PreAuthorize("@ss.hasPermission('erp:receipt-note:update')")
    public CommonResult<Boolean> updateReceiptNote(@Valid @RequestBody ReceiptNoteSaveReqVO updateReqVO) {
        receiptNoteService.updateReceiptNote(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除收料通知单")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('erp:receipt-note:delete')")
    public CommonResult<Boolean> deleteReceiptNote(@RequestParam("id") Integer id) {
        receiptNoteService.deleteReceiptNote(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得收料通知单")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('erp:receipt-note:query')")
    public CommonResult<ReceiptNoteRespVO> getReceiptNote(@RequestParam("id") Integer id) {
        ReceiptNoteDO receiptNote = receiptNoteService.getReceiptNote(id);
        return success(BeanUtils.toBean(receiptNote, ReceiptNoteRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得收料通知单分页")
    @PreAuthorize("@ss.hasPermission('erp:receipt-note:query')")
    public CommonResult<PageResult<ReceiptNoteRespVO>> getReceiptNotePage(@Valid ReceiptNotePageReqVO pageReqVO) {
        PageResult<ReceiptNoteDO> pageResult = receiptNoteService.getReceiptNotePage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ReceiptNoteRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出收料通知单 Excel")
    @PreAuthorize("@ss.hasPermission('erp:receipt-note:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportReceiptNoteExcel(@Valid ReceiptNotePageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ReceiptNoteDO> list = receiptNoteService.getReceiptNotePage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "收料通知单.xls", "数据", ReceiptNoteRespVO.class,
                        BeanUtils.toBean(list, ReceiptNoteRespVO.class));
    }

}