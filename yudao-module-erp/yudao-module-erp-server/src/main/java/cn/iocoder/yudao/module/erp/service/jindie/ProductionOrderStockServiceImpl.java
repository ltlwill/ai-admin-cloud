/**
 * @author TianLong Liu
 * @date 2025-11-19 14:14:36
 * @description
 */

package cn.iocoder.yudao.module.erp.service.jindie;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.module.erp.controller.admin.productionplanorder.vo.BackOrderVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.jindie.ProductionOrderStockDO;
import cn.iocoder.yudao.module.erp.dal.sqlserver.realstock.ProductionOrderStockMapper;
import com.alibaba.nacos.common.utils.StringUtils;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.List;

/**
 * @author TianLong Liu
 * @date 2025-11-19 14:14:36
 */
@Service
public class ProductionOrderStockServiceImpl implements ProductionOrderStockService{

    @Resource
    private ProductionOrderStockMapper productionOrderStockMapper;

    @Override
    public List<ProductionOrderStockDO> selectListByMaterialCodes(Collection<String> workNoList,Collection<String> materialCodeList) {
        return productionOrderStockMapper.selectListByMaterialCodes(workNoList, materialCodeList);
    }

    @Override
    public BigDecimal getRemainOutQtyByEntryId(String entryId){
        if(StringUtils.isBlank(entryId)){
            return null;
        }
        return productionOrderStockMapper.getRemainOutQtyByEntryId(entryId);
    }

    @Override
    public BigDecimal getSumRemainOutQtyByEntryIds(List<String> entryIds){
        if(CollUtil.isEmpty(entryIds)){
            return null;
        }
        return productionOrderStockMapper.getSumRemainOutQtyByEntryIds(entryIds);
    }

    @Override
    public List<BackOrderVO> qryBackOrderByEntryIds(List<String> entryIds) {
        if(CollUtil.isEmpty(entryIds)){
            return null;
        }
        return productionOrderStockMapper.qryBackOrderByEntryIds(entryIds);
    }
}
