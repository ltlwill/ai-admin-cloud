package cn.iocoder.yudao.module.erp.service.mes;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.erp.controller.admin.mes.vo.WipSummaryPageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.mes.vo.WipSummaryRespVO;
import cn.iocoder.yudao.module.erp.controller.admin.mes.vo.WorkInProgressProductPageReqVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.mes.WorkInProgressProductDO;
import jakarta.validation.Valid;

import java.util.List;

public interface WorkInProgressProductService {

    PageResult<WorkInProgressProductDO> getWorkInProgressProductPage(WorkInProgressProductPageReqVO pageReqVO);

    List<WorkInProgressProductDO> getSimpleWorkInProgressProductList(WorkInProgressProductPageReqVO pageReqVO);

    /**
     * 汇总在制产品数据
     */
    void summaryWorkInProgressProductData() throws Exception;

     /** 
      * @description: 获取在制品wip信息汇总
      * @param:  
      * @return:  
      * @author xiehuigang
      * @date: 2025/9/18 11:08
      */
     List<WipSummaryRespVO> summaryWip(@Valid WipSummaryPageReqVO pageReqVO);

    /**
     * 修改芯片路数
     * @param pageReqVO
     */
    void editChipChannels(@Valid WipSummaryPageReqVO pageReqVO);
}
