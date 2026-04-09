package cn.iocoder.yudao.module.erp.controller.admin.tcas;


import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.module.erp.controller.admin.tcas.vo.ChipScatterPlotReqVO;
import cn.iocoder.yudao.module.erp.service.tcas.ChipScatterPlotService;
import com.alibaba.cloud.commons.lang.StringUtils;
import com.alibaba.fastjson.JSONObject;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.text.SimpleDateFormat;
import java.util.Date;

@Tag(name = "Erp报表 -芯片散点图")
@RestController
@RequestMapping("/erp/scatter-plot")
@Validated
public class ErpChipScatterPlotController {


    @Autowired
    ChipScatterPlotService chipScatterPlotService;


    @PostMapping("/scatter-plot")
    @Operation(summary = "PC1与PC3散点图")
    public CommonResult<JSONObject> scatterPlot(@RequestBody ChipScatterPlotReqVO chipScatterPlotReqVO){
        JSONObject jsonObject = chipScatterPlotService.scatterPlotEcharts(chipScatterPlotReqVO);
        return CommonResult.success(jsonObject);
    }



}
