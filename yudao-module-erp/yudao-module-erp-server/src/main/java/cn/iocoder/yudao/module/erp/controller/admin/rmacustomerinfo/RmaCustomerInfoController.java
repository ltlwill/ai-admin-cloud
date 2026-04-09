package cn.iocoder.yudao.module.erp.controller.admin.rmacustomerinfo;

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

import cn.iocoder.yudao.module.erp.controller.admin.rmacustomerinfo.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.rmacustomerinfo.RmaCustomerInfoDO;
import cn.iocoder.yudao.module.erp.service.rmacustomerinfo.RmaCustomerInfoService;

@Tag(name = "管理后台 - RMA客户信息")
@RestController
@RequestMapping("/erp/rma-customer-info")
@Validated
public class RmaCustomerInfoController {

    @Resource
    private RmaCustomerInfoService rmaCustomerInfoService;

    @PostMapping("/create")
    @Operation(summary = "创建RMA客户信息")
    @PreAuthorize("@ss.hasPermission('erp:rma-customer-info:create')")
    public CommonResult<Long> createRmaCustomerInfo(@Valid @RequestBody RmaCustomerInfoSaveReqVO createReqVO) {
        return success(rmaCustomerInfoService.createRmaCustomerInfo(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新RMA客户信息")
    @PreAuthorize("@ss.hasPermission('erp:rma-customer-info:update')")
    public CommonResult<Boolean> updateRmaCustomerInfo(@Valid @RequestBody RmaCustomerInfoSaveReqVO updateReqVO) {
        rmaCustomerInfoService.updateRmaCustomerInfo(updateReqVO);
        return success(true);
    }

    @PutMapping("/update-status")
    @Operation(summary = "更新RMA客户信息")
    @PreAuthorize("@ss.hasPermission('erp:rma-customer-info:update')")
    public CommonResult<Boolean> updateRmaCustomerInfoStatus(@Valid Long id, Integer status) {
        rmaCustomerInfoService.updateRmaCustomerInfoStatus(id, status);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除RMA客户信息")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('erp:rma-customer-info:delete')")
    public CommonResult<Boolean> deleteRmaCustomerInfo(@RequestParam("id") Long id) {
        rmaCustomerInfoService.deleteRmaCustomerInfo(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得RMA客户信息")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('erp:rma-customer-info:query')")
    public CommonResult<RmaCustomerInfoRespVO> getRmaCustomerInfo(@RequestParam("id") Long id) {
        RmaCustomerInfoDO rmaCustomerInfo = rmaCustomerInfoService.getRmaCustomerInfo(id);
        return success(BeanUtils.toBean(rmaCustomerInfo, RmaCustomerInfoRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得RMA客户信息分页")
    @PreAuthorize("@ss.hasPermission('erp:rma-customer-info:query')")
    public CommonResult<PageResult<RmaCustomerInfoRespVO>> getRmaCustomerInfoPage(@Valid RmaCustomerInfoPageReqVO pageReqVO) {
        PageResult<RmaCustomerInfoDO> pageResult = rmaCustomerInfoService.getRmaCustomerInfoPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, RmaCustomerInfoRespVO.class));
    }

    @GetMapping("/simple-list")
    @Operation(summary = "获得RMA客户信息列表")
    @PreAuthorize("@ss.hasPermission('erp:rma-customer-info:query')")
    public CommonResult<List<RmaCustomerInfoRespVO>> getRmaCustomerInfoSimpleList(@Valid RmaCustomerInfoPageReqVO pageReqVO) {
        List<RmaCustomerInfoDO> doList = rmaCustomerInfoService.getRmaCustomerInfoSimpleList(pageReqVO);
        return success(BeanUtils.toBean(doList, RmaCustomerInfoRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出RMA客户信息 Excel")
    @PreAuthorize("@ss.hasPermission('erp:rma-customer-info:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportRmaCustomerInfoExcel(@Valid RmaCustomerInfoPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<RmaCustomerInfoDO> list = rmaCustomerInfoService.getRmaCustomerInfoPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "RMA客户信息.xls", "数据", RmaCustomerInfoRespVO.class,
                        BeanUtils.toBean(list, RmaCustomerInfoRespVO.class));
    }

}