package cn.iocoder.yudao.module.erp.service.productionplanorderkit;

import java.util.*;
import jakarta.validation.*;
import cn.iocoder.yudao.module.erp.controller.admin.productionplanorderkit.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.productionplanorderkit.ProductionPlanOrderKitDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;

/**
 * 生产计划单齐套 Service 接口
 *
 * @author 星汉管理员
 */
public interface ProductionPlanOrderKitService {

    /**
     * 创建生产计划单齐套
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createProductionPlanOrderKit(@Valid ProductionPlanOrderKitSaveReqVO createReqVO);

    /**
     * 批量创建生产计划单齐套
     * @param createReqVOList
     * @param planOrderId
     */
    void createOrUpdateProductionPlanOrderKitList(List<ProductionPlanOrderKitSaveReqVO> createReqVOList,Long planOrderId);

    /**
     * 更新生产计划单齐套
     *
     * @param updateReqVO 更新信息
     */
    void updateProductionPlanOrderKit(@Valid ProductionPlanOrderKitSaveReqVO updateReqVO);

    /**
     * 删除生产计划单齐套
     *
     * @param id 编号
     */
    void deleteProductionPlanOrderKit(Long id);

    /**
     * 获得生产计划单齐套
     *
     * @param id 编号
     * @return 生产计划单齐套
     */
    ProductionPlanOrderKitDO getProductionPlanOrderKit(Long id);

    /**
     * 获得生产计划单齐套列表
     * @param planOrderId
     * @return
     */
    List<ProductionPlanOrderKitDO> getProductionPlanOrderKitList(Long planOrderId);

    /**
     * 获得生产计划单齐套分页
     *
     * @param pageReqVO 分页查询
     * @return 生产计划单齐套分页
     */
    PageResult<ProductionPlanOrderKitDO> getProductionPlanOrderKitPage(ProductionPlanOrderKitPageReqVO pageReqVO);

}