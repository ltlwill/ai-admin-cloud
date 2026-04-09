/**
 * @author TianLong Liu
 * @date 2026-01-12 15:11:49
 * @description
 */

package cn.iocoder.yudao.module.erp.service.saleopportunity;

import java.util.List;

/**
 * @author TianLong Liu
 * @date 2026-01-12 15:11:49
 */
public interface SaleOpportunityAsyncService {

    void syncSaleOpportunityToPlmUseAsync(Long id, int syncType);

    //    @Async
    void deleteSaleOpportunityToPlmByCodesUseAsync(List<String> codes);

    //    @Async
    void deleteSaleOpportunityToPlmUseAsync(Long id);
}
