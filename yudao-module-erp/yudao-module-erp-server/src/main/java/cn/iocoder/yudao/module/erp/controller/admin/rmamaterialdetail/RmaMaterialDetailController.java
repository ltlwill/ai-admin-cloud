package cn.iocoder.yudao.module.erp.controller.admin.rmamaterialdetail;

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
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.error;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import static cn.iocoder.yudao.framework.apilog.core.enums.OperateTypeEnum.*;

import cn.iocoder.yudao.module.erp.controller.admin.rmamaterialdetail.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.rmamaterialdetail.RmaMaterialDetailDO;
import cn.iocoder.yudao.module.erp.service.rmamaterialdetail.RmaMaterialDetailService;

@Tag(name = "管理后台 - RMA退货申请明细")
@RestController
@RequestMapping("/erp/rma-material-detail")
@Validated
public class RmaMaterialDetailController {

    @Resource
    private RmaMaterialDetailService rmaMaterialDetailService;

    @PostMapping("/create")
    @Operation(summary = "创建RMA退货申请明细")
    @PreAuthorize("@ss.hasPermission('erp:rma-material-detail:create')")
    public CommonResult<Integer> createRmaMaterialDetail(@Valid @RequestBody RmaMaterialDetailSaveReqVO createReqVO) {
        return success(rmaMaterialDetailService.createRmaMaterialDetail(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新RMA退货申请明细")
    @PreAuthorize("@ss.hasPermission('erp:rma-material-detail:update')")
    public CommonResult<Boolean> updateRmaMaterialDetail(@Valid @RequestBody RmaMaterialDetailSaveReqVO updateReqVO) {
        rmaMaterialDetailService.updateRmaMaterialDetail(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除RMA退货申请明细")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('erp:rma-material-detail:delete')")
    public CommonResult<Boolean> deleteRmaMaterialDetail(@RequestParam("id") Integer id) {
        rmaMaterialDetailService.deleteRmaMaterialDetail(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得RMA退货申请明细")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('erp:rma-material-detail:query')")
    public CommonResult<RmaMaterialDetailRespVO> getRmaMaterialDetail(@RequestParam("id") Integer id) {
        RmaMaterialDetailDO rmaMaterialDetail = rmaMaterialDetailService.getRmaMaterialDetail(id);
        return success(BeanUtils.toBean(rmaMaterialDetail, RmaMaterialDetailRespVO.class));
    }

    @GetMapping("/getMaterialDetailByRmaNo")
    @Operation(summary = "通过rmaNo获取所有sn号信息")
    @Parameter(name = "rmaNo", description = "rma编号", required = true, example = "1024546575")
    public CommonResult<PageResult<RmaMaterialDetailDO>> getMaterialDetailByRmaNo(@Valid RmaMaterialDetailPageReqVO pageReqVO) {

        PageResult<RmaMaterialDetailDO> rmaMaterialDetailPage = rmaMaterialDetailService.getRmaMaterialDetailPage(pageReqVO);
        return success(rmaMaterialDetailPage);
    }

    @GetMapping("/page")
    @Operation(summary = "获得RMA退货申请明细分页")
    @PreAuthorize("@ss.hasPermission('erp:rma-material-detail:query')")
    public CommonResult<PageResult<RmaMaterialDetailRespVO>> getRmaMaterialDetailPage(@Valid RmaMaterialDetailPageReqVO pageReqVO) {
        PageResult<RmaMaterialDetailDO> pageResult = rmaMaterialDetailService.getRmaMaterialDetailPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, RmaMaterialDetailRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出RMA退货申请明细 Excel")
    @PreAuthorize("@ss.hasPermission('erp:rma-material-detail:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportRmaMaterialDetailExcel(@Valid RmaMaterialDetailPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<RmaMaterialDetailDO> list = rmaMaterialDetailService.getRmaMaterialDetailPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "RMA退货申请明细.xls", "数据", RmaMaterialDetailRespVO.class,
                        BeanUtils.toBean(list, RmaMaterialDetailRespVO.class));
    }


    @PostMapping("/batchInsertRmaMaterialDetail")
    @Operation(summary = "批量插入sn号")
    public CommonResult<Integer> batchInsertRmaMaterialDetail(@Valid @RequestBody List<RmaMaterialDetailSaveReqVO> list) {
        return success(rmaMaterialDetailService.batchInsertRmaMaterialDetail(list));
    }


    @GetMapping("/materialPage")
    @Operation(summary = "获取rmaNo对应的sn详细信息")
    public CommonResult<PageResult<RmaMaterialDetailflowRespVO>> getRmaMaterialDetailflowPage(@Valid RmaMaterialDetailPageReqVO pageReqVO) {
        PageResult<RmaMaterialDetailflowRespVO> rmaMaterialDetailflowPage = rmaMaterialDetailService.getRmaMaterialDetailflowPage(pageReqVO);
        return success(BeanUtils.toBean(rmaMaterialDetailflowPage, RmaMaterialDetailflowRespVO.class));
    }


    @GetMapping("/getHundredMaterialDetailInfo")
    @Operation(summary = "获取仓库收货信息100条")
    public CommonResult<List<RmaMaterialDetailInfoRespVO>> getHundredMaterialDetailInfo() {
        List<RmaMaterialDetailInfoRespVO> hundredMaterialDetailInfo = rmaMaterialDetailService.getHundredMaterialDetailInfo();
        return success(hundredMaterialDetailInfo);
    }

    @PostMapping("/rmaMaterialDetailInfoSaveOrUpdate")
    @Operation(summary = "rma客退返修器件插入与修改")
    public CommonResult<Integer> rmaMaterialDetailInfoSaveOrUpdate(@Valid @RequestBody RmaMaterialDetailSaveReqVO createReqVO){
        Integer result = rmaMaterialDetailService.rmaMaterialDetailInfoSaveOrUpdate(createReqVO);
        if(result > 0){
            return success(result);
        }else{
            return error(503,"新增失败");
        }
    }

    @PostMapping("/accept")
    public CommonResult<Object> acceptProductSn(@Valid @RequestBody RmaMaterialDetailSaveReqVO createReqVO){
        try {
            RmaMaterialDetailDO detailDo = rmaMaterialDetailService.acceptProductSn(createReqVO);
            return success(BeanUtils.toBean(detailDo, RmaMaterialDetailRespVO.class));
        }catch (Exception e){
            return success(e.getMessage());
        }
    }

    @PostMapping("/rmaQualityMaterialDetailInfoUpdate")
    @Operation(summary = "rma客退返修器件插入与修改")
    public CommonResult<Integer> rmaQualityMaterialDetailInfoUpdate(@Valid @RequestBody RmaMaterialDetailSaveReqVO createReqVO){
        Integer result = rmaMaterialDetailService.rmaQualityMaterialDetailInfoUpdate(createReqVO);
        if(result > 0){
            return success(result);
        }else{
            return error(503,"提交失败，没有匹配到对应的SN号");
        }
    }

}