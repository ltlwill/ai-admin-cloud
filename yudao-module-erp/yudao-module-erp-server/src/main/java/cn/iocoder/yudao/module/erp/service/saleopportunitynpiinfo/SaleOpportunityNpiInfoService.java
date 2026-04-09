package cn.iocoder.yudao.module.erp.service.saleopportunitynpiinfo;

import java.util.*;

import cn.iocoder.yudao.module.erp.controller.admin.saleopportunity.vo.SaleOpportunityStatisticsDataVO;
import jakarta.validation.*;
import cn.iocoder.yudao.module.erp.controller.admin.saleopportunitynpiinfo.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.saleopportunitynpiinfo.SaleOpportunityNpiInfoDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;

/**
 * 销售机会项目NPI研发信息 Service 接口
 *
 * @author 星汉管理员
 */
public interface SaleOpportunityNpiInfoService {

    /**
     * 创建销售机会项目NPI研发信息
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createSaleOpportunityNpiInfo(@Valid SaleOpportunityNpiInfoSaveReqVO createReqVO);

    /**
     * 更新销售机会项目NPI研发信息
     *
     * @param updateReqVO 更新信息
     */
    void updateSaleOpportunityNpiInfo(@Valid SaleOpportunityNpiInfoSaveReqVO updateReqVO);

    /**
     * 删除销售机会项目NPI研发信息
     *
     * @param id 编号
     */
    void deleteSaleOpportunityNpiInfo(Long id);

    /**
     * 获得销售机会项目NPI研发信息
     *
     * @param id 编号
     * @return 销售机会项目NPI研发信息
     */
    SaleOpportunityNpiInfoDO getSaleOpportunityNpiInfo(Long id);

    /**
     * 获得销售机会项目NPI研发信息分页
     *
     * @param pageReqVO 分页查询
     * @return 销售机会项目NPI研发信息分页
     */
    PageResult<SaleOpportunityNpiInfoDO> getSaleOpportunityNpiInfoPage(SaleOpportunityNpiInfoPageReqVO pageReqVO);

    /**
     * 发布销售机会项目NPI研发信息
     *
     * @param opportunityId 项目编号
     */
    SaleOpportunityNpiInfoDO publishSaleOpportunityNpiInfo(Long opportunityId,String publishDesc,String npiProjectLevel);

    /**
     * 取消销售机会项目NPI研发信息
     * @param id
     * @return
     */
    SaleOpportunityNpiInfoDO cancelPublishSaleOpportunityNpiInfo(Long id);

    /**
     * 抢单销售机会项目NPI研发信息
     * @param id
     * @return
     */
    SaleOpportunityNpiInfoDO grabSaleOpportunityNpiInfo(Long id);

    /**
     * 取消抢单销售机会项目NPI研发信息
     * @param id
     * @return
     */
    SaleOpportunityNpiInfoDO cancelGrabSaleOpportunityNpiInfo(Long id);

    /**
     * 启动销售机会项目NPI研发
     * @param id
     * @return
     */
    SaleOpportunityNpiInfoDO startSaleOpportunityNpiRd(Long id);

    /**
     * 结束销售机会项目NPI研发
     * @param id
     * @param rdDesc
     * @return
     */
    SaleOpportunityNpiInfoDO endSaleOpportunityNpiRd(Long id, String rdDesc);

    /**
     * 审批销售机会项目NPI下单信息
     * @param id
     * @param pubApproveStatus
     * @param pubApproveComment
     * @return
     */
    SaleOpportunityNpiInfoDO approveSaleOpportunityNpiPubInfo(Long id, Long opportunityId, Integer pubApproveStatus, String pubApproveComment);

    /**
     * 审批销售机会项目NPI研发信息
     * @param id
     * @param opportunityId
     * @param rdApproveStatus
     * @param rdApproveComment
     * @return
     */
    SaleOpportunityNpiInfoDO approveSaleOpportunityNpiRdInfo(Long id, Long opportunityId, Integer rdApproveStatus, String rdApproveComment);

    /**
     * 统计数据
     * @return
     */
    List<SaleOpportunityStatisticsDataVO> statistics();

}