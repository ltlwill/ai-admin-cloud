package cn.iocoder.yudao.module.erp.service.productionplanorderkit;

import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.erp.dal.dataobject.productionplanorder.ProductionPlanOrderDO;
import cn.iocoder.yudao.module.erp.dal.mysql.productionplanorder.ProductionPlanOrderMapper;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import cn.iocoder.yudao.module.erp.controller.admin.productionplanorderkit.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.productionplanorderkit.ProductionPlanOrderKitDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.erp.dal.mysql.productionplanorderkit.ProductionPlanOrderKitMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.erp.enums.ErrorCodeConstants.*;

/**
 * 生产计划单齐套 Service 实现类
 *
 * @author 星汉管理员
 */
@Service
@Validated
public class ProductionPlanOrderKitServiceImpl implements ProductionPlanOrderKitService {

    @Resource
    private ProductionPlanOrderKitMapper productionPlanOrderKitMapper;

    @Resource
    private ProductionPlanOrderMapper productionPlanOrderMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createProductionPlanOrderKit(ProductionPlanOrderKitSaveReqVO createReqVO) {
        // 插入
        ProductionPlanOrderKitDO productionPlanOrderKit = BeanUtils.toBean(createReqVO, ProductionPlanOrderKitDO.class);
        productionPlanOrderKitMapper.insert(productionPlanOrderKit);
        // 返回
        return productionPlanOrderKit.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void createOrUpdateProductionPlanOrderKitList(List<ProductionPlanOrderKitSaveReqVO> createReqVOList,Long planOrderId){
        Objects.requireNonNull(planOrderId,"计划单ID不能为空");
        ProductionPlanOrderDO planOrder = productionPlanOrderMapper.selectById(planOrderId);
        if(null == planOrder){
            throw exception(PRODUCTION_PLAN_ORDER_NOT_EXISTS);
        }
        productionPlanOrderKitMapper.delete(new LambdaQueryWrapperX<ProductionPlanOrderKitDO>()
                .eq(ProductionPlanOrderKitDO::getPlanOrderId, planOrderId));
        if(CollectionUtils.isEmpty(createReqVOList)){
           return;
        }
        List<ProductionPlanOrderKitDO> kitDoList = new ArrayList<>();
        createReqVOList.forEach(item -> {
            ProductionPlanOrderKitDO kitDO = ProductionPlanOrderKitDO.builder()
                    .planOrderId(planOrderId)
                    .productionPlanNo(planOrder.getProductionPlanNo())
                    .orderNo(planOrder.getOrderNo())
                    .materialCode(planOrder.getMaterialCode())
                    .materialName(planOrder.getMaterialName())
                    .specModel(planOrder.getSpecModel())
                    .kittedQty(item.getKittedQty())
                    .kittedTime(item.getKittedTime())
                    .build();
            kitDoList.add(kitDO);
        });
        productionPlanOrderKitMapper.insertBatch(kitDoList);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateProductionPlanOrderKit(ProductionPlanOrderKitSaveReqVO updateReqVO) {
        // 校验存在
        validateProductionPlanOrderKitExists(updateReqVO.getId());
        // 更新
        ProductionPlanOrderKitDO updateObj = BeanUtils.toBean(updateReqVO, ProductionPlanOrderKitDO.class);
        productionPlanOrderKitMapper.updateById(updateObj);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteProductionPlanOrderKit(Long id) {
        // 校验存在
        validateProductionPlanOrderKitExists(id);
        // 删除
        productionPlanOrderKitMapper.deleteById(id);
    }

    private void validateProductionPlanOrderKitExists(Long id) {
        if (productionPlanOrderKitMapper.selectById(id) == null) {
            throw exception(PRODUCTION_PLAN_ORDER_KIT_NOT_EXISTS);
        }
    }

    @Override
    public ProductionPlanOrderKitDO getProductionPlanOrderKit(Long id) {
        return productionPlanOrderKitMapper.selectById(id);
    }

    @Override
    public List<ProductionPlanOrderKitDO> getProductionPlanOrderKitList(Long planOrderId){
        return productionPlanOrderKitMapper.selectList(new LambdaQueryWrapperX<ProductionPlanOrderKitDO>()
                .eq(ProductionPlanOrderKitDO::getPlanOrderId, planOrderId)
                .orderByAsc(ProductionPlanOrderKitDO::getKittedTime));
    }

    @Override
    public PageResult<ProductionPlanOrderKitDO> getProductionPlanOrderKitPage(ProductionPlanOrderKitPageReqVO pageReqVO) {
        return productionPlanOrderKitMapper.selectPage(pageReqVO);
    }

}