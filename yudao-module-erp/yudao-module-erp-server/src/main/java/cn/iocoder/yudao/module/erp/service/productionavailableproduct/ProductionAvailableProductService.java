package cn.iocoder.yudao.module.erp.service.productionavailableproduct;

import java.util.*;
import jakarta.validation.*;
import cn.iocoder.yudao.module.erp.controller.admin.productionavailableproduct.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.productionavailableproduct.ProductionAvailableProductDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;

/**
 * 生产线可生产产品 Service 接口
 *
 * @author 星汉管理员
 */
public interface ProductionAvailableProductService {

    /**
     * 创建生产线可生产产品
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createProductionAvailableProduct(@Valid ProductionAvailableProductSaveReqVO createReqVO);

    /**
     * 更新生产线可生产产品
     *
     * @param updateReqVO 更新信息
     */
    void updateProductionAvailableProduct(@Valid ProductionAvailableProductSaveReqVO updateReqVO);

    /**
     * 创建或更新
     * @param materialCode
     * @param modelName
     * @param produceLineId
     */
    void createOrUpdate(String materialCode,String modelName,Long produceLineId);

    /**
     * 删除生产线可生产产品
     *
     * @param id 编号
     */
    void deleteProductionAvailableProduct(Long id);

    /**
     * 获得生产线可生产产品
     *
     * @param id 编号
     * @return 生产线可生产产品
     */
    ProductionAvailableProductDO getProductionAvailableProduct(Long id);

    /**
     * 获得生产线可生产产品分页
     *
     * @param pageReqVO 分页查询
     * @return 生产线可生产产品分页
     */
    PageResult<ProductionAvailableProductDO> getProductionAvailableProductPage(ProductionAvailableProductPageReqVO pageReqVO);

    /**
     * 修改状态
     * @param id
     * @param status
     */
    void updateStatus(Long id,Integer status);

     /**
      * @description: 查询可生产产品列表
      * @param:
      * @return:
      * @author xiehuigang
      * @date: 2025/7/2 19:41
      */
    List<ProductionAvailableProductDO> qyProductionAvailableProductDOList();
}