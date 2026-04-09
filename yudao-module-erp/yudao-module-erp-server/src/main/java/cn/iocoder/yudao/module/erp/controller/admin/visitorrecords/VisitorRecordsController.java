package cn.iocoder.yudao.module.erp.controller.admin.visitorrecords;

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

import cn.iocoder.yudao.module.erp.controller.admin.visitorrecords.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.visitorrecords.VisitorRecordsDO;
import cn.iocoder.yudao.module.erp.service.visitorrecords.VisitorRecordsService;

@Tag(name = "管理后台 - 访客登记")
@RestController
@RequestMapping("/erp/visitor-records")
@Validated
public class VisitorRecordsController {

    @Resource
    private VisitorRecordsService visitorRecordsService;

    @PostMapping("/create")
    @Operation(summary = "创建访客登记")
    @PreAuthorize("@ss.hasPermission('erp:visitor-records:create')")
    public CommonResult<Long> createVisitorRecords(@Valid @RequestBody VisitorRecordsSaveReqVO createReqVO) {
        return success(visitorRecordsService.createVisitorRecords(createReqVO));
    }

    @PostMapping("/open/create")
    @Operation(summary = "创建访客登记")
    public CommonResult<VisitorRecordsRespVO> createVisitorRecordsForH5(@Valid @RequestBody VisitorRecordsSaveReqVO createReqVO) {
        VisitorRecordsDO recordsDO = visitorRecordsService.createVisitorRecordsForOpen(createReqVO);
        return success(BeanUtils.toBean(recordsDO, VisitorRecordsRespVO.class));
    }

    @PutMapping("/update")
    @Operation(summary = "更新访客登记")
    @PreAuthorize("@ss.hasPermission('erp:visitor-records:update')")
    public CommonResult<Boolean> updateVisitorRecords(@Valid @RequestBody VisitorRecordsSaveReqVO updateReqVO) {
        visitorRecordsService.updateVisitorRecords(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除访客登记")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('erp:visitor-records:delete')")
    public CommonResult<Boolean> deleteVisitorRecords(@RequestParam("id") Long id) {
        visitorRecordsService.deleteVisitorRecords(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得访客登记")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('erp:visitor-records:query')")
    public CommonResult<VisitorRecordsRespVO> getVisitorRecords(@RequestParam("id") Long id) {
        VisitorRecordsDO visitorRecords = visitorRecordsService.getVisitorRecords(id);
        return success(BeanUtils.toBean(visitorRecords, VisitorRecordsRespVO.class));
    }

    @GetMapping("/open/get-by-phone")
    @Operation(summary = "获得访客登记")
    @Parameter(name = "visitorPhone", description = "手机号", required = true, example = "19935621122")
    public CommonResult<VisitorRecordsRespVO> getVisitorRecordsByPhone(@RequestParam("visitorPhone") String visitorPhone) {
        VisitorRecordsDO visitorRecords = visitorRecordsService.getVisitorRecordsByPhone(visitorPhone);
        return success(BeanUtils.toBean(visitorRecords, VisitorRecordsRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得访客登记分页")
    @PreAuthorize("@ss.hasPermission('erp:visitor-records:query')")
    public CommonResult<PageResult<VisitorRecordsRespVO>> getVisitorRecordsPage(@Valid VisitorRecordsPageReqVO pageReqVO) {
        PageResult<VisitorRecordsDO> pageResult = visitorRecordsService.getVisitorRecordsPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, VisitorRecordsRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出访客登记 Excel")
    @PreAuthorize("@ss.hasPermission('erp:visitor-records:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportVisitorRecordsExcel(@Valid VisitorRecordsPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<VisitorRecordsDO> list = visitorRecordsService.getVisitorRecordsPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "访客登记.xls", "数据", VisitorRecordsRespVO.class,
                        BeanUtils.toBean(list, VisitorRecordsRespVO.class));
    }

}