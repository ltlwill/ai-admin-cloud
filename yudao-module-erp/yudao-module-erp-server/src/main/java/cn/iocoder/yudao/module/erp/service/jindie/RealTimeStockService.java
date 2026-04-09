package cn.iocoder.yudao.module.erp.service.jindie;

import cn.iocoder.yudao.module.erp.dal.dataobject.jindie.RealTimeStockDO;

import java.util.Collection;
import java.util.List;

/**
 * @author TianLong Liu
 * @date 2025-11-17 16:43:50
 */
public interface RealTimeStockService {

    List<RealTimeStockDO> selectListByMaterialCodes(Collection<String> materialCodes);
}
