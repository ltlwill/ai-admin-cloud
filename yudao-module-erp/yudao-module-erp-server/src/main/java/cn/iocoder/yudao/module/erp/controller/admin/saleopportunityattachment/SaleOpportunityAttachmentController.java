package cn.iocoder.yudao.module.erp.controller.admin.saleopportunityattachment;

import org.springframework.context.annotation.Bean;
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

import cn.iocoder.yudao.module.erp.controller.admin.saleopportunityattachment.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.saleopportunityattachment.SaleOpportunityAttachmentDO;
import cn.iocoder.yudao.module.erp.service.saleopportunityattachment.SaleOpportunityAttachmentService;
import org.springframework.web.multipart.MultipartFile;

@Tag(name = "管理后台 - 销售机会附件")
@RestController
@RequestMapping("/erp/sale-opportunity-attachment")
@Validated
public class SaleOpportunityAttachmentController {

    @Resource
    private SaleOpportunityAttachmentService saleOpportunityAttachmentService;

    @PostMapping("/create")
    @Operation(summary = "创建销售机会附件")
    @PreAuthorize("@ss.hasPermission('erp:sale-opportunity-attachment:create')")
    public CommonResult<Long> createSaleOpportunityAttachment(@Valid @RequestBody SaleOpportunityAttachmentSaveReqVO createReqVO) {
        return success(saleOpportunityAttachmentService.createSaleOpportunityAttachment(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新销售机会附件")
    @PreAuthorize("@ss.hasPermission('erp:sale-opportunity-attachment:update')")
    public CommonResult<Boolean> updateSaleOpportunityAttachment(@Valid @RequestBody SaleOpportunityAttachmentSaveReqVO updateReqVO) {
        saleOpportunityAttachmentService.updateSaleOpportunityAttachment(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除销售机会附件")
    @Parameter(name = "id", description = "编号", required = true)
//    @PreAuthorize("@ss.hasPermission('erp:sale-opportunity-attachment:delete')")
    public CommonResult<Boolean> deleteSaleOpportunityAttachment(@RequestParam("id") Long id) {
        saleOpportunityAttachmentService.deleteSaleOpportunityAttachment(id);
        return success(true);
    }

    @DeleteMapping("/delete-by-id")
    @Operation(summary = "删除销售机会附件")
    @Parameter(name = "id", description = "编号", required = true)
//    @PreAuthorize("@ss.hasPermission('erp:sale-opportunity-attachment:delete')")
    public CommonResult<Boolean> deleteSaleOpportunityAttachmentById(@RequestParam("id") Long id) {
        saleOpportunityAttachmentService.deleteSaleOpportunityAttachmentById(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得销售机会附件")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('erp:sale-opportunity-attachment:query')")
    public CommonResult<SaleOpportunityAttachmentRespVO> getSaleOpportunityAttachment(@RequestParam("id") Long id) {
        SaleOpportunityAttachmentDO saleOpportunityAttachment = saleOpportunityAttachmentService.getSaleOpportunityAttachment(id);
        return success(BeanUtils.toBean(saleOpportunityAttachment, SaleOpportunityAttachmentRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得销售机会附件分页")
    @PreAuthorize("@ss.hasPermission('erp:sale-opportunity-attachment:query')")
    public CommonResult<PageResult<SaleOpportunityAttachmentRespVO>> getSaleOpportunityAttachmentPage(@Valid SaleOpportunityAttachmentPageReqVO pageReqVO) {
        PageResult<SaleOpportunityAttachmentDO> pageResult = saleOpportunityAttachmentService.getSaleOpportunityAttachmentPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, SaleOpportunityAttachmentRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出销售机会附件 Excel")
    @PreAuthorize("@ss.hasPermission('erp:sale-opportunity-attachment:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportSaleOpportunityAttachmentExcel(@Valid SaleOpportunityAttachmentPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<SaleOpportunityAttachmentDO> list = saleOpportunityAttachmentService.getSaleOpportunityAttachmentPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "销售机会附件.xls", "数据", SaleOpportunityAttachmentRespVO.class,
                        BeanUtils.toBean(list, SaleOpportunityAttachmentRespVO.class));
    }

    @PostMapping("/upload")
    @Operation(summary = "上传文件")
    public CommonResult<SaleOpportunityAttachmentRespVO> uploadFile(@RequestParam("file") MultipartFile file
            ,Long opportunityId,Integer type,Integer rdStage,String tempOpportunityId,String developerId) throws IOException{
        SaleOpportunityAttachmentDO soaDao = saleOpportunityAttachmentService.uploadFile(file,opportunityId,type,rdStage
                ,tempOpportunityId,developerId);
        return success(BeanUtils.toBean(soaDao, SaleOpportunityAttachmentRespVO.class));
    }

}