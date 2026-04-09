package cn.iocoder.yudao.module.erp.service.tcas;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.erp.controller.admin.tcas.vo.ChipFailRateReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.tcas.vo.ChipRateReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.tcas.vo.ChipScatterPlotReqVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.tcas.ErpChipFailRecordDO;
import com.alibaba.fastjson.JSONObject;

import java.util.List;

public interface ChipFailRateService {

   void  chipFailRecord(String startTime,String endTime);


    List<ErpChipFailRecordDO> chipFailRate(ChipRateReqVO chipRateReqVO);




    PageResult<ErpChipFailRecordDO> selectRecordPage(ChipRateReqVO chipRateReqVO);



    CommonResult intervalChipFailRecord(String startTime, String endTime);

}
