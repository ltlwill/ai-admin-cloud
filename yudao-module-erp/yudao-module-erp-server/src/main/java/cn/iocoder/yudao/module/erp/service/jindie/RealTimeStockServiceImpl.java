package cn.iocoder.yudao.module.erp.service.jindie;

import cn.hutool.core.collection.CollectionUtil;
import cn.iocoder.yudao.module.erp.dal.dataobject.jindie.RealTimeStockDO;
import cn.iocoder.yudao.module.erp.dal.sqlserver.realstock.RealTimeStockMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;

/**
 * @author TianLong Liu
 * @date 2025-11-17 16:44:00
 */
@Service
public class RealTimeStockServiceImpl implements RealTimeStockService{

    @Resource
    private RealTimeStockMapper realTimeStockMapper;

    @Override
    public List<RealTimeStockDO> selectListByMaterialCodes(Collection<String> materialCodes){
        if(CollectionUtil.isEmpty(materialCodes)){
            return null;
        }
        return realTimeStockMapper.selectListByMaterialCodes(materialCodes);
    }
}
