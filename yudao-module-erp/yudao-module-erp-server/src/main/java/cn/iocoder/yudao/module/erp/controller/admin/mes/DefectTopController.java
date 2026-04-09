package cn.iocoder.yudao.module.erp.controller.admin.mes;

import cn.hutool.core.collection.CollectionUtil;
import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.erp.controller.admin.mes.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.mes.WorkInProgressProductDO;
import cn.iocoder.yudao.module.erp.dal.dataobject.mes.WorkInProgressProductViewDO;
import cn.iocoder.yudao.module.erp.service.mes.StepDefectService;
import cn.iocoder.yudao.module.erp.service.mes.WorkInProgressProductService;
import cn.iocoder.yudao.module.erp.service.mes.WorkInProgressProductViewServiceImpl;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;

import static cn.iocoder.yudao.framework.apilog.core.enums.OperateTypeEnum.EXPORT;

@Tag(name = "管理后台 -MES不良数据相关")
@RestController
@RequestMapping("/erp/defect")
@Validated
public class DefectTopController {

    @Resource
    private StepDefectService stepDefectService;

    @PostMapping("/defect-top")
    @Operation(summary = "不良数据Top")
    public CommonResult<List<DefectTopVO>> defectTop(@RequestBody @Valid MesQueryVO queryVO){
        if(CollectionUtil.isEmpty(queryVO.getLineCode())){
            queryVO.setLineCode(null);
        }
        List<DefectTopVO> defectTopVOS = stepDefectService.SelectDefectTop(queryVO);
        return CommonResult.success(defectTopVOS);
    }

    @PostMapping("/wipYield")
    @Operation(summary = "良率数据")
    public CommonResult<List<WipYieldVO>> wipYield(@RequestBody @Valid MesQueryVO queryVO){
        if(CollectionUtil.isEmpty(queryVO.getLineCode())){
            queryVO.setLineCode(null);
        }
        List<WipYieldVO> wipYieldVOS = stepDefectService.SelectWipYield(queryVO);
        return CommonResult.success(wipYieldVOS);
    }

}
