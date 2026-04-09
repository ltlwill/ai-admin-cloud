package cn.iocoder.yudao.module.erp.service.tcas;

import cn.iocoder.yudao.module.erp.controller.admin.tcas.vo.ChipScatterPlotReqVO;
import com.alibaba.fastjson.JSONObject;

public interface ChipScatterPlotService {

    JSONObject scatterPlotEcharts(ChipScatterPlotReqVO chipScatterPlotReqVO);

}
