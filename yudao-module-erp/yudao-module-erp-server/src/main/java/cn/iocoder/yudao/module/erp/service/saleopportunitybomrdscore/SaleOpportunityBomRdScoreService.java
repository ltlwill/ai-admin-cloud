package cn.iocoder.yudao.module.erp.service.saleopportunitybomrdscore;

import java.util.*;
import jakarta.validation.*;
import cn.iocoder.yudao.module.erp.controller.admin.saleopportunitybomrdscore.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.saleopportunitybomrdscore.SaleOpportunityBomRdScoreDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;

/**
 * 销售机会项目BOM研发积分 Service 接口
 *
 * @author 星汉管理员
 */
public interface SaleOpportunityBomRdScoreService {

    /**
     * 创建销售机会项目BOM研发积分
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createSaleOpportunityBomRdScore(@Valid SaleOpportunityBomRdScoreSaveReqVO createReqVO);

    /**
     * 创建或更新销售机会项目BOM研发积分
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    SaleOpportunityBomRdScoreDO createOrUpdateSaleOpportunityBomRdScore(@Valid SaleOpportunityBomRdScoreSaveReqVO createReqVO);

    /**
     * 更新销售机会项目BOM研发积分
     *
     * @param updateReqVO 更新信息
     */
    void updateSaleOpportunityBomRdScore(@Valid SaleOpportunityBomRdScoreSaveReqVO updateReqVO);

    /**
     * 删除销售机会项目BOM研发积分
     *
     * @param id 编号
     */
    void deleteSaleOpportunityBomRdScore(Long id);

    /**
     * 获得销售机会项目BOM研发积分
     *
     * @param id 编号
     * @return 销售机会项目BOM研发积分
     */
    SaleOpportunityBomRdScoreDO getSaleOpportunityBomRdScore(Long id);

    /**
     * 获得销售机会项目BOM研发积分
     *
     * @param userId 用户ID
     * @param fullMonth 完整月份(如2025-09)
     * @return 销售机会项目BOM研发积分
     */
    SaleOpportunityBomRdScoreDO getSaleOpportunityBomRdScoreByUserIdAndFullMonth(String userId,String fullMonth);

    /**
     * 获得销售机会项目BOM研发积分分页
     *
     * @param pageReqVO 分页查询
     * @return 销售机会项目BOM研发积分分页
     */
    PageResult<SaleOpportunityBomRdScoreDO> getSaleOpportunityBomRdScorePage(SaleOpportunityBomRdScorePageReqVO pageReqVO);

}