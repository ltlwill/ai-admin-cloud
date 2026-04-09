package cn.iocoder.yudao.module.erp.service.jindie;

import cn.iocoder.yudao.module.erp.controller.admin.productionplanorder.vo.BackOrderVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.jindie.ProductionOrderStockDO;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.List;

/**
 * @author TianLong Liu
 * @date 2025-11-17 16:43:50
 */
public interface ProductionOrderStockService {

    List<ProductionOrderStockDO> selectListByMaterialCodes(Collection<String> workNoList, Collection<String> materialCodeList);

    /**
     * 通过 entryId 查询剩余出库数量
     * @param entryId
     * @return
     */
    BigDecimal getRemainOutQtyByEntryId(String entryId);

    BigDecimal getSumRemainOutQtyByEntryIds(List<String> entryIds);


    List<BackOrderVO> qryBackOrderByEntryIds(List<String> entryIds);
}
