package cn.iocoder.yudao.module.erp.service.saleopportunitylevel;

import java.util.*;
import jakarta.validation.*;
import cn.iocoder.yudao.module.erp.controller.admin.saleopportunitylevel.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.saleopportunitylevel.SaleOpportunityLevelDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;

/**
 * 项目等级 Service 接口
 *
 * @author 星汉管理员
 */
public interface SaleOpportunityLevelService {

    /**
     * 创建项目等级
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createSaleOpportunityLevel(@Valid SaleOpportunityLevelSaveReqVO createReqVO);

    /**
     * 更新项目等级
     *
     * @param updateReqVO 更新信息
     */
    void updateSaleOpportunityLevel(@Valid SaleOpportunityLevelSaveReqVO updateReqVO);

    /**
     * 更新项目等级状态
     */
    void updateSaleOpportunityLevelStatus(Integer id,Integer status);

    /**
     * 删除项目等级
     *
     * @param id 编号
     */
    void deleteSaleOpportunityLevel(Integer id);

    /**
     * 获得项目等级
     *
     * @param id 编号
     * @return 项目等级
     */
    SaleOpportunityLevelDO getSaleOpportunityLevel(Integer id);

    /**
     * 获得项目等级分页
     *
     * @param pageReqVO 分页查询
     * @return 项目等级分页
     */
    PageResult<SaleOpportunityLevelDO> getSaleOpportunityLevelPage(SaleOpportunityLevelPageReqVO pageReqVO);

}