package cn.iocoder.yudao.module.erp.controller.admin.outsourcingmateriallist;

import cn.iocoder.yudao.framework.common.pojo.OpenApiConstant;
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

import cn.iocoder.yudao.module.erp.controller.admin.outsourcingmateriallist.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.outsourcingmateriallist.OutsourcingMaterialListDO;
import cn.iocoder.yudao.module.erp.service.outsourcingmateriallist.OutsourcingMaterialListService;

@Tag(name = "管理后台 - 委外用料清单")
@RestController
@RequestMapping(OpenApiConstant.OPEN_API_PREFIX + "/erp/outsourcing-material-list")
@Validated
public class OutsourcingMaterialListController {

    @Resource
    private OutsourcingMaterialListService outsourcingMaterialListService;

    @PostMapping("/create")
    @Operation(summary = "创建委外用料清单")
    @PreAuthorize("@ss.hasPermission('erp:outsourcing-material-list:create')")
    public CommonResult<Integer> createOutsourcingMaterialList(@Valid @RequestBody OutsourcingMaterialListSaveReqVO createReqVO) {
        return success(outsourcingMaterialListService.createOutsourcingMaterialList(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新委外用料清单")
    @PreAuthorize("@ss.hasPermission('erp:outsourcing-material-list:update')")
    public CommonResult<Boolean> updateOutsourcingMaterialList(@Valid @RequestBody OutsourcingMaterialListSaveReqVO updateReqVO) {
        outsourcingMaterialListService.updateOutsourcingMaterialList(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除委外用料清单")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('erp:outsourcing-material-list:delete')")
    public CommonResult<Boolean> deleteOutsourcingMaterialList(@RequestParam("id") Integer id) {
        outsourcingMaterialListService.deleteOutsourcingMaterialList(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得委外用料清单")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('erp:outsourcing-material-list:query')")
    public CommonResult<OutsourcingMaterialListRespVO> getOutsourcingMaterialList(@RequestParam("id") Integer id) {
        OutsourcingMaterialListDO outsourcingMaterialList = outsourcingMaterialListService.getOutsourcingMaterialList(id);
        return success(BeanUtils.toBean(outsourcingMaterialList, OutsourcingMaterialListRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得委外用料清单分页")
    @PreAuthorize("@ss.hasPermission('erp:outsourcing-material-list:query')")
    public CommonResult<PageResult<OutsourcingMaterialListRespVO>> getOutsourcingMaterialListPage(@Valid OutsourcingMaterialListPageReqVO pageReqVO) {
        PageResult<OutsourcingMaterialListDO> pageResult = outsourcingMaterialListService.getOutsourcingMaterialListPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, OutsourcingMaterialListRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出委外用料清单 Excel")
    @PreAuthorize("@ss.hasPermission('erp:outsourcing-material-list:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportOutsourcingMaterialListExcel(@Valid OutsourcingMaterialListPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<OutsourcingMaterialListDO> list = outsourcingMaterialListService.getOutsourcingMaterialListPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "委外用料清单.xls", "数据", OutsourcingMaterialListRespVO.class,
                        BeanUtils.toBean(list, OutsourcingMaterialListRespVO.class));
    }

}