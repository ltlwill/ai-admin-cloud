package cn.iocoder.yudao.module.erp.controller.admin.rmareturndetail;

import lombok.extern.slf4j.Slf4j;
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
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.*;

import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import static cn.iocoder.yudao.framework.apilog.core.enums.OperateTypeEnum.*;

import cn.iocoder.yudao.module.erp.controller.admin.rmareturndetail.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.rmareturndetail.RmaReturnDetailDO;
import cn.iocoder.yudao.module.erp.service.rmareturndetail.RmaReturnDetailService;
import org.springframework.web.multipart.MultipartFile;

@Tag(name = "管理后台 - RMA客退明细")
@RestController
@RequestMapping("/erp/rma-return-detail")
@Validated
@Slf4j
public class RmaReturnDetailController {

    @Resource
    private RmaReturnDetailService rmaReturnDetailService;

    @PostMapping("/create")
    @Operation(summary = "创建RMA客退明细")
    @PreAuthorize("@ss.hasPermission('erp:rma-return-detail:create')")
    public CommonResult<Long> createRmaReturnDetail(@Valid @RequestBody RmaReturnDetailSaveReqVO createReqVO) {
        return success(rmaReturnDetailService.createRmaReturnDetail(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新RMA客退明细")
    @PreAuthorize("@ss.hasPermission('erp:rma-return-detail:update')")
    public CommonResult<Boolean> updateRmaReturnDetail(@Valid @RequestBody RmaReturnDetailSaveReqVO updateReqVO) {
        rmaReturnDetailService.updateRmaReturnDetail(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除RMA客退明细")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('erp:rma-return-detail:delete')")
    public CommonResult<Boolean> deleteRmaReturnDetail(@RequestParam("id") Long id) {
        rmaReturnDetailService.deleteRmaReturnDetail(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得RMA客退明细")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('erp:rma-return-detail:query')")
    public CommonResult<RmaReturnDetailRespVO> getRmaReturnDetail(@RequestParam("id") Long id) {
        RmaReturnDetailDO rmaReturnDetail = rmaReturnDetailService.getRmaReturnDetail(id);
        return success(BeanUtils.toBean(rmaReturnDetail, RmaReturnDetailRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得RMA客退明细分页")
    @PreAuthorize("@ss.hasPermission('erp:rma-return-detail:query')")
    public CommonResult<PageResult<RmaReturnDetailRespVO>> getRmaReturnDetailPage(@Valid RmaReturnDetailPageReqVO pageReqVO) {
        PageResult<RmaReturnDetailDO> pageResult = rmaReturnDetailService.getRmaReturnDetailPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, RmaReturnDetailRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出RMA客退明细 Excel")
    @PreAuthorize("@ss.hasPermission('erp:rma-return-detail:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportRmaReturnDetailExcel(@Valid RmaReturnDetailPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<RmaReturnDetailDO> list = rmaReturnDetailService.getRmaReturnDetailPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "RMA客退明细.xls", "数据", RmaReturnDetailRespVO.class,
                        BeanUtils.toBean(list, RmaReturnDetailRespVO.class));
//        ExcelUtils.write(response, "RMA客退明细.xls", "数据", RmaReturnDetailExcelRespVO.class,
//                BeanUtils.toBean(list, RmaReturnDetailExcelRespVO.class));
    }
    @PostMapping("/upload")
    @Operation(summary = "上传文件")
    @PreAuthorize("@ss.hasPermission('erp:rma-return-detail:create')")
    public CommonResult<Boolean> uploadFile(@RequestParam("file") MultipartFile file,Integer mode) {
        if (file.isEmpty()) {
            return success(false);
        }
        try {
            rmaReturnDetailService.uploadFile(file, mode);
            return success(true);
        } catch (Exception e) {
            log.error("RMA文件上传失败: " + e.getMessage());
        }
        return success(false);
    }



}