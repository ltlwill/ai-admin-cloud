package cn.iocoder.yudao.module.erp.service.saleopportunityrdstage;

import java.util.*;
import jakarta.validation.*;
import cn.iocoder.yudao.module.erp.controller.admin.saleopportunityrdstage.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.saleopportunityrdstage.SaleOpportunityRdStageDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;

/**
 * 销售机会项目研发阶段信息 Service 接口
 *
 * @author 星汉管理员
 */
public interface SaleOpportunityRdStageService {

    /**
     * 创建销售机会项目研发阶段信息
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createSaleOpportunityRdStage(@Valid SaleOpportunityRdStageSaveReqVO createReqVO);

    /**
     * 更新销售机会项目研发阶段信息
     *
     * @param updateReqVO 更新信息
     */
    void updateSaleOpportunityRdStage(@Valid SaleOpportunityRdStageSaveReqVO updateReqVO);

    /**
     * 更新销售机会项目研发阶段状态信息(光学)
     * @param opportunityId
     * @param rdStatus
     */
    SaleOpportunityRdStageDO updateSaleOpportunityOpticalRdStageStatus(Long opportunityId, Integer rdStage, Integer rdStatus
            ,String rdDesc,String developerId);

    /**
     * 更新销售机会项目研发阶段状态信息(机械)
     * @param opportunityId
     * @param rdStatus
     */
    SaleOpportunityRdStageDO updateSaleOpportunityMechanicalRdStageStatus(Long opportunityId, Integer rdStage, Integer rdStatus
            ,String rdDesc,String developerId);

    /**
     * 更新销售机会项目研发阶段审核信息(光学)
     * @param opportunityId
     * @param rdStage
     * @param approveStatus
     */
    SaleOpportunityRdStageDO updateSaleOpportunityOpticalRdApproveStatus(Long opportunityId, Integer rdStage, Integer approveStatus
            ,String approveComment,String developerId);

    /**
     * 更新销售机会项目研发阶段审核信息(机械)
     * @param opportunityId
     * @param rdStage
     * @param approveStatus
     */
    SaleOpportunityRdStageDO updateSaleOpportunityMechanicalRdApproveStatus(Long opportunityId, Integer rdStage, Integer approveStatus
            ,String approveComment,String developerId);

    /**
     * 删除销售机会项目研发阶段信息
     *
     * @param id 编号
     */
    void deleteSaleOpportunityRdStage(Long id);

    /**
     * 获得销售机会项目研发阶段信息
     *
     * @param id 编号
     * @return 销售机会项目研发阶段信息
     */
    SaleOpportunityRdStageDO getSaleOpportunityRdStage(Long id);

    /**
     * 获得销售机会项目研发阶段信息分页
     *
     * @param pageReqVO 分页查询
     * @return 销售机会项目研发阶段信息分页
     */
    PageResult<SaleOpportunityRdStageDO> getSaleOpportunityRdStagePage(SaleOpportunityRdStagePageReqVO pageReqVO);

}