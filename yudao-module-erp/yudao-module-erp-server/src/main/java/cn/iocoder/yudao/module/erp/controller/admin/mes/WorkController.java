package cn.iocoder.yudao.module.erp.controller.admin.mes;

import cn.hutool.core.collection.CollectionUtil;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.module.erp.controller.admin.mes.vo.DefectTopVO;
import cn.iocoder.yudao.module.erp.controller.admin.mes.vo.MesQueryVO;
import cn.iocoder.yudao.module.erp.controller.admin.mes.vo.WipYieldVO;
import cn.iocoder.yudao.module.erp.controller.admin.mes.vo.WorkBomVO;
import cn.iocoder.yudao.module.erp.service.mes.StepDefectService;
import cn.iocoder.yudao.module.erp.service.mes.WorkOrderBomService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Tag(name = "管理后台 -MES工单相关")
@RestController
@RequestMapping("/erp/work")
@Validated
public class WorkController {

    @Resource
    private WorkOrderBomService workOrderBomService;


    @PostMapping("/workbom")
    @Operation(summary = "物料bom")
    public CommonResult<List<WorkBomVO>> workBom(@RequestBody @Valid MesQueryVO queryVO){
        if(CollectionUtil.isEmpty(queryVO.getLineCode())){
            queryVO.setLineCode(null);
        }
        List<WorkBomVO> workBomVOS = workOrderBomService.SelectWorkBom(queryVO);
        return CommonResult.success(workBomVOS);
    }

}
