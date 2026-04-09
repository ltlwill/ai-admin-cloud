package cn.iocoder.yudao.module.erp.controller.admin.saleopportunityscore;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.erp.controller.admin.saleopportunityscore.vo.SaleOpportunityScorePageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.saleopportunityscore.vo.SaleOpportunityScoreReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.saleopportunityscore.vo.SaleOpportunityScoreRespVO;
import cn.iocoder.yudao.module.erp.service.saleopportunityscore.SaleOpportunityScoreService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.util.List;

import static cn.iocoder.yudao.framework.apilog.core.enums.OperateTypeEnum.EXPORT;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - 工程师项目分数排名")
@RestController
@RequestMapping("/erp/sale-opportunity-score")
@Validated
public class SaleOpportunityScoreController {

    @Resource
    private SaleOpportunityScoreService saleOpportunityScoreService;

    @GetMapping("/qyOpticsEngineerScoreRanking")
    @Operation(summary = "获得光学工程师项目分数排名列表")
    @PreAuthorize("@ss.hasPermission('erp:sale-opportunity-score:query')")
    public CommonResult<List<SaleOpportunityScoreRespVO>> qyOpticsEngineerScoreRanking(@Valid SaleOpportunityScoreReqVO pageReqVO) {
        List<SaleOpportunityScoreRespVO> listResult = saleOpportunityScoreService.qyOpticsEngineerScoreRanking(pageReqVO);
        return success(listResult);
    }

    @GetMapping("/scoreRankingExport-excell")
    @Operation(summary = "导出工程师项目分数排名 Excel")
    @PreAuthorize("@ss.hasPermission('erp:sale-opportunity-score:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportSaleOpportunityScoreExcel(@Valid SaleOpportunityScoreReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        List<SaleOpportunityScoreRespVO> list = saleOpportunityScoreService.qyOpticsEngineerScoreRanking(pageReqVO);
        // 导出 Excel
        ExcelUtils.write(response, "工程师项目分数排名.xls", "数据", SaleOpportunityScoreRespVO.class,
                        BeanUtils.toBean(list, SaleOpportunityScoreRespVO.class));
    }

}