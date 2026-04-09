package cn.iocoder.yudao.module.erp.service.productionbom;

import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import cn.iocoder.yudao.module.erp.controller.admin.productionbom.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.productionbom.ProductionBomDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.erp.dal.mysql.productionbom.ProductionBomMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.erp.enums.ErrorCodeConstants.*;

/**
 * 生产用料清单 Service 实现类
 *
 * @author 星汉管理员
 */
@Service
@Validated
public class ProductionBomServiceImpl implements ProductionBomService {

    @Resource
    private ProductionBomMapper productionBomMapper;

    @Override
    public Integer createProductionBom(ProductionBomSaveReqVO createReqVO) {
        // 插入
        ProductionBomDO productionBom = BeanUtils.toBean(createReqVO, ProductionBomDO.class);
        productionBomMapper.insert(productionBom);
        // 返回
        return productionBom.getId();
    }

    @Override
    public void updateProductionBom(ProductionBomSaveReqVO updateReqVO) {
        // 校验存在
        validateProductionBomExists(updateReqVO.getId());
        // 更新
        ProductionBomDO updateObj = BeanUtils.toBean(updateReqVO, ProductionBomDO.class);
        productionBomMapper.updateById(updateObj);
    }

    @Override
    public void deleteProductionBom(Integer id) {
        // 校验存在
        validateProductionBomExists(id);
        // 删除
        productionBomMapper.deleteById(id);
    }

    private void validateProductionBomExists(Integer id) {
        if (productionBomMapper.selectById(id) == null) {
            throw exception(PRODUCTION_BOM_NOT_EXISTS);
        }
    }

    @Override
    public ProductionBomDO getProductionBom(Integer id) {
        return productionBomMapper.selectById(id);
    }

    @Override
    public PageResult<ProductionBomDO> getProductionBomPage(ProductionBomPageReqVO pageReqVO) {
        return productionBomMapper.selectPage(pageReqVO);
    }

}