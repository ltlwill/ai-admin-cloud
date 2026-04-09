package cn.iocoder.yudao.module.erp.controller.admin.mbtitestrecord;

import cn.iocoder.yudao.module.erp.dal.dataobject.mbtitestrecord.MbtiTestRecordSimpleDO;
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

import cn.iocoder.yudao.module.erp.controller.admin.mbtitestrecord.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.mbtitestrecord.MbtiTestRecordDO;
import cn.iocoder.yudao.module.erp.service.mbtitestrecord.MbtiTestRecordService;

@Tag(name = "管理后台 - MBTI测试记录")
@RestController
@RequestMapping("/erp/mbti-test-record")
@Validated
public class MbtiTestRecordController {

    @Resource
    private MbtiTestRecordService mbtiTestRecordService;

    @PostMapping("/create")
    @Operation(summary = "创建MBTI测试记录")
    @PreAuthorize("@ss.hasPermission('erp:mbti-test-record:create')")
    public CommonResult<Long> createMbtiTestRecord(@Valid @RequestBody MbtiTestRecordSaveReqVO createReqVO) {
        return success(mbtiTestRecordService.createMbtiTestRecord(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新MBTI测试记录")
    @PreAuthorize("@ss.hasPermission('erp:mbti-test-record:update')")
    public CommonResult<Boolean> updateMbtiTestRecord(@Valid @RequestBody MbtiTestRecordSaveReqVO updateReqVO) {
        mbtiTestRecordService.updateMbtiTestRecord(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除MBTI测试记录")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('erp:mbti-test-record:delete')")
    public CommonResult<Boolean> deleteMbtiTestRecord(@RequestParam("id") Long id) {
        mbtiTestRecordService.deleteMbtiTestRecord(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得MBTI测试记录")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('erp:mbti-test-record:query')")
    public CommonResult<MbtiTestRecordRespVO> getMbtiTestRecord(@RequestParam("id") Long id) {
        MbtiTestRecordDO mbtiTestRecord = mbtiTestRecordService.getMbtiTestRecord(id);
        return success(BeanUtils.toBean(mbtiTestRecord, MbtiTestRecordRespVO.class));
    }

    @GetMapping("/get-report")
    @Operation(summary = "获得MBTI测试报告")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('erp:mbti-test-record:query')")
    public CommonResult<String> getMbtiTestRecordReportData(@RequestParam("id") Long id) {
        String base64 = mbtiTestRecordService.getMbtiTestRecordReportData(id);
        return success(base64);
    }

    @GetMapping("/page")
    @Operation(summary = "获得MBTI测试记录分页")
    @PreAuthorize("@ss.hasPermission('erp:mbti-test-record:query')")
    public CommonResult<PageResult<MbtiTestRecordRespVO>> getMbtiTestRecordPage(@Valid MbtiTestRecordPageReqVO pageReqVO) {
        PageResult<MbtiTestRecordDO> pageResult = mbtiTestRecordService.getMbtiTestRecordPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, MbtiTestRecordRespVO.class));
    }

    @GetMapping("/simple-page")
    @Operation(summary = "获得MBTI测试记录分页")
    @PreAuthorize("@ss.hasPermission('erp:mbti-test-record:query')")
    public CommonResult<PageResult<MbtiTestRecordRespVO>> getMbtiTestRecordSimplePage(@Valid MbtiTestRecordPageReqVO pageReqVO) {
        PageResult<MbtiTestRecordSimpleDO> pageResult = mbtiTestRecordService.getMbtiTestRecordSimplePage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, MbtiTestRecordRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出MBTI测试记录 Excel")
    @PreAuthorize("@ss.hasPermission('erp:mbti-test-record:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportMbtiTestRecordExcel(@Valid MbtiTestRecordPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<MbtiTestRecordDO> list = mbtiTestRecordService.getMbtiTestRecordPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "MBTI测试记录.xls", "数据", MbtiTestRecordRespVO.class,
                        BeanUtils.toBean(list, MbtiTestRecordRespVO.class));
    }

    @GetMapping("/simple-export-excel")
    @Operation(summary = "导出MBTI测试记录 Excel")
    @PreAuthorize("@ss.hasPermission('erp:mbti-test-record:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void simpleExportMbtiTestRecordExcel(@Valid MbtiTestRecordPageReqVO pageReqVO,
                                          HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
//        List<MbtiTestRecordDO> list = mbtiTestRecordService.getMbtiTestRecordPage(pageReqVO).getList();
        List<MbtiTestRecordExcelRespVO> list = mbtiTestRecordService.getMbtiTestRecordExportData(pageReqVO);
        // 导出 Excel
        ExcelUtils.write(response, "MBTI测试记录.xls", "数据", MbtiTestRecordExcelRespVO.class, list);
    }

}