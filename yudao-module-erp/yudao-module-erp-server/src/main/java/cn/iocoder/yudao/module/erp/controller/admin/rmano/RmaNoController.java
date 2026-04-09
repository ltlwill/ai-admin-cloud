package cn.iocoder.yudao.module.erp.controller.admin.rmano;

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

import cn.iocoder.yudao.module.erp.controller.admin.rmano.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.rmano.RmaNoDO;
import cn.iocoder.yudao.module.erp.service.rmano.RmaNoService;

@Tag(name = "管理后台 - RMA客退申请编号")
@RestController
@RequestMapping("/erp/rma-no")
@Validated
public class RmaNoController {

    @Resource
    private RmaNoService rmaNoService;

    @PostMapping("/create")
    @Operation(summary = "创建RMA客退申请编号")
    @PreAuthorize("@ss.hasPermission('erp:rma-no:create')")
    public CommonResult<Integer> createRmaNo(@Valid @RequestBody RmaNoSaveReqVO createReqVO) {
        return success(rmaNoService.createRmaNo(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新RMA客退申请编号")
    @PreAuthorize("@ss.hasPermission('erp:rma-no:update')")
    public CommonResult<Boolean> updateRmaNo(@Valid @RequestBody RmaNoSaveReqVO updateReqVO) {
        rmaNoService.updateRmaNo(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除RMA客退申请编号")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('erp:rma-no:delete')")
    public CommonResult<Boolean> deleteRmaNo(@RequestParam("id") Integer id) {
        rmaNoService.deleteRmaNo(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得RMA客退申请编号")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('erp:rma-no:query')")
    public CommonResult<RmaNoRespVO> getRmaNo(@RequestParam("id") Integer id) {
        RmaNoDO rmaNo = rmaNoService.getRmaNo(id);
        return success(BeanUtils.toBean(rmaNo, RmaNoRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得RMA客退申请编号分页")
    @PreAuthorize("@ss.hasPermission('erp:rma-no:query')")
    public CommonResult<PageResult<RmaNoRespVO>> getRmaNoPage(@Valid RmaNoPageReqVO pageReqVO) {
        PageResult<RmaNoDO> pageResult = rmaNoService.getRmaNoPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, RmaNoRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出RMA客退申请编号 Excel")
    @PreAuthorize("@ss.hasPermission('erp:rma-no:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportRmaNoExcel(@Valid RmaNoPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<RmaNoDO> list = rmaNoService.getRmaNoPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "RMA客退申请编号.xls", "数据", RmaNoRespVO.class,
                        BeanUtils.toBean(list, RmaNoRespVO.class));
    }

    @GetMapping("/generate-rma-no")
    @Operation(summary = "生产RMA编号")
    public CommonResult<String> generateRmaNo(){
        return success(rmaNoService.generateRmaNo());
    }

}