package cn.iocoder.yudao.module.erp.service.saleopportunity;

import java.util.*;

import cn.iocoder.yudao.module.erp.controller.admin.saleopportunity.dto.SaleOpportunityDTO;
import cn.iocoder.yudao.module.erp.dal.dataobject.saleopportunityrdstage.SaleOpportunityRdStageDO;
import jakarta.validation.*;
import cn.iocoder.yudao.module.erp.controller.admin.saleopportunity.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.saleopportunity.SaleOpportunityDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import org.springframework.scheduling.annotation.Async;

/**
 * 销售机会 Service 接口
 *
 * @author 星汉管理员
 */
public interface SaleOpportunityService {

    /**
     * 创建销售机会
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createSaleOpportunity(@Valid SaleOpportunitySaveReqVO createReqVO);

    /**
     * 同步销售机会(开放接口)
     *
     * @param dtoList 创建信息
     * @return 编号
     */
    void sync(@Valid List<SaleOpportunityDTO> dtoList);

    /**
     * 创建销售机会(开放接口)
     *
     * @param dtoList 创建信息
     * @return 编号
     */
    List<SaleOpportunityDO> createOrUpdateSaleOpportunity(@Valid List<SaleOpportunityDTO> dtoList);

    /**
     * 更新销售机会
     *
     * @param updateReqVO 更新信息
     */
    void updateSaleOpportunity(@Valid SaleOpportunitySaveReqVO updateReqVO);

    /**
     * 自动发布
     * @param id
     */
    void autoPublishSaleOpportunity(Long id);

    /**
     *  发布项目
     * @param id
     * @param rdType
     */
    void publishSaleOpportunity(@Valid Long id, Integer rdType,String customSpecModel,String shellName,String projectLevel);

    /**
     * 更新销售机会光学研发状态
     *
     * @param id ID
     * @param opticalRdStatus 光学研发状态
     */
    void updateSaleOpportunityOpticalRdStatus(@Valid Long id,Integer opticalRdStatus);

    /**
     * 更新销售机会机械研发状态
     * @param id  ID
     * @param mechanicalRdStatus 机械研发状态
     */
    void updateSaleOpportunityMechanicalRdStatus(@Valid Long id,Integer mechanicalRdStatus);

    /**
     * 抢项目
     * @param id
     * @param rdType
     */
    SaleOpportunityRdStageDO grabSaleOpportunity(@Valid Long id, Integer rdType);

    /**
     * 取消抢项目
     * @param rdStageId
     * @return
     */
    SaleOpportunityRdStageDO cancelGrabSaleOpportunity(@Valid Long rdStageId);

    /**
     * 终止项目
     * @param id
     */
    SaleOpportunityDO terminateSaleOpportunity(@Valid Long id, String terminationReason);

    /**
     * 根据PLM项目编号终止项目
     * @param code
     * @param terminationReason
     * @return
     */
    SaleOpportunityDO terminateSaleOpportunityByCode(String code, String terminationReason);

    /**
     * 取消终止
     * @param id
     * @return
     */
    SaleOpportunityDO cancelTerminateSaleOpportunity(@Valid Long id);

    /**
     * 根据目编号取消终止
     * @param code
     * @return
     */
    SaleOpportunityDO cancelTerminateSaleOpportunityByCode(String code);

    /**
     * 批量删除销售机会
     * @param codeList
     */
    void deleteSaleOpportunity(@Valid List<String> codeList);

    /**
     * 删除销售机会
     *
     * @param id 编号
     */
    void deleteSaleOpportunity(Long id);

    /**
     * 获得销售机会
     *
     * @param id 编号
     * @return 销售机会
     */
    SaleOpportunityDO getSaleOpportunity(Long id);

    /**
     * 获得销售机会(包含附件)
     *
     * @param id 编号
     * @return 销售机会
     */
    SaleOpportunityRespVO getSaleOpportunityByCustom(Long id);

    /**
     * 获得销售机会分页
     *
     * @param pageReqVO 分页查询
     * @return 销售机会分页
     */
    PageResult<SaleOpportunityDO> getSaleOpportunityPage(SaleOpportunityPageReqVO pageReqVO);

    /**
     * 获得销售机会分页
     *
     * @param pageReqVO 分页查询
     * @return 销售机会分页
     */
    PageResult<SaleOpportunityRespVO> getSaleOpportunityPageByCustom(SaleOpportunityPageReqVO pageReqVO);

    /**
     * 获取大屏统计数据
     * @return
     */
    List<SaleOpportunityDO> getSaleOpportunityStatisticsData();


    List<SaleOpportunityStatisticsDataVO> getSaleOpportunityStatisticsDataVOList();

    Boolean syncSaleOpportunityToPlm(Long id, int syncType);

    void deleteSaleOpportunityToPlmByCodes(List<String> codes);

    Boolean deleteSaleOpportunityToPlm(Long id);

    void compensationSyncToPlmFailProjects();

    void syncNotProcessProjects();

    Boolean syncToPlm(Long id);

}