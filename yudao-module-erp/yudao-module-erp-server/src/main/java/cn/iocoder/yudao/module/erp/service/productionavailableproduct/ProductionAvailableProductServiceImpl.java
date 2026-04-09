package cn.iocoder.yudao.module.erp.service.productionavailableproduct;

import cn.iocoder.yudao.module.erp.dal.dataobject.produceline.ProduceLineDO;
import cn.iocoder.yudao.module.erp.dal.mysql.produceline.ProduceLineMapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import cn.iocoder.yudao.module.erp.controller.admin.productionavailableproduct.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.productionavailableproduct.ProductionAvailableProductDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.erp.dal.mysql.productionavailableproduct.ProductionAvailableProductMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.erp.enums.ErrorCodeConstants.*;

/**
 * 生产线可生产产品 Service 实现类
 *
 * @author 星汉管理员
 */
@Service
@Validated
public class ProductionAvailableProductServiceImpl implements ProductionAvailableProductService {

    @Resource
    private ProductionAvailableProductMapper productionAvailableProductMapper;

    @Resource
    private ProduceLineMapper produceLineMapper;

    @Transactional(rollbackFor = Exception.class)
    @Override
    public Long createProductionAvailableProduct(ProductionAvailableProductSaveReqVO createReqVO) {
        // 插入
        ProductionAvailableProductDO productionAvailableProduct = BeanUtils.toBean(createReqVO, ProductionAvailableProductDO.class);
        productionAvailableProductMapper.insert(productionAvailableProduct);
        // 返回
        return productionAvailableProduct.getId();
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void updateProductionAvailableProduct(ProductionAvailableProductSaveReqVO updateReqVO) {
        // 校验存在
        validateProductionAvailableProductExists(updateReqVO.getId());
        // 更新
        ProductionAvailableProductDO updateObj = BeanUtils.toBean(updateReqVO, ProductionAvailableProductDO.class);
        productionAvailableProductMapper.updateById(updateObj);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void createOrUpdate(String materialCode,String modelName,Long produceLineId){
        Objects.requireNonNull(materialCode,"物料编码不能为空");
        Objects.requireNonNull(produceLineId,"产线不能为空");
        ProduceLineDO produceLineDO = produceLineMapper.selectOne(new LambdaQueryWrapper<ProduceLineDO>().eq(ProduceLineDO::getId, produceLineId));
        if(produceLineDO == null){
            throw new RuntimeException("产线不存在");
        }
        ProductionAvailableProductDO productDO = productionAvailableProductMapper.selectOne(new LambdaQueryWrapper<ProductionAvailableProductDO>()
                .eq(ProductionAvailableProductDO::getMaterialCode, materialCode));
        if(productDO == null){
            productionAvailableProductMapper.insert(ProductionAvailableProductDO.builder()
                    .materialCode(materialCode)
                    .modelName(modelName)
                    .shopFloorId(produceLineDO.getShopFloorId())
                    .produceLineId(produceLineDO.getId())
                    .produceLineCode(produceLineDO.getCode())
                    .build());
        }else {
            productionAvailableProductMapper.updateById(ProductionAvailableProductDO.builder()
                    .id(productDO.getId())
                    .shopFloorId(produceLineDO.getShopFloorId())
                    .produceLineId(produceLineDO.getId())
                    .produceLineCode(produceLineDO.getCode())
                    .build());
        }
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void deleteProductionAvailableProduct(Long id) {
        // 校验存在
        validateProductionAvailableProductExists(id);
        // 删除
        productionAvailableProductMapper.deleteById(id);
    }

    private void validateProductionAvailableProductExists(Long id) {
        if (productionAvailableProductMapper.selectById(id) == null) {
            throw exception(PRODUCTION_AVAILABLE_PRODUCT_NOT_EXISTS);
        }
    }

    @Override
    public ProductionAvailableProductDO getProductionAvailableProduct(Long id) {
        return productionAvailableProductMapper.selectById(id);
    }

    @Override
    public PageResult<ProductionAvailableProductDO> getProductionAvailableProductPage(ProductionAvailableProductPageReqVO pageReqVO) {
        return productionAvailableProductMapper.selectPage(pageReqVO);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void updateStatus(Long id,Integer status){
        validateProductionAvailableProductExists(id);
        productionAvailableProductMapper.updateById(ProductionAvailableProductDO.builder().id(id).status(status).build());
    }


    /**
     * @description: 查出可生产产品
     * @param:
     * @return:
     * @author xiehuigang
     * @date: 2025/7/2 19:34
     */
    @Override
    public List<ProductionAvailableProductDO> qyProductionAvailableProductDOList() {
        List<ProductionAvailableProductDO> productionAvailableProductList = productionAvailableProductMapper.selectList(new LambdaQueryWrapper<ProductionAvailableProductDO>()
                .eq(ProductionAvailableProductDO::getStatus, 0)
                .eq(ProductionAvailableProductDO::getDeleted, 0));
        return productionAvailableProductList;
    }
}