package cn.iocoder.yudao.module.erp.service.sale;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.date.ChinaTimeUtils;
import cn.iocoder.yudao.framework.common.util.number.MoneyUtils;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.dict.core.DictFrameworkUtils;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.erp.controller.admin.sale.dto.order.ErpSaleOrderDTO;
import cn.iocoder.yudao.module.erp.controller.admin.sale.vo.order.ErpSaleOrderPageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.sale.vo.order.ErpSaleOrderSaveReqVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.jindie.MaterialLibraryDO;
import cn.iocoder.yudao.module.erp.dal.dataobject.producelineshelltype.ProduceLineShellTypeDO;
import cn.iocoder.yudao.module.erp.dal.dataobject.product.ErpProductDO;
import cn.iocoder.yudao.module.erp.dal.dataobject.productionavailableproduct.ProductionAvailableProductDO;
import cn.iocoder.yudao.module.erp.dal.dataobject.productionplanorder.ProductionPlanOrderDO;
import cn.iocoder.yudao.module.erp.dal.dataobject.sale.ErpSaleOrderDO;
import cn.iocoder.yudao.module.erp.dal.dataobject.sale.ErpSaleOrderItemDO;
import cn.iocoder.yudao.module.erp.dal.mysql.producelineshelltype.ProduceLineShellTypeMapper;
import cn.iocoder.yudao.module.erp.dal.mysql.product.ErpProductMapper;
import cn.iocoder.yudao.module.erp.dal.mysql.productionavailableproduct.ProductionAvailableProductMapper;
import cn.iocoder.yudao.module.erp.dal.mysql.productionplanorder.ProductionPlanOrderMapper;
import cn.iocoder.yudao.module.erp.dal.mysql.sale.ErpSaleOrderItemMapper;
import cn.iocoder.yudao.module.erp.dal.mysql.sale.ErpSaleOrderMapper;
import cn.iocoder.yudao.module.erp.dal.redis.no.ErpNoRedisDAO;
import cn.iocoder.yudao.module.erp.enums.DictTypeConstants;
import cn.iocoder.yudao.module.erp.enums.ErpAuditStatus;
import cn.iocoder.yudao.module.erp.service.finance.ErpAccountService;
import cn.iocoder.yudao.module.erp.service.jindie.MaterialLibraryService;
import cn.iocoder.yudao.module.erp.service.product.ErpProductService;
import cn.iocoder.yudao.module.erp.utils.MaterialUtils;
import cn.iocoder.yudao.module.system.api.user.AdminUserApi;
import com.baomidou.dynamic.datasource.annotation.DSTransactional;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.*;
import static cn.iocoder.yudao.module.erp.enums.ErrorCodeConstants.*;

// TODO 芋艿：记录操作日志

/**
 * ERP 销售订单 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
public class ErpSaleOrderServiceImpl implements ErpSaleOrderService {

    private final static String SHELL_TYPE_KEYWORDS = "壳体";
    @Resource
    private ErpSaleOrderMapper erpSaleOrderMapper;
    @Resource
    private ErpSaleOrderItemMapper saleOrderItemMapper;
    @Resource
    private ProductionPlanOrderMapper productionPlanOrderMapper;
    @Resource
    private ProductionAvailableProductMapper productionAvailableProductMapper;
    @Resource
    private ProduceLineShellTypeMapper produceLineShellTypeMapper;
    @Resource
    private ErpProductMapper productMapper;

    @Resource
    private ErpNoRedisDAO noRedisDAO;

    @Resource
    private ErpProductService productService;
    @Resource
    private ErpCustomerService customerService;
    @Resource
    private ErpAccountService accountService;
    @Resource
    private MaterialLibraryService materialLibraryService;

    @Resource
    private AdminUserApi adminUserApi;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createSaleOrder(ErpSaleOrderSaveReqVO createReqVO) {
        // 1.1 校验订单项的有效性
        List<ErpSaleOrderItemDO> saleOrderItems = validateSaleOrderItems(createReqVO.getItems());
        // 1.2 校验客户
        customerService.validateCustomer(createReqVO.getCustomerId());
        // 1.3 校验结算账户
        if (createReqVO.getAccountId() != null) {
            accountService.validateAccount(createReqVO.getAccountId());
        }
        // 1.4 校验销售人员
        if (createReqVO.getSaleUserId() != null) {
            adminUserApi.validateUser(createReqVO.getSaleUserId());
        }
        // 1.5 生成订单号，并校验唯一性
        String no = noRedisDAO.generate(ErpNoRedisDAO.SALE_ORDER_NO_PREFIX);
        if (erpSaleOrderMapper.selectByNo(no) != null) {
            throw exception(SALE_ORDER_NO_EXISTS);
        }

        // 2.1 插入订单
        ErpSaleOrderDO saleOrder = BeanUtils.toBean(createReqVO, ErpSaleOrderDO.class, in -> in
                .setNo(no).setStatus(ErpAuditStatus.PROCESS.getStatus()));
        calculateTotalPrice(saleOrder, saleOrderItems);
        erpSaleOrderMapper.insert(saleOrder);
        // 2.2 插入订单项
        saleOrderItems.forEach(o -> o.setOrderId(saleOrder.getId()));
        saleOrderItemMapper.insertBatch(saleOrderItems);
        return saleOrder.getId();
    }

    @Override
    @DSTransactional(rollbackFor = Exception.class)
    public void createOrUpdateSaleOrder(List<ErpSaleOrderDTO> list){
        if(CollectionUtils.isEmpty(list)){
            throw new RuntimeException("数据为空");
        }
        List<ErpSaleOrderDO> saleOrderList = BeanUtils.toBean(list, ErpSaleOrderDO.class);
        saleOrderList.forEach(saleOrderDO -> {
            List<ErpSaleOrderDO> findList = erpSaleOrderMapper.selectList(buildErpSaleOrderDOQueryWrapper(saleOrderDO));
            if(findList == null || findList.size() == 0){
                erpSaleOrderMapper.insert(saleOrderDO);
                productionPlanOrderMapper.insert(convert2ProductionPlanOrderDO(saleOrderDO, true));
            }else {
                erpSaleOrderMapper.update(saleOrderDO, buildErpSaleOrderDOQueryWrapper(saleOrderDO));
                saleOrderDO.setId(findList.get(0).getId());
                productionPlanOrderMapper.update(convert2ProductionPlanOrderDO(saleOrderDO, false),
                        new LambdaQueryWrapperX<ProductionPlanOrderDO>()
                                .eq(ProductionPlanOrderDO::getOrderNo, saleOrderDO.getNo())
                                .eq(ProductionPlanOrderDO::getMaterialCode, saleOrderDO.getMaterialCode())
//                                .eq(ProductionPlanOrderDO::getRequestedDeliveryDate, saleOrderDO.getRequestedDeliveryDate()));
                                .eq(ProductionPlanOrderDO::getRequestedGoodDate, saleOrderDO.getRequestedGoodDate()));
            }
        });
    }

    private ProductionPlanOrderDO convert2ProductionPlanOrderDO(ErpSaleOrderDO orderDO, boolean isNew){
        ProductionPlanOrderDO ppoDo = BeanUtils.toBean(orderDO, ProductionPlanOrderDO.class);
        ppoDo.setId(null);
        if(isNew) {
            ppoDo.setSerialNo(orderDO.getId() + "_" + System.nanoTime());
        }
        ppoDo.setOrderNo(orderDO.getNo());
        if(StringUtils.isNotBlank(orderDO.getMaterialCode())){
            MaterialLibraryDO mlDo = materialLibraryService.getOneByMaterialCode(orderDO.getMaterialCode());
            ErpProductDO productDO = productMapper.selectFirstOne(new LambdaQueryWrapperX<ErpProductDO>().eq(ErpProductDO::getMaterialCode, orderDO.getMaterialCode()));
            if(mlDo != null){
                final String materialName = mlDo.getMaterialName();
                String shellType = StringUtils.isBlank(mlDo.getShellType()) ? null : (mlDo.getShellType().contains(SHELL_TYPE_KEYWORDS)
                        ? mlDo.getShellType().replace(SHELL_TYPE_KEYWORDS, "").trim() : mlDo.getShellType().trim());
                if(StringUtils.isBlank(shellType)){
                    shellType = MaterialUtils.extractShellTypeFromMaterialName(materialName);
                }
                Integer chipChannels = StringUtils.isBlank(mlDo.getChipChannels()) ? null : Integer.parseInt(mlDo.getChipChannels());
                if(chipChannels == null || chipChannels == 0){
                    chipChannels = MaterialUtils.extractChipChannelsFromMaterialName(materialName);
                }
                if(productDO == null){
                    productDO = ErpProductDO.builder()
                            .materialCode(mlDo.getMaterialCode())
                            .materialName(materialName)
                            .shellType(shellType)
                            .specModel(mlDo.getSpecModel())
                            .chipChannels(chipChannels)
                            .build();
                    productMapper.insert(productDO);
                }else{
                    productDO.setShellType(StringUtils.isBlank(shellType) ? productDO.getShellType() : shellType);
                    productDO.setSpecModel(StringUtils.isBlank(mlDo.getSpecModel()) ? productDO.getSpecModel() : mlDo.getSpecModel());
                    productDO.setChipChannels(chipChannels == null ? productDO.getChipChannels() : chipChannels);
                    productMapper.updateById(productDO);
                }
            }
            if(productDO != null && StringUtils.isNotBlank(productDO.getShellType())) {
                String shellType = productDO.getShellType().contains("-") ? productDO.getShellType().split("-")[0].trim() : productDO.getShellType();
                ProduceLineShellTypeDO pst = produceLineShellTypeMapper.selectFirstOne(new LambdaQueryWrapperX<ProduceLineShellTypeDO>()
                        .eq(ProduceLineShellTypeDO::getShellType, shellType.trim()));
                if (pst != null) {
                    ppoDo.setWorkshopId(pst.getWorkShopId());
                    ppoDo.setProduceLineId(pst.getProduceLineId());
                }
            }
        }
//        if(isLessOrEqThanNowPlusMinSchedulePeriodDate(ppoDo.getRequestedDeliveryDate())){
//        if(isLessOrEqThanNowPlusMinSchedulePeriodDate(ppoDo.getRequestedGoodDate())){
//            ppoDo.setOrderStatus(ProductionPlanOrderDO.OrderStatus.COMPLETED);
//        }
        return ppoDo;
    }

    private boolean isLessOrEqThanNowPlusMinSchedulePeriodDate(String deliveryDateStr){
        int minSchedulePeriod = ProductionPlanOrderDO.DEFAULT_PLAN_ORDER_MIN_SCHEDULE_PERIOD;
        String dictVal = DictFrameworkUtils.parseDictDataValue(DictTypeConstants.ERP_PLAN_ORDER_MIN_SCHEDULE_PERIOD,"days");
        if(StringUtils.isNotBlank(dictVal)){
            minSchedulePeriod = Integer.parseInt(dictVal);
        }
        LocalDate date = ChinaTimeUtils.getCurrentChinaDate().plusDays(minSchedulePeriod);
        LocalDate deliveryDate = StringUtils.isBlank(deliveryDateStr) ? null : LocalDate.parse(deliveryDateStr);
        return deliveryDate == null || deliveryDate.isBefore(date) || deliveryDate.isEqual(date);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void createSaleOrders(@Valid List<ErpSaleOrderDTO> list){
        if(CollectionUtils.isEmpty(list)){
            throw new RuntimeException("数据为空");
        }
        List<ErpSaleOrderDO> saleOrderList = BeanUtils.toBean(list, ErpSaleOrderDO.class);
//        erpSaleOrderMapper.insertBatch(saleOrderList);
        for (ErpSaleOrderDO erpSaleOrderDO : saleOrderList) {
            erpSaleOrderMapper.insert(erpSaleOrderDO);
            productionPlanOrderMapper.insert(convert2ProductionPlanOrderDO(erpSaleOrderDO, true));
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateSaleOrders(@Valid List<ErpSaleOrderDTO> list){
        if(CollectionUtils.isEmpty(list)){
            throw new RuntimeException("数据为空");
        }
        List<ErpSaleOrderDO> saleOrderList = BeanUtils.toBean(list, ErpSaleOrderDO.class);
        saleOrderList.forEach(saleOrderDO -> {
            List<ErpSaleOrderDO> findList = erpSaleOrderMapper.selectList(buildErpSaleOrderDOQueryWrapper(saleOrderDO));
            if(CollectionUtils.isNotEmpty(findList)) {
                erpSaleOrderMapper.update(saleOrderDO, buildErpSaleOrderDOQueryWrapper(saleOrderDO));
                saleOrderDO.setId(findList.get(0).getId());
                productionPlanOrderMapper.update(convert2ProductionPlanOrderDO(saleOrderDO, false),
                        new LambdaQueryWrapperX<ProductionPlanOrderDO>()
                                .eq(ProductionPlanOrderDO::getOrderNo, saleOrderDO.getNo())
                                .eq(ProductionPlanOrderDO::getMaterialCode, saleOrderDO.getMaterialCode())
//                                .eq(ProductionPlanOrderDO::getRequestedDeliveryDate, saleOrderDO.getRequestedDeliveryDate()));
                                .eq(ProductionPlanOrderDO::getRequestedGoodDate, saleOrderDO.getRequestedGoodDate()));
            }
        });
    }

    private LambdaQueryWrapperX<ErpSaleOrderDO> buildErpSaleOrderDOQueryWrapper(ErpSaleOrderDO saleOrderDO) {
        return new LambdaQueryWrapperX<ErpSaleOrderDO>()
                .eq(ErpSaleOrderDO::getNo, saleOrderDO.getNo())
                .eq(ErpSaleOrderDO::getMaterialCode, saleOrderDO.getMaterialCode())
//                .eq(ErpSaleOrderDO::getRequestedDeliveryDate, saleOrderDO.getRequestedDeliveryDate());
                .eq(ErpSaleOrderDO::getRequestedGoodDate, saleOrderDO.getRequestedGoodDate());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteByNoList(List<String> noList){
        if(CollectionUtils.isEmpty(noList)){
            throw new RuntimeException("数据为空");
        }
        List<ErpSaleOrderDO> doList = erpSaleOrderMapper.selectList(new LambdaQueryWrapperX<ErpSaleOrderDO>()
                .eq(ErpSaleOrderDO::getNo, noList));
        if(CollectionUtils.isNotEmpty(doList)){
            noList.forEach(no -> erpSaleOrderMapper.delete(ErpSaleOrderDO::getNo, no));
            for (ErpSaleOrderDO erpSaleOrderDO : doList){
                productionPlanOrderMapper.delete(new LambdaQueryWrapperX<ProductionPlanOrderDO>()
                        .eq(ProductionPlanOrderDO::getSerialNo, erpSaleOrderDO.getId() + ""));
            }
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateSaleOrder(ErpSaleOrderSaveReqVO updateReqVO) {
        // 1.1 校验存在
        ErpSaleOrderDO saleOrder = validateSaleOrderExists(updateReqVO.getId());
        if (ErpAuditStatus.APPROVE.getStatus().equals(saleOrder.getStatus())) {
            throw exception(SALE_ORDER_UPDATE_FAIL_APPROVE, saleOrder.getNo());
        }
        // 1.2 校验客户
        customerService.validateCustomer(updateReqVO.getCustomerId());
        // 1.3 校验结算账户
        if (updateReqVO.getAccountId() != null) {
            accountService.validateAccount(updateReqVO.getAccountId());
        }
        // 1.4 校验销售人员
        if (updateReqVO.getSaleUserId() != null) {
            adminUserApi.validateUser(updateReqVO.getSaleUserId());
        }
        // 1.5 校验订单项的有效性
        List<ErpSaleOrderItemDO> saleOrderItems = validateSaleOrderItems(updateReqVO.getItems());

        // 2.1 更新订单
        ErpSaleOrderDO updateObj = BeanUtils.toBean(updateReqVO, ErpSaleOrderDO.class);
        calculateTotalPrice(updateObj, saleOrderItems);
        erpSaleOrderMapper.updateById(updateObj);
        // 2.2 更新订单项
        updateSaleOrderItemList(updateReqVO.getId(), saleOrderItems);
    }

    private void calculateTotalPrice(ErpSaleOrderDO saleOrder, List<ErpSaleOrderItemDO> saleOrderItems) {
        saleOrder.setTotalCount(getSumValue(saleOrderItems, ErpSaleOrderItemDO::getCount, BigDecimal::add));
        saleOrder.setTotalProductPrice(getSumValue(saleOrderItems, ErpSaleOrderItemDO::getTotalPrice, BigDecimal::add, BigDecimal.ZERO));
        saleOrder.setTotalTaxPrice(getSumValue(saleOrderItems, ErpSaleOrderItemDO::getTaxPrice, BigDecimal::add, BigDecimal.ZERO));
        saleOrder.setTotalPrice(saleOrder.getTotalProductPrice().add(saleOrder.getTotalTaxPrice()));
        // 计算优惠价格
        if (saleOrder.getDiscountPercent() == null) {
            saleOrder.setDiscountPercent(BigDecimal.ZERO);
        }
        saleOrder.setDiscountPrice(MoneyUtils.priceMultiplyPercent(saleOrder.getTotalPrice(), saleOrder.getDiscountPercent()));
        saleOrder.setTotalPrice(saleOrder.getTotalPrice().subtract(saleOrder.getDiscountPrice()));
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateSaleOrderStatus(Long id, Integer status) {
        boolean approve = ErpAuditStatus.APPROVE.getStatus().equals(status);
        // 1.1 校验存在
        ErpSaleOrderDO saleOrder = validateSaleOrderExists(id);
        // 1.2 校验状态
        if (saleOrder.getStatus().equals(status)) {
            throw exception(approve ? SALE_ORDER_APPROVE_FAIL : SALE_ORDER_PROCESS_FAIL);
        }
        // 1.3 存在销售出库单，无法反审核
        if (!approve && saleOrder.getOutCount().compareTo(BigDecimal.ZERO) > 0) {
            throw exception(SALE_ORDER_PROCESS_FAIL_EXISTS_OUT);
        }
        // 1.4 存在销售退货单，无法反审核
        if (!approve && saleOrder.getReturnCount().compareTo(BigDecimal.ZERO) > 0) {
            throw exception(SALE_ORDER_PROCESS_FAIL_EXISTS_RETURN);
        }

        // 2. 更新状态
        int updateCount = erpSaleOrderMapper.updateByIdAndStatus(id, saleOrder.getStatus(),
                new ErpSaleOrderDO().setStatus(status));
        if (updateCount == 0) {
            throw exception(approve ? SALE_ORDER_APPROVE_FAIL : SALE_ORDER_PROCESS_FAIL);
        }
    }

    private List<ErpSaleOrderItemDO> validateSaleOrderItems(List<ErpSaleOrderSaveReqVO.Item> list) {
        // 1. 校验产品存在
        List<ErpProductDO> productList = productService.validProductList(
                convertSet(list, ErpSaleOrderSaveReqVO.Item::getProductId));
        Map<Long, ErpProductDO> productMap = convertMap(productList, ErpProductDO::getId);
        // 2. 转化为 ErpSaleOrderItemDO 列表
        return convertList(list, o -> BeanUtils.toBean(o, ErpSaleOrderItemDO.class, item -> {
            item.setProductUnitId(productMap.get(item.getProductId()).getUnitId());
            item.setTotalPrice(MoneyUtils.priceMultiply(item.getProductPrice(), item.getCount()));
            if (item.getTotalPrice() == null) {
                return;
            }
            if (item.getTaxPercent() != null) {
                item.setTaxPrice(MoneyUtils.priceMultiplyPercent(item.getTotalPrice(), item.getTaxPercent()));
            }
        }));
    }

    private void updateSaleOrderItemList(Long id, List<ErpSaleOrderItemDO> newList) {
        // 第一步，对比新老数据，获得添加、修改、删除的列表
        List<ErpSaleOrderItemDO> oldList = saleOrderItemMapper.selectListByOrderId(id);
        List<List<ErpSaleOrderItemDO>> diffList = diffList(oldList, newList, // id 不同，就认为是不同的记录
                (oldVal, newVal) -> oldVal.getId().equals(newVal.getId()));

        // 第二步，批量添加、修改、删除
        if (CollUtil.isNotEmpty(diffList.get(0))) {
            diffList.get(0).forEach(o -> o.setOrderId(id));
            saleOrderItemMapper.insertBatch(diffList.get(0));
        }
        if (CollUtil.isNotEmpty(diffList.get(1))) {
            saleOrderItemMapper.updateBatch(diffList.get(1));
        }
        if (CollUtil.isNotEmpty(diffList.get(2))) {
            saleOrderItemMapper.deleteBatchIds(convertList(diffList.get(2), ErpSaleOrderItemDO::getId));
        }
    }

    @Override
    public void updateSaleOrderOutCount(Long id, Map<Long, BigDecimal> outCountMap) {
        List<ErpSaleOrderItemDO> orderItems = saleOrderItemMapper.selectListByOrderId(id);
        // 1. 更新每个销售订单项
        orderItems.forEach(item -> {
            BigDecimal outCount = outCountMap.getOrDefault(item.getId(), BigDecimal.ZERO);
            if (item.getOutCount().equals(outCount)) {
                return;
            }
            if (outCount.compareTo(item.getCount()) > 0) {
                throw exception(SALE_ORDER_ITEM_OUT_FAIL_PRODUCT_EXCEED,
                        productService.getProduct(item.getProductId()).getName(), item.getCount());
            }
            saleOrderItemMapper.updateById(new ErpSaleOrderItemDO().setId(item.getId()).setOutCount(outCount));
        });
        // 2. 更新销售订单
        BigDecimal totalOutCount = getSumValue(outCountMap.values(), value -> value, BigDecimal::add, BigDecimal.ZERO);
        erpSaleOrderMapper.updateById(new ErpSaleOrderDO().setId(id).setOutCount(totalOutCount));
    }

    @Override
    public void updateSaleOrderReturnCount(Long orderId, Map<Long, BigDecimal> returnCountMap) {
        List<ErpSaleOrderItemDO> orderItems = saleOrderItemMapper.selectListByOrderId(orderId);
        // 1. 更新每个销售订单项
        orderItems.forEach(item -> {
            BigDecimal returnCount = returnCountMap.getOrDefault(item.getId(), BigDecimal.ZERO);
            if (item.getReturnCount().equals(returnCount)) {
                return;
            }
            if (returnCount.compareTo(item.getOutCount()) > 0) {
                throw exception(SALE_ORDER_ITEM_RETURN_FAIL_OUT_EXCEED,
                        productService.getProduct(item.getProductId()).getName(), item.getOutCount());
            }
            saleOrderItemMapper.updateById(new ErpSaleOrderItemDO().setId(item.getId()).setReturnCount(returnCount));
        });
        // 2. 更新销售订单
        BigDecimal totalReturnCount = getSumValue(returnCountMap.values(), value -> value, BigDecimal::add, BigDecimal.ZERO);
        erpSaleOrderMapper.updateById(new ErpSaleOrderDO().setId(orderId).setReturnCount(totalReturnCount));
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteSaleOrder(List<Long> ids) {
        // 1. 校验不处于已审批
        List<ErpSaleOrderDO> saleOrders = erpSaleOrderMapper.selectBatchIds(ids);
        if (CollUtil.isEmpty(saleOrders)) {
            return;
        }
        saleOrders.forEach(saleOrder -> {
            if (ErpAuditStatus.APPROVE.getStatus().equals(saleOrder.getStatus())) {
                throw exception(SALE_ORDER_DELETE_FAIL_APPROVE, saleOrder.getNo());
            }
        });

        // 2. 遍历删除，并记录操作日志
        saleOrders.forEach(saleOrder -> {
            // 2.1 删除订单
            erpSaleOrderMapper.deleteById(saleOrder.getId());
            // 2.2 删除订单项
            saleOrderItemMapper.deleteByOrderId(saleOrder.getId());
        });
    }

    private ErpSaleOrderDO validateSaleOrderExists(Long id) {
        ErpSaleOrderDO saleOrder = erpSaleOrderMapper.selectById(id);
        if (saleOrder == null) {
            throw exception(SALE_ORDER_NOT_EXISTS);
        }
        return saleOrder;
    }

    @Override
    public ErpSaleOrderDO getSaleOrder(Long id) {
        return erpSaleOrderMapper.selectById(id);
    }

    @Override
    public ErpSaleOrderDO validateSaleOrder(Long id) {
        ErpSaleOrderDO saleOrder = validateSaleOrderExists(id);
        if (ObjectUtil.notEqual(saleOrder.getStatus(), ErpAuditStatus.APPROVE.getStatus())) {
            throw exception(SALE_ORDER_NOT_APPROVE);
        }
        return saleOrder;
    }

    @Override
    public PageResult<ErpSaleOrderDO> getSaleOrderPage(ErpSaleOrderPageReqVO pageReqVO) {
        return erpSaleOrderMapper.selectPage(pageReqVO);
    }

    // ==================== 订单项 ====================

    @Override
    public List<ErpSaleOrderItemDO> getSaleOrderItemListByOrderId(Long orderId) {
        return saleOrderItemMapper.selectListByOrderId(orderId);
    }

    @Override
    public List<ErpSaleOrderItemDO> getSaleOrderItemListByOrderIds(Collection<Long> orderIds) {
        if (CollUtil.isEmpty(orderIds)) {
            return Collections.emptyList();
        }
        return saleOrderItemMapper.selectListByOrderIds(orderIds);
    }

    @Override
    public void deleteSaleOrder(Long id) {
        // 校验存在
        validateSaleOrderExists(id);
        // 删除
        erpSaleOrderMapper.deleteById(id);
    }

}