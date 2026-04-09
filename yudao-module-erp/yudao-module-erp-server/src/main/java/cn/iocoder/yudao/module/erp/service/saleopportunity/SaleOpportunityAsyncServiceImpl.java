/**
 * @author TianLong Liu
 * @date 2026-01-12 15:12:17
 * @description
 */

package cn.iocoder.yudao.module.erp.service.saleopportunity;

import cn.iocoder.yudao.framework.common.util.spring.SpringUtils;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author TianLong Liu
 * @date 2026-01-12 15:12:17
 */
@Service
@Async
public class SaleOpportunityAsyncServiceImpl implements SaleOpportunityAsyncService{

    @Override
    public void syncSaleOpportunityToPlmUseAsync(Long id, int syncType){
        SpringUtils.getBean(SaleOpportunityService.class).syncSaleOpportunityToPlm(id, syncType);
    }

    @Override
    public void deleteSaleOpportunityToPlmByCodesUseAsync(List<String> codes){
        SpringUtils.getBean(SaleOpportunityService.class).deleteSaleOpportunityToPlmByCodes(codes);
    }

    @Override
    public void deleteSaleOpportunityToPlmUseAsync(Long id){
        SpringUtils.getBean(SaleOpportunityService.class).deleteSaleOpportunityToPlm(id);
    }
}
