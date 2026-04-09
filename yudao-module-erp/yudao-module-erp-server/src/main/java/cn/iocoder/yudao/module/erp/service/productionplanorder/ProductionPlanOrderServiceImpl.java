package cn.iocoder.yudao.module.erp.service.productionplanorder;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.SortingField;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.common.util.object.NamingUtils;
import cn.iocoder.yudao.framework.common.util.object.PageUtils;
import cn.iocoder.yudao.framework.dict.core.DictFrameworkUtils;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.rpc.rpcapi.RpcApi;
import cn.iocoder.yudao.module.erp.bzutil.*;
import cn.iocoder.yudao.module.erp.controller.admin.produceline.vo.ProduceLineCapacityVO;
import cn.iocoder.yudao.module.erp.controller.admin.product.vo.product.ErpProductRespVO;
import cn.iocoder.yudao.module.erp.controller.admin.productionplanorder.vo.*;
import cn.iocoder.yudao.module.erp.controller.admin.productionplanorderschedule.vo.ProductionPlanOrderScheduleRespVO;
import cn.iocoder.yudao.module.erp.controller.admin.schedule.vo.SchedulePlanOrderRespVO;
import cn.iocoder.yudao.module.erp.controller.admin.stkinventory.vo.StkInventorySchedulePlanRespVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.ageingtime.AgeingTimeDO;
import cn.iocoder.yudao.module.erp.dal.dataobject.jindie.ProductionOrderStockDO;
import cn.iocoder.yudao.module.erp.dal.dataobject.jindie.RealTimeStockDO;
import cn.iocoder.yudao.module.erp.dal.dataobject.producecapacitydetail.ProduceCapacityDetailDO;
import cn.iocoder.yudao.module.erp.dal.dataobject.produceline.ProduceLineDO;
import cn.iocoder.yudao.module.erp.dal.dataobject.producelineshelltype.ProduceLineShellTypeDO;
import cn.iocoder.yudao.module.erp.dal.dataobject.product.ErpProductDO;
import cn.iocoder.yudao.module.erp.dal.dataobject.productionavailableproduct.ProductionAvailableProductDO;
import cn.iocoder.yudao.module.erp.dal.dataobject.productionplanorder.ProductionPlanOrderDO;
import cn.iocoder.yudao.module.erp.dal.dataobject.productionplanorderkit.ProductionPlanOrderKitDO;
import cn.iocoder.yudao.module.erp.dal.dataobject.productionplanorderschedule.ProductionPlanOrderScheduleDO;
import cn.iocoder.yudao.module.erp.dal.dataobject.realtimeinventory.RealTimeInventoryDO;
import cn.iocoder.yudao.module.erp.dal.dataobject.saleopportunity.SaleOpportunityDO;
import cn.iocoder.yudao.module.erp.dal.dataobject.schedule.ErpScheduleOrderDO;
import cn.iocoder.yudao.module.erp.dal.dataobject.shopfloor.ShopFloorDO;
import cn.iocoder.yudao.module.erp.dal.mysql.producecapacitydetail.ProduceCapacityDetailMapper;
import cn.iocoder.yudao.module.erp.dal.mysql.produceline.ProduceLineMapper;
import cn.iocoder.yudao.module.erp.dal.mysql.producelineshelltype.ProduceLineShellTypeMapper;
import cn.iocoder.yudao.module.erp.dal.mysql.product.ErpProductMapper;
import cn.iocoder.yudao.module.erp.dal.mysql.productionplanorder.ProductionPlanOrderMapper;
import cn.iocoder.yudao.module.erp.dal.mysql.productionplanorderkit.ProductionPlanOrderKitMapper;
import cn.iocoder.yudao.module.erp.dal.mysql.productionplanorderschedule.ProductionPlanOrderScheduleMapper;
import cn.iocoder.yudao.module.erp.dal.mysql.realtimeinventory.RealTimeInventoryMapper;
import cn.iocoder.yudao.module.erp.dal.mysql.schedule.ErpScheduleOrderMapper;
import cn.iocoder.yudao.module.erp.dal.mysql.shopfloor.ShopFloorMapper;
import cn.iocoder.yudao.module.erp.dal.mysql.workingprocedure.WorkingProcedureMapper;
import cn.iocoder.yudao.module.erp.dal.redis.RedisKeyConstantsErp;
import cn.iocoder.yudao.module.erp.enums.DictTypeConstants;
import cn.iocoder.yudao.module.erp.service.ageingtime.AgeingTimeService;
import cn.iocoder.yudao.module.erp.service.jindie.ProductionOrderStockService;
import cn.iocoder.yudao.module.erp.service.jindie.RealTimeStockService;
import cn.iocoder.yudao.module.erp.service.produceline.ProduceLineService;
import cn.iocoder.yudao.module.erp.service.producelineshelltype.ProduceLineShellTypeService;
import cn.iocoder.yudao.module.erp.service.productionavailableproduct.ProductionAvailableProductService;
import cn.iocoder.yudao.module.erp.service.productionplanorderschedule.ProductionPlanOrderScheduleService;
import cn.iocoder.yudao.module.erp.service.schedule.ErpScheduleOrderService;
import cn.iocoder.yudao.module.erp.service.stkinventory.StkInventoryService;
import com.alibaba.nacos.common.utils.StringUtils;
import com.alibaba.nacos.common.utils.UuidUtils;
import com.baomidou.dynamic.datasource.annotation.DSTransactional;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.google.common.collect.Lists;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import org.springframework.validation.annotation.Validated;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAdjusters;
import java.util.*;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;
import java.util.stream.Collectors;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.erp.enums.ErrorCodeConstants.AVAILABLE_PRODUCTION_PLAN_ORDER_IS_EMPTY;
import static cn.iocoder.yudao.module.erp.enums.ErrorCodeConstants.PRODUCTION_PLAN_ORDER_NOT_EXISTS;
import static cn.iocoder.yudao.module.erp.enums.ErrorCodeConstants.BASE_PRODUCE_LINE_NOT_EXISTS;

/**
 * 销售订单主 Service 实现类
 *
 * @author 星汉管理员
 */
@Slf4j
@Service
@Validated
public class ProductionPlanOrderServiceImpl implements ProductionPlanOrderService {


    @Resource
    private ProductionPlanOrderMapper productionPlanOrderMapper;

    @Resource
    private ProduceLineService produceLineService;

    @Resource
    ErpScheduleOrderService erpScheduleOrderService;

    @Resource
    ProductionPlanOrderScheduleService productionPlanOrderScheduleService;

    @Resource
    ProductionAvailableProductService productionAvailableProductService;

    @Resource
    ErpScheduleOrderMapper erpScheduleOrderMapper;

    @Resource
    private AgeingTimeService ageingTimeService;

    @Resource
    StkInventoryService stkInventoryService;

    @Resource
    StringRedisTemplate stringRedisTemplate;

    @Resource
    private ErpProductMapper erpProductMapper;

    @Resource
    private WorkingProcedureMapper workingProcedureMapper;

    @Resource
    private ProductionPlanOrderScheduleMapper productionPlanOrderScheduleMapper;

    @Resource
    ProduceCapacityDetailMapper produceCapacityDetailMapper;

    @Resource
    private ProductionPlanOrderKitMapper productionPlanOrderKitMapper;

    @Resource
    private ProduceLineMapper produceLineMapper;

    @Resource
    private ShopFloorMapper shopFloorMapper;

    @Resource
    private RealTimeInventoryMapper realTimeInventoryMapper;

    @Resource
    private RealTimeStockService realTimeStockService;

    @Resource
    private ProductionOrderStockService productionOrderStockService;

    @Resource
    private ProduceLineShellTypeMapper produceLineShellTypeMapper;

    @Resource
    private ProduceLineShellTypeService produceLineShellTypeService;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createProductionPlanOrder(ProductionPlanOrderSaveReqVO createReqVO) {
        // 插入
        ProductionPlanOrderDO productionPlanOrder = BeanUtils.toBean(createReqVO, ProductionPlanOrderDO.class);
        if(org.apache.commons.lang3.StringUtils.isBlank(productionPlanOrder.getSerialNo())){
            productionPlanOrder.setSerialNo(UuidUtils.generateUuid());
        }
        productionPlanOrder.setDataType(ProductionPlanOrderDO.DataType.MANUAL_ENTRY);
        productionPlanOrderMapper.insert(productionPlanOrder);
        // 返回
        return productionPlanOrder.getId();
    }

    /**
     * @description: 插入或更新生产计划单
     * @param:
     * @return:
     * @author xiehuigang
     * @date: 2025/7/21 11:00
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void insertOrUpdateProductionPlanOrder(CrmProductionPlanOrderRespVO vo) {
        ProductionPlanOrderDO productionPlanOrder = ProductionPlanOrderDO.builder()
                .serialNo(vo.getSerialNo())
                .materialCode(vo.getMaterialCode())
                .materialName(vo.getMaterialName())
                .unit(vo.getUnit())
                .shipmentNotes(vo.getShipmentNotes())
                .remainingQty(vo.getRemainingQty())
                .specModel(vo.getSpecModel())
                .orderNo(vo.getOrderNo())
                .productionPlanNo(vo.getProductionPlanNo())
                .planQty(vo.getPlanQty())
                .orderQty(vo.getOrderQty())
                .customerOrderNo(vo.getCustomerOrderNo())
                .planDate(vo.getPlanDate())
                .orderType(vo.getOrderType())
                .crmId(vo.getId())
                .approvalStatus(vo.getApprovalStatus())
                .customerCode(vo.getCustomerCode())
                .customerName(vo.getCustomerName())
                .estimatedDeliveryDate(vo.getEstimatedDeliveryDate())
                .requestedDeliveryDate(vo.getEstimatedDeliveryDate())
                .planDeliveryDate(vo.getEstimatedDeliveryDate())
                .requestedDeliveryQty(vo.getPlanQty()==null?BigDecimal.ZERO:new BigDecimal(vo.getPlanQty()))
                .build();
        if (vo.getId() != null) {
            ProductionPlanOrderDO productionPlanOrderOld = productionPlanOrderMapper.selectOne(new LambdaQueryWrapper<ProductionPlanOrderDO>()
                    .eq(ProductionPlanOrderDO::getCrmId, vo.getId()).last("limit 1"));
            if (productionPlanOrderOld == null) {
                productionPlanOrderMapper.insert(productionPlanOrder);
            } else {
                productionPlanOrder.setId(productionPlanOrderOld.getId());
                productionPlanOrderMapper.updateById(productionPlanOrder);
            }
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateProductionPlanOrder(ProductionPlanOrderSaveReqVO updateReqVO) {
        // 校验存在
        validateProductionPlanOrderExists(updateReqVO.getId());
        // 更新
        ProductionPlanOrderDO updateObj = BeanUtils.toBean(updateReqVO, ProductionPlanOrderDO.class);
        productionPlanOrderMapper.updateById(updateObj);
    }

    /**
     * @description: 更新计划单
     * @param:
     * @return:
     * @author xiehuigang
     * @date: 2025/7/21 11:01
     */
    @Override
    public void updateShPlanOrder(ProductionPlanOrderUpdateReqVO updateReqVO) {
        LambdaUpdateWrapper <ProductionPlanOrderDO> updateWrapper = new LambdaUpdateWrapper<>();
        updateWrapper.eq(ProductionPlanOrderDO::getId, updateReqVO.getId())
                .set(ProductionPlanOrderDO::getOrderStatus, updateReqVO.getOrderStatus())
                .set(ProductionPlanOrderDO::getScheduledQty, updateReqVO.getScheduledQty());
        productionPlanOrderMapper.update(null, updateWrapper);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateProductionPlanOrderWithScheduleDetail(@Valid ProductionPlanOrderPartUpdateReqVO updateReqVO){
        validateProductionPlanOrderExists(updateReqVO.getId());
        ProductionPlanOrderDO updateObj = BeanUtils.toBean(updateReqVO, ProductionPlanOrderDO.class);
        productionPlanOrderMapper.updateById(updateObj);
        ProductionPlanOrderDO productionPlanOrder = productionPlanOrderMapper.selectById(updateReqVO.getId());
        List<ProductionPlanOrderScheduleRespVO> scheduleDetails = updateReqVO.getScheduleDetail();
        if(!CollectionUtils.isEmpty(scheduleDetails)){
            List<ProductionPlanOrderScheduleDO> scheduleDOList = BeanUtils.toBean(scheduleDetails, ProductionPlanOrderScheduleDO.class);
            List<ProductionPlanOrderScheduleDO> orgDoList = productionPlanOrderScheduleMapper.selectList(new LambdaQueryWrapperX<ProductionPlanOrderScheduleDO>()
                    .eq(ProductionPlanOrderScheduleDO::getPlanOrderId, updateReqVO.getId()));
            List<Long> orgIdList = orgDoList.stream().map(ProductionPlanOrderScheduleDO::getId).collect(Collectors.toList());
            List<Long> newIdList = scheduleDOList.stream().map(ProductionPlanOrderScheduleDO::getId).collect(Collectors.toList());
            List<Long> diffIdList = orgIdList.stream().filter(id -> !newIdList.contains(id)).collect(Collectors.toList());
            if(!CollectionUtils.isEmpty(diffIdList)){
                productionPlanOrderScheduleMapper.deleteByIds(diffIdList);
            }
            scheduleDOList.forEach(detail -> {
                if(detail.getId() != null){
                    productionPlanOrderScheduleMapper.updateById(detail);
                }else {
                    ProductionPlanOrderScheduleDO scheduleDetail = ProductionPlanOrderScheduleDO.builder()
                            .planOrderId(updateReqVO.getId())
                            .productionPlanNo(productionPlanOrder.getProductionPlanNo())
                            .orderNo(productionPlanOrder.getOrderNo())
                            .materialCode(productionPlanOrder.getMaterialCode())
                            .materialName(productionPlanOrder.getMaterialName())
                            .specModel(productionPlanOrder.getSpecModel())
                            .produceLineId(productionPlanOrder.getProduceLineId())
                            .scheduledQty(detail.getScheduledQty())
                            .kittedQty(detail.getKittedQty())
                            .onlineTime(detail.getOnlineTime())
                            .outputTime(detail.getOutputTime())
                            .build();
                    productionPlanOrderScheduleMapper.insert(scheduleDetail);
                }
            });
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void partUpdateProductionPlanOrder(@Valid ProductionPlanOrderPartUpdateReqVO updateReqVO){
        validateProductionPlanOrderExists(updateReqVO.getId());
        ProduceLineDO produceLine = produceLineMapper.selectById(updateReqVO.getProduceLineId());
        if(produceLine == null){
            throw exception(BASE_PRODUCE_LINE_NOT_EXISTS);
        }
        ProductionPlanOrderDO updateObj = BeanUtils.toBean(updateReqVO, ProductionPlanOrderDO.class);
        updateObj.setWorkshopId(produceLine.getShopFloorId());
        productionPlanOrderMapper.updateById(updateObj);
        ProductionPlanOrderDO entity = productionPlanOrderMapper.selectById(updateReqVO.getId());
        if(updateReqVO.getProduceLineId() != null && StringUtils.isNotBlank(entity.getMaterialCode())){
            productionAvailableProductService.createOrUpdate(entity.getMaterialCode(),entity.getMaterialName(),
                    updateReqVO.getProduceLineId().longValue());
        }
        if(updateReqVO.getProduceLineId() != null && StringUtils.isNotBlank(updateReqVO.getShellType())){
            produceLineShellTypeService.createOrUpdate(updateReqVO.getShellType(), updateReqVO.getProduceLineId().longValue());
        }
    }

    @Override
    public void deleteProductionPlanOrder(Long id) {
        // 校验存在
        validateProductionPlanOrderExists(id);
        // 删除
        productionPlanOrderMapper.deleteById(id);
    }


    private void validateProductionPlanOrderExists(Long id) {
        if (productionPlanOrderMapper.selectById(id) == null) {
            throw exception(PRODUCTION_PLAN_ORDER_NOT_EXISTS);
        }
    }

    @Override
    public ProductionPlanOrderDO getProductionPlanOrder(Long id) {
        return productionPlanOrderMapper.selectById(id);
    }

    @Override
    public ProductionPlanOrderRespVO getProductionPlanOrderDetails(Long id){
        ProductionPlanOrderDO orderDO = productionPlanOrderMapper.selectById(id);
        ProductionPlanOrderRespVO respVO = BeanUtils.toBean(orderDO, ProductionPlanOrderRespVO.class);
        List<ProductionPlanOrderScheduleDO> scheduleDOList = productionPlanOrderScheduleMapper.selectList(new LambdaQueryWrapperX<ProductionPlanOrderScheduleDO>()
                .eq(ProductionPlanOrderScheduleDO::getPlanOrderId, id)
                .orderByAsc(ProductionPlanOrderScheduleDO::getId));
        if(!CollectionUtils.isEmpty(scheduleDOList)){
            respVO.setScheduleDetail(BeanUtils.toBean(scheduleDOList, ProductionPlanOrderScheduleRespVO.class));
        }
        return respVO;
    }

    @Override
    public PageResult<ProductionPlanOrderDO> getProductionPlanOrderPage(ProductionPlanOrderPageReqVO pageReqVO) {
        return productionPlanOrderMapper.selectPage(pageReqVO);
    }

    @Override
    public PageResult<ProductionPlanOrderRespVO> getProductionPlanOrderPage2(ProductionPlanOrderPageReqVO pageReqVO) {
        PageResult<ProductionPlanOrderDO> result = productionPlanOrderMapper.selectPage(pageReqVO);
        PageResult<ProductionPlanOrderRespVO> respResult = BeanUtils.toBean(result, ProductionPlanOrderRespVO.class);
        return buildProductionPlanOrderRespVoOtherInfo(respResult, true);
    }

    @Override
    public PageResult<ProductionPlanOrderRespVO> getProductionPlanOrderPageByCustom(ProductionPlanOrderPageReqVO pageReqVO){
        buildOtherParams(pageReqVO);
        List<ProductionPlanOrderDO> planOrderDOList = productionPlanOrderMapper.selectListByCustom(pageReqVO);
        long total = productionPlanOrderMapper.selectCountByCustom(pageReqVO);
        PageResult<ProductionPlanOrderDO> result = new PageResult<>(planOrderDOList, total);
        PageResult<ProductionPlanOrderRespVO> respResult = BeanUtils.toBean(result, ProductionPlanOrderRespVO.class);
        return buildProductionPlanOrderRespVoOtherInfo(respResult, true);
    }

    private PageResult<ProductionPlanOrderRespVO> buildProductionPlanOrderRespVoOtherInfo(PageResult<ProductionPlanOrderRespVO> respResult, boolean needSummary){
        if (CollectionUtil.isEmpty(respResult.getList())) {
            return respResult;
        }
        List<ProductionPlanOrderRespVO> voList = respResult.getList();
        List<String> planNos = voList.stream()
                .filter(d -> StringUtils.isNotBlank(d.getProductionPlanNo()))
                .map(ProductionPlanOrderRespVO::getProductionPlanNo)
                .collect(Collectors.toList());
        List<String> materialCodes = voList.stream()
                .filter(d -> StringUtils.isNotBlank(d.getMaterialCode()))
                .map(ProductionPlanOrderRespVO::getMaterialCode)
                .distinct()
                .collect(Collectors.toList());
        List<ErpScheduleOrderDO> scheduleOrders = erpScheduleOrderService.selectByPlanNoList(planNos);
        Map<String, ErpScheduleOrderDO> scheduleOrderMap = Optional.ofNullable(scheduleOrders)
                .orElse(Collections.emptyList())
                .stream()
                .collect(Collectors.toMap(ErpScheduleOrderDO::getProductionPlanNo, Function.identity(), (o1, o2) -> o2));
        List<ErpProductDO> productDOList = erpProductMapper.selectList(new LambdaQueryWrapper<ErpProductDO>().in(ErpProductDO::getMaterialCode, materialCodes));
        Map<String,ErpProductDO> productDOMap = Optional.ofNullable(productDOList)
                .orElse(Collections.emptyList())
                .stream()
                .collect(Collectors.toMap(ErpProductDO::getMaterialCode, Function.identity(), (o1, o2) -> o2));
        List<Map<String, Object>> wipMapList = workingProcedureMapper.queryWipQtyByMaterialCodes(materialCodes);
        Map<String,String> wipMap = Optional.ofNullable(wipMapList)
                .orElse(Collections.emptyList())
                .stream()
                .collect(Collectors.toMap(map -> String.valueOf(map.get("materialCode")),
                        map -> map.get("wipQty") == null ? "" : String.valueOf(map.get("wipQty")),
                        (o1, o2) -> o2));
        Set<Long> ids = voList.stream().map(ProductionPlanOrderRespVO::getId).collect(Collectors.toSet());
        List<ProductionPlanOrderScheduleDO> scheduleDOList = productionPlanOrderScheduleMapper.selectList(new LambdaQueryWrapperX<ProductionPlanOrderScheduleDO>()
                .in(ProductionPlanOrderScheduleDO::getPlanOrderId, ids));
        Map<Long, List<ProductionPlanOrderScheduleDO>> scheduleDOMap = Optional.ofNullable(scheduleDOList)
                .orElse(Collections.emptyList())
                .stream()
                .collect(Collectors.groupingBy(ProductionPlanOrderScheduleDO::getPlanOrderId));
        List<ProductionPlanOrderKitDO> kitDOList = productionPlanOrderKitMapper.selectList(new LambdaQueryWrapperX<ProductionPlanOrderKitDO>()
                .in(ProductionPlanOrderKitDO::getPlanOrderId, ids));
        Map<Long, List<ProductionPlanOrderKitDO>> kitDOMap = Optional.ofNullable(kitDOList)
                .orElse(Collections.emptyList())
                .stream()
                .collect(Collectors.groupingBy(ProductionPlanOrderKitDO::getPlanOrderId));
        List<Long> produceLineIds = voList.stream()
                .filter(d -> d.getProduceLineId() != null)
                .map(ProductionPlanOrderRespVO::getProduceLineId)
                .collect(Collectors.toList());
        List<ProduceLineDO> produceLineDOList = CollectionUtils.isEmpty(produceLineIds) ? null : produceLineMapper.selectList(new LambdaQueryWrapper<ProduceLineDO>().in(ProduceLineDO::getId, produceLineIds));
        Map<Long, ProduceLineDO> produceLineMap = Optional.ofNullable(produceLineDOList)
                .orElse(Collections.emptyList())
                .stream()
                .collect(Collectors.toMap(ProduceLineDO::getId, Function.identity(), (o1, o2) -> o2));
        List<Long> workShopIds = voList.stream()
                .filter(d -> d.getWorkshopId() != null)
                .map(ProductionPlanOrderRespVO::getWorkshopId)
                .collect(Collectors.toList());
        List<ShopFloorDO> shopFloorDOList = CollectionUtils.isEmpty(workShopIds) ? null : shopFloorMapper.selectList(new LambdaQueryWrapper<ShopFloorDO>().in(ShopFloorDO::getId, workShopIds));
        Map<Long, ShopFloorDO> workShopMap = Optional.ofNullable(shopFloorDOList)
                .orElse(Collections.emptyList())
                .stream()
                .collect(Collectors.toMap(ShopFloorDO::getId, Function.identity(), (o1, o2) -> o2));
//        List<RealTimeInventoryDO> realTimeInventoryDOList = realTimeInventoryMapper.selectList(new LambdaQueryWrapperX<RealTimeInventoryDO>().in(RealTimeInventoryDO::getMaterialCode,materialCodes));
//        Map<String,List<RealTimeInventoryDO>> realTimeInventoryDOMap = Optional.ofNullable(realTimeInventoryDOList)
//                .orElse(Collections.emptyList())
//                .stream()
//                .collect(Collectors.groupingBy(RealTimeInventoryDO::getMaterialCode));
        List<RealTimeStockDO> realTimeStockDOList = realTimeStockService.selectListByMaterialCodes(materialCodes);
        Map<String,RealTimeStockDO> realTimeStockDOMap = Optional.ofNullable(realTimeStockDOList)
                .orElse(Collections.emptyList())
                .stream()
                .collect(Collectors.toMap(RealTimeStockDO::getMaterialCode, Function.identity(), (o1, o2) -> o2));
        List<ProductionOrderStockDO> productionOrderStockDOList = productionOrderStockService.selectListByMaterialCodes(null, materialCodes);
        Map<String,ProductionOrderStockDO> productionOrderStockDOMap = Optional.ofNullable(productionOrderStockDOList)
                .orElse(Collections.emptyList())
                .stream()
                .collect(Collectors.toMap(ProductionOrderStockDO::getMaterialCode, Function.identity(), (o1, o2) -> o2));
        final Map<String,ProductionPlanOrderDO> summaryGroupMap = new HashMap<>();
        if(needSummary){
            List<ProductionPlanOrderDO> planOrderDOList = productionPlanOrderMapper.selectListSummaryByMaterialCodes(materialCodes);
            Map<String,ProductionPlanOrderDO> planOrderDOMap = Optional.ofNullable(planOrderDOList)
                    .orElse(Collections.emptyList())
                    .stream()
                    .collect(Collectors.toMap(ProductionPlanOrderDO::getMaterialCode, Function.identity(), (o1, o2) -> o2));
            if(planOrderDOMap != null) {
                summaryGroupMap.putAll(planOrderDOMap);
            }
        }
        voList.forEach(d -> {
            ErpScheduleOrderDO scheduleOrder = scheduleOrderMap.get(d.getProductionPlanNo());
            if (scheduleOrder != null) {
                d.setShopFloorId(scheduleOrder.getWorkshopId());
                d.setProduceLineId(scheduleOrder.getProduceLineId());
                d.setStartWorkDate(scheduleOrder.getStartWorkDate());
                d.setCompleteWorkDate(scheduleOrder.getCompleteWorkDate());
            }
            d.setShopFloorId(null);
            d.setProduceLineId(null);
            d.setProduceLineCode(null);
            d.setProduceLineName(null);
            ErpProductDO productDO = productDOMap.get(d.getMaterialCode());
            if(productDO != null){
                ErpProductRespVO productVO = BeanUtils.toBean(productDO, ErpProductRespVO.class);
                d.setErpProduct(productVO);
                if(productDO != null && StringUtils.isNotBlank(productDO.getShellType())){
                    String orgShellType = productDO.getShellType().trim();
                    ProduceLineShellTypeDO shellTypeDO = produceLineShellTypeMapper.selectFirstOne(ProduceLineShellTypeDO::getShellType, orgShellType);
                    if(shellTypeDO == null){
                        String shellType = orgShellType.contains("-") ? orgShellType.split("-")[0].trim() : orgShellType;
                        shellTypeDO = produceLineShellTypeMapper.selectFirstOne(ProduceLineShellTypeDO::getShellType, shellType);
                    }
                    if(shellTypeDO != null && shellTypeDO.getProduceLineId() != null) {
                        ProduceLineDO produceLine = produceLineMapper.selectById(shellTypeDO.getProduceLineId());
                        d.setProduceLineId(produceLine.getId());
                        d.setProduceLineCode(produceLine.getCode());
                        d.setProduceLineName(produceLine.getName());
                    }
                }
            }
            String wipQty = wipMap.get(d.getMaterialCode());
            d.setWipQty(StringUtils.isBlank(wipQty) ? null : Integer.valueOf(wipQty));
            List<ProductionPlanOrderScheduleDO> scheduleList = scheduleDOMap.get(d.getId().longValue());
            if(!CollectionUtils.isEmpty(scheduleList)){
                scheduleList.sort(Comparator.comparing(ProductionPlanOrderScheduleDO::getId));
                d.setScheduleDetail(BeanUtils.toBean(scheduleList, ProductionPlanOrderScheduleRespVO.class));
            }
            List<ProductionPlanOrderKitDO> kits = kitDOMap.get(d.getId().longValue());
            if(!CollectionUtils.isEmpty(kits)){
                double sumKitQty = kits.stream().mapToDouble(item -> item.getKittedQty() == null
                        ? 0 : item.getKittedQty().doubleValue()).sum();
                d.setKittedQty(new BigDecimal(sumKitQty));
            }
//            ProduceLineDO produceLineDO = produceLineMap.get(d.getProduceLineId());
//            if(produceLineDO != null){
//                d.setProduceLineCode(produceLineDO.getCode());
//                d.setProduceLineName(produceLineDO.getName());
//            }
//            ShopFloorDO shopFloorDO = workShopMap.get(d.getWorkshopId());
//            if(shopFloorDO != null){
//                d.setWorkshopName(shopFloorDO.getName());
//            }
//            List<RealTimeInventoryDO> realTimeInventoryDOS = realTimeInventoryDOMap.get(d.getMaterialCode());
//            if(CollectionUtil.isNotEmpty(realTimeInventoryDOS)){
//                double sumRealTimeStock = realTimeInventoryDOS.stream().mapToDouble(item -> org.apache.commons.lang3.StringUtils.isBlank(item.getInventoryQuantity())
//                        ? 0 : new BigDecimal(item.getInventoryQuantity()).doubleValue()).sum();
//                d.setRealTimeStock(new BigDecimal(sumRealTimeStock));
//            }
            RealTimeStockDO realTimeStockDO = realTimeStockDOMap.get(d.getMaterialCode());
            if(realTimeStockDO != null){
                d.setRealTimeStock(realTimeStockDO.getInventoryQty() == null ? null : realTimeStockDO.getInventoryQty().setScale(2));
            }
            ProductionOrderStockDO productionOrderStockDO = productionOrderStockDOMap.get(d.getMaterialCode());
            if(productionOrderStockDO != null){
                d.setOrderWipQty(productionOrderStockDO.getRealNotInventoryQty() == null ? null : productionOrderStockDO.getRealNotInventoryQty().setScale(2));
            }
            if(StringUtils.isNotBlank(d.getEntryid())){
//                BigDecimal remainOutQty = productionOrderStockService.getRemainOutQtyByEntryId(d.getEntryid());
                BigDecimal remainOutQty = productionOrderStockService.getSumRemainOutQtyByEntryIds(List.of(d.getEntryid().split(",")));
//                if(remainOutQty != null){
//                    d.setRemainingQty(remainOutQty.intValue());
//                }
                d.setRemainOutQty(remainOutQty);
            }
            if(needSummary){
//                ProductionPlanOrderDO orderDO = summaryGroupMap.get(d.getMaterialCode());
//                if(orderDO != null){
//                    BigDecimal summaryQty = orderDO.getRequestedDeliveryQty() == null ? BigDecimal.ZERO : orderDO.getRequestedDeliveryQty();
                    BigDecimal summaryQty = d.getRemainOutQty() == null ? BigDecimal.ZERO : d.getRemainOutQty();
                    BigDecimal realTimeStock = d.getRealTimeStock() == null ? BigDecimal.ZERO : d.getRealTimeStock();
                    BigDecimal orderWipQty = d.getOrderWipQty() == null ? BigDecimal.ZERO : d.getOrderWipQty();;
                    BigDecimal subtractQty = summaryQty.subtract(realTimeStock).subtract(orderWipQty);
                    d.setTotalRequestedDeliveryQty(summaryQty);
                    d.setWaitScheduledQty(subtractQty.compareTo(BigDecimal.ZERO) >= 0 ? subtractQty : BigDecimal.ZERO);
//                }
            }
        });
        respResult.setList(voList);
        return respResult;
    }

    private void buildOtherParams(ProductionPlanOrderPageReqVO pageReqVO){
        pageReqVO.setPageOffset((pageReqVO.getPageNo() - 1) * pageReqVO.getPageSize());
        PageUtils.buildDefaultSortingField(pageReqVO, SaleOpportunityDO::getCreatedAt);
        List<SortingField> sortingFields = pageReqVO.getSortingFields();
        if(org.apache.commons.collections4.CollectionUtils.isNotEmpty(sortingFields)){
            sortingFields.forEach(sortingField -> {
                sortingField.setField(NamingUtils.camelToUnderscore(sortingField.getField()));
            });
        }
    }

    /**
     * @description: 查询生产计划单产品列表
     * @param:
     * @return:
     * @author xiehuigang
     * @date: 2025/6/18 16:43
     */
    @Override
    public List<ProductionPlanOrderPruductVO> qyProductionPlanOrderPruductList(List<Integer> ids) {
        return productionPlanOrderMapper.qyProductionPlanOrderPruductList(ids);
    }

    @Override
    public List<ProductionPlanOrderScheduleCalcVO> getScheduleCalcProductionPlanOrderList() {
        return productionPlanOrderMapper.getScheduleCalcProductionPlanOrderList();
    }

    @Override
    public void scheduleProductionPlanOrder() {
        List<ProductionPlanOrderScheduleCalcVO> orderList = getScheduleCalcProductionPlanOrderList();
        if (CollectionUtils.isEmpty(orderList)) {
            throw exception(AVAILABLE_PRODUCTION_PLAN_ORDER_IS_EMPTY);
        }
        final long defaultWorkFloorId = 1004;
        final long defaultProduceLineId = 1006;
        Integer chipChannels = null;
        ProduceLineCapacityVO capacityVO = null;
        List<ProductionPlanOrderScheduleCalcVO> unCalcOrders = new ArrayList<>();
        for (ProductionPlanOrderScheduleCalcVO order : orderList) {
            chipChannels = order.getChipChannels();
            if (chipChannels == null) {
                unCalcOrders.add(order);
                continue;
            }
            capacityVO = produceLineService.getMinimalProduceLineCapacity(defaultWorkFloorId, defaultProduceLineId, order.getChipChannels());
            if (capacityVO == null) {

            }
        }
    }

    /**
     * @description: 排产生产计划单
     * @param: 排产类型, 0-部分排产 ,1-全部排产
     * @return:
     * @author xiehuigang
     * @date: 2025/7/8 16:36
     */
    @DSTransactional
    @Override
    public List<ProductionPlanOrderScheduleDO> schedulePlanOrder(int type, ProductionPlanOrderScheduleParam scheduleParam) {

 //       SchedulePlanOrderRespVO schedulePlanOrderRespVO = getSchedulePlanOrderResp(ids);
//
//        //插入记录
//        erpScheduleOrderService.insertBatchScheduleOrder(schedulePlanOrderRespVO.getNewScheduleOrders());
//        //List<ErpScheduleOrderDO> erpScheduleOrderDOs = erpScheduleOrderService.reschedule(newScheduleOrders);
//        switch (type) {
//            case 0:
//                //更新排产状态,部分排产
//                updateBatchOrderStatus(ids, 1);
//                break;
//            case 1:
//                //查出生产计划单产品列表，全部排产
//
//                List<Integer> planOrderIds = schedulePlanOrderRespVO.getSaleOrderMaterialVOs().stream()
//                        .map(ProductionPlanOrderPruductVO::getId)
//                        .toList();
//                updateBatchOrderStatus(planOrderIds, 1);
//                break;
//            default:
//                break;
//        }
        List<Integer> ids = scheduleParam.getIds();
        //查出生产计划单产品列表
        List<ProductionPlanOrderPruductVO> orderList = qyProductionPlanOrderPruductList(ids);

        //查出生产计划单entryid
        List<String> entryIds = orderList.stream().map(ProductionPlanOrderPruductVO::getEntryid)  // 假设id是Long类型，根据实际情况调整
                .distinct()
                .collect(Collectors.toList());
        //查出生产计划单id
        List<BackOrderVO> backOrderVOS = productionOrderStockService.qryBackOrderByEntryIds(entryIds);

        //查出计划单id
        List<Long> planOrderIds = orderList.stream().map(ProductionPlanOrderPruductVO::getId)  // 假设id是Long类型，根据实际情况调整
                .distinct()
                .collect(Collectors.toList());

        //查出产品线
        List<ProduceLineDO> produceLineDOList = produceLineService.qyProduceLineList();
        //查出生产线id
        List<Long> produceLineIds = produceLineDOList.stream()
                .map(ProduceLineDO::getId)  // 假设id是Long类型，根据实际情况调整
                .distinct()
                .collect(Collectors.toList());
        //查出可生产产品
       // List<ProductionAvailableProductDO> productionAvailableProductDOList = productionAvailableProductService.qyProductionAvailableProductDOList();
        //查生产线产能
        List<ProduceCapacityDetailDO> produceCapacityDetailDOList = produceCapacityDetailMapper.selectList(new LambdaQueryWrapperX<ProduceCapacityDetailDO>()
                .in(ProduceCapacityDetailDO::getProduceLineId, produceLineIds)
                        .gt(ProduceCapacityDetailDO::getFullDate, new Date())
                .eq(ProduceCapacityDetailDO::getStatus, 0));

        //查出齐套数量
        List<ProductionPlanOrderKitDO> productionPlanOrderKitDOList = productionPlanOrderKitMapper.selectList(new LambdaQueryWrapperX<ProductionPlanOrderKitDO>()
                .in(ProductionPlanOrderKitDO::getPlanOrderId, planOrderIds)
                .eq(ProductionPlanOrderKitDO::getStatus, 0));

        Set<String> materialCodes = orderList.stream()
                .filter(d -> StringUtils.isNotBlank(d.getMaterialCode()))
                .map(ProductionPlanOrderPruductVO::getMaterialCode)
                .collect(Collectors.toSet());
        //查出库存在制数量
        List<MaterialOrderStockVO> materialOrderStockVOs = listMaterialOrderStockByCodes(materialCodes);

        //从新构造新订单进行排产
        List<ProductionPlanOrderPruductVO> newOrderList = buildProductionPlanOrderPruductVO(orderList,backOrderVOS);
        //删除排产记录
        productionPlanOrderScheduleService.deletePlanOrderSchedule();
        // 调用排产方法并获取统计结果
//        ProductionSchedulingAlgorithm2.SchedulingResult result = ProductionSchedulingAlgorithm2.scheduleProductionWithStats(orderList);

        // 排产订单
//        List<ProductionPlanOrderPruductVO> scheduledOrders = result.getFullyScheduledOrders();

        // 部分排产的订单（含剩余数量）
//        List<ProductionSchedulingAlgorithm2.OrderScheduleResult> partiallyScheduled = result.getPartiallyScheduledOrders();

        //查出生产计划单产品列表，全部排产
//        List<ProductionPlanOrderScheduleDO> newScheduleOrders = ProductionSchedulingAlgorithm2.scheduleProductionWithStats(orderList, produceLineDOList, productionAvailableProductDOList);
        ScheduleBase.ScheduleResult result = null;
        List<ProductionPlanOrderScheduleDO> newScheduleOrders = List.of();
        // 计算 mask（现在5种类型，32种全列出来）
        Set<Integer> set = scheduleParam.getScheduleTypes().stream().collect(Collectors.toSet());
        int mask = 0;
        for (Integer t : set) {
            mask |= (1 << t);
        }


// 32种情况全部列出来（从0到31一个都不漏）
        switch (mask) {
            case 0:   // 00000 无任何类型
                break;

            case 1:   // 00001 只按交付时间
                result = ScheduleByDeliveryDate.scheduleProductionWithStats(newOrderList, produceLineDOList);
                newScheduleOrders = insertShPlanOrder(result);
                break;

            case 2:   // 00010 只按产能
                result = ScheduleByCapacity.scheduleProductionWithStats(newOrderList, produceCapacityDetailDOList, produceLineDOList);
                newScheduleOrders = insertShPlanOrder(result);
                break;

            case 3:   // 00011 交付时间 + 产能
                log.info("orderList:{}", newOrderList);
                result = SchedulieByCapacityDeliveryDate.scheduleProductionWithStats(newOrderList, produceCapacityDetailDOList, produceLineDOList);
                newScheduleOrders = insertShPlanOrder(result);
                break;

            case 4:   // 00100 只按物料齐套
                result = ScheduleByMaterialKit.scheduleProductionWithStats(newOrderList, productionPlanOrderKitDOList, produceLineDOList);
                newScheduleOrders = insertShPlanOrder(result);
                break;

            case 5:   // 00101 交付时间 + 物料齐套
                result = ScheduleByMaterialKit.scheduleProductionWithStats(newOrderList, productionPlanOrderKitDOList, produceLineDOList);
                newScheduleOrders = insertShPlanOrder(result);
                break;

            case 6:   // 00110 产能 + 物料齐套
                result = SchedulieByCapacityMaterialKit.scheduleProductionWithStats(newOrderList, produceCapacityDetailDOList, productionPlanOrderKitDOList, produceLineDOList);
                newScheduleOrders = insertShPlanOrder(result);
                break;

            case 7:   // 00111 交付时间 + 产能 + 物料齐套
                result = SchedulieByCapacityMaterialKit.scheduleProductionWithStats(newOrderList, produceCapacityDetailDOList, productionPlanOrderKitDOList, produceLineDOList);
                newScheduleOrders = insertShPlanOrder(result);
                break;

            case 8:   // 01000 只按人员
                result = ScheduleByCapacity.scheduleProductionWithStats(newOrderList, produceCapacityDetailDOList, produceLineDOList);
                newScheduleOrders = insertShPlanOrder(result);
                break;

            case 9:   // 01001 交付时间 + 人员
                result = SchedulieByCapacityDeliveryDate.scheduleProductionWithStats(newOrderList, produceCapacityDetailDOList, produceLineDOList);
                newScheduleOrders = insertShPlanOrder(result);
                break;

            case 10:  // 01010 产能 + 人员
                result = ScheduleByCapacity.scheduleProductionWithStats(orderList, produceCapacityDetailDOList, produceLineDOList);
                newScheduleOrders = insertShPlanOrder(result);
                break;

            case 11:  // 01011 交付时间 + 产能 + 人员
                result = SchedulieByCapacityDeliveryDate.scheduleProductionWithStats(newOrderList, produceCapacityDetailDOList, produceLineDOList);
                newScheduleOrders = insertShPlanOrder(result);
                break;

            case 12:  // 01100 物料齐套 + 人员
                result = SchedulieByCapacityMaterialKit.scheduleProductionWithStats(newOrderList, produceCapacityDetailDOList, productionPlanOrderKitDOList, produceLineDOList);
                newScheduleOrders = insertShPlanOrder(result);
                break;

            case 13:  // 01101 交付时间 + 物料齐套 + 人员
                result = SchedulieByCapacityMaterialKit.scheduleProductionWithStats(newOrderList, produceCapacityDetailDOList, productionPlanOrderKitDOList, produceLineDOList);
                newScheduleOrders = insertShPlanOrder(result);
                break;

            case 14:  // 01110 产能 + 物料齐套 + 人员
                result = SchedulieByCapacityMaterialKit.scheduleProductionWithStats(newOrderList, produceCapacityDetailDOList, productionPlanOrderKitDOList, produceLineDOList);
                newScheduleOrders = insertShPlanOrder(result);
                break;

            case 15:  // 01111 前四种全选（综合排产）
                result = SchedulieByCapacityMaterialKit.scheduleProductionWithStats(newOrderList, produceCapacityDetailDOList, productionPlanOrderKitDOList, produceLineDOList);
                newScheduleOrders = insertShPlanOrder(result);
                break;

            case 16:  // 10000 只减库存和在制（不排产，只扣减）
                // 什么都不排（因为你说扣减逻辑不要了）
                break;

            case 17:  // 10001 交付时间 + 减库存和在制
//                result = ScheduleByDeliveryDate.scheduleProductionWithStats(newOrderList, produceLineDOList);
//                newScheduleOrders = insertShPlanOrder(result);
                break;

            case 18:  // 10010 产能 + 减库存和在制
//                result = ScheduleByCapacity.scheduleProductionWithStats(newOrderList, produceCapacityDetailDOList, produceLineDOList);
//                newScheduleOrders = insertShPlanOrder(result);
                break;

            case 19:  // 10011 交付时间 + 产能 + 减库存和在制
                result = ScheduleByCapacityDeliveryDateReduceStockWip.scheduleProductionWithStats(newOrderList, produceCapacityDetailDOList, materialOrderStockVOs,produceLineDOList);
                newScheduleOrders = insertShPlanOrder(result);
                break;

            case 20:  // 10100 物料齐套 + 减库存和在制
//                result = ScheduleByMaterialKit.scheduleProductionWithStats(newOrderList, productionPlanOrderKitDOList, produceLineDOList);
//                newScheduleOrders = insertShPlanOrder(result);
                break;

            case 21:  // 10101 交付时间 + 物料齐套 + 减库存和在制
//                result = ScheduleByMaterialKit.scheduleProductionWithStats(newOrderList, productionPlanOrderKitDOList, produceLineDOList);
//                newScheduleOrders = insertShPlanOrder(result);
                break;

            case 22:  // 10110 产能 + 物料齐套 + 减库存和在制
//                result = SchedulieByCapacityMaterialKit.scheduleProductionWithStats(newOrderList, produceCapacityDetailDOList, productionPlanOrderKitDOList, produceLineDOList);
//                newScheduleOrders = insertShPlanOrder(result);
                break;

            case 23:  // 10111 交付时间 + 产能 + 物料齐套 + 减库存和在制
//                result = SchedulieByCapacityMaterialKit.scheduleProductionWithStats(newOrderList, produceCapacityDetailDOList, productionPlanOrderKitDOList, produceLineDOList);
//                newScheduleOrders = insertShPlanOrder(result);
                break;

            case 24:  // 11000 人员 + 减库存和在制
//                result = ScheduleByCapacity.scheduleProductionWithStats(newOrderList, produceCapacityDetailDOList, produceLineDOList);
//                newScheduleOrders = insertShPlanOrder(result);
                break;

            case 25:  // 11001 交付时间 + 人员 + 减库存和在制
//                result = SchedulieByCapacityDeliveryDate.scheduleProductionWithStats(newOrderList, produceCapacityDetailDOList, produceLineDOList);
//                newScheduleOrders = insertShPlanOrder(result);
                break;

            case 26:  // 11010 产能 + 人员 + 减库存和在制
//                result = ScheduleByCapacity.scheduleProductionWithStats(newOrderList, produceCapacityDetailDOList, produceLineDOList);
//                newScheduleOrders = insertShPlanOrder(result);
                break;

            case 27:  // 11011 交付时间 + 产能 + 人员 + 减库存和在制
//                result = SchedulieByCapacityDeliveryDate.scheduleProductionWithStats(newOrderList, produceCapacityDetailDOList, produceLineDOList);
//                newScheduleOrders = insertShPlanOrder(result);
                break;

            case 28:  // 11100 物料齐套 + 人员 + 减库存和在制
//                result = SchedulieByCapacityMaterialKit.scheduleProductionWithStats(newOrderList, produceCapacityDetailDOList, productionPlanOrderKitDOList, produceLineDOList);
//                newScheduleOrders = insertShPlanOrder(result);
                break;

            case 29:  // 11101 交付时间 + 物料齐套 + 人员 + 减库存和在制
//                result = SchedulieByCapacityMaterialKit.scheduleProductionWithStats(newOrderList, produceCapacityDetailDOList, productionPlanOrderKitDOList, produceLineDOList);
//                newScheduleOrders = insertShPlanOrder(result);
                break;

            case 30:  // 11110 产能 + 物料齐套 + 人员 + 减库存和在制
//                result = SchedulieByCapacityMaterialKit.scheduleProductionWithStats(newOrderList, produceCapacityDetailDOList, productionPlanOrderKitDOList, produceLineDOList);
//                newScheduleOrders = insertShPlanOrder(result);
                break;

            case 31:  // 11111 五种全选（最强综合 + 减库存和在制）
//                result = SchedulieByCapacityMaterialKit.scheduleProductionWithStats(newOrderList, produceCapacityDetailDOList, productionPlanOrderKitDOList, produceLineDOList);
//                newScheduleOrders = insertShPlanOrder(result);
                break;
        }
//        ProductionSchedulingAlgorithm.ScheduleResult result = ProductionSchedulingAlgorithm.scheduleProductionWithStats(orderList,produceCapacityDetailDOList,productionPlanOrderKitDOList,materialOrderStockVOs,produceLineDOList);
//        List<ProductionPlanOrderScheduleDO> newScheduleOrders = result.getScheduleOrders();
//        List<ProductionPlanOrderPruductVO> scheduledOrders = result.getScheduledOrders();
//        //未排产订单
//        List<ProductionPlanOrderPruductVO> unScheduledOrders = result.getUnscheduledOrders();
//
//        //插入记录
//        productionPlanOrderScheduleService.insertBatchProductionPlanOrderSchedule(newScheduleOrders);
        //更新排产状态,全部排产
//        if (!CollectionUtils.isEmpty(scheduledOrders)) {
//            scheduledOrders.forEach(f -> {
//                ProductionPlanOrderUpdateReqVO updateReqVO = ProductionPlanOrderUpdateReqVO.builder().id(f.getId()).orderStatus(1).scheduledQty(f.getRequestedDeliveryQty().intValue()).build();
//                updateShPlanOrder(updateReqVO);
//            });
//        }
        //部分排产
//        if (!CollectionUtils.isEmpty(partiallyScheduled)) {
//            partiallyScheduled.forEach(p -> {
//                ProductionPlanOrderUpdateReqVO updateReqVO = ProductionPlanOrderUpdateReqVO.builder().id(p.getOrder().getId()).orderStatus(0).scheduledQty(p.getScheduledQty()).build();
//                updateShPlanOrder(updateReqVO);
//            });
//        }
        //预排产订单
//        if (!CollectionUtils.isEmpty(unscheduledOrders)) {
//            unscheduledOrders.forEach(u -> {
//                ProductionPlanOrderUpdateReqVO updateReqVO = ProductionPlanOrderUpdateReqVO.builder().id(u.getId()).orderStatus(0).scheduledQty(0).build();
//                updateShPlanOrder(updateReqVO);
//            });
//        }
        return newScheduleOrders;
    }

    private List<ProductionPlanOrderPruductVO> buildProductionPlanOrderPruductVO(List<ProductionPlanOrderPruductVO> orderList, List<BackOrderVO> backOrderVOS) {

        List<ProductionPlanOrderPruductVO> newOrderList = new ArrayList<>();

            orderList.forEach(o -> {
                backOrderVOS.forEach(f -> {
                if (f.getEntryId().equals(o.getEntryid())) {
                    o.setRequestedDeliveryQty(f.getBackOrder().intValue());
                }
            });
                newOrderList.add(o);
        });
        return newOrderList;
    }

    /**
     * @description: 插入排产订单
     * @param:
     * @return:
     * @author xiehuigang
     * @date: 2025/7/2 16:10
     */
    public List<ProductionPlanOrderScheduleDO> insertShPlanOrder(ScheduleBase.ScheduleResult result ) {
        List<ProductionPlanOrderScheduleDO> newScheduleOrders = result.getScheduleOrders();
        List<ProductionPlanOrderPruductVO> scheduledOrders = result.getScheduledOrders();
        //未排产订单
        List<ProductionPlanOrderPruductVO> unScheduledOrders = result.getUnscheduledOrders();

        //插入记录
        productionPlanOrderScheduleService.insertBatchProductionPlanOrderSchedule(newScheduleOrders);
        return newScheduleOrders;
    }


    /**
     * @description: 查询排产
     * @param:
     * @return:
     * @author xiehuigang
     * @date: 2025/7/2 16:10
     */
    @Override
    public SchedulePlanOrderRespVO getSchedulePlanOrderResp(List<Integer> ids) {
        //查出产品线
        List<ProduceLineDO> produceLineDOList = produceLineService.qyProduceLineList();
        //查出可生产产品
        List<ProductionAvailableProductDO> productionAvailableProductDOList = productionAvailableProductService.qyProductionAvailableProductDOList();
        //查出老化时长
        List<AgeingTimeDO> ageingTimeDOList = ageingTimeService.qyAgeingTimeDOList();
        //查出生产计划单产品列表
        List<ProductionPlanOrderPruductVO> saleOrderMaterialVOs = qyProductionPlanOrderPruductList(ids);

        List<String> materialCodes = saleOrderMaterialVOs.stream()
                .map(ProductionPlanOrderPruductVO::getMaterialCode)
                .toList();
        //查出库存数据
        List<StkInventorySchedulePlanRespVO> stkInventorySchedulePlanRespVOList = stkInventoryService.qyStkInventoryScheduleList(materialCodes);
        // 执行排产算法
        // List<ErpScheduleOrderDO> newScheduleOrders = erpScheduleOrderService.doScheduling(produceLineDOList, productionAvailableProductDOList, saleOrderMaterialVOs,ageingTimeDOList);
//        List<ErpScheduleOrderDO> newScheduleOrders = ProductionSchedulingAlgorithm.doScheduling(produceLineDOList, productionAvailableProductDOList, saleOrderMaterialVOs, ageingTimeDOList, stkInventorySchedulePlanRespVOList);


        SchedulePlanOrderRespVO schedulePlanOrderRespVO = SchedulePlanOrderRespVO.builder()
//                .newScheduleOrders(newScheduleOrders)
                .saleOrderMaterialVOs(saleOrderMaterialVOs)
                .build();
        return schedulePlanOrderRespVO;
    }

    /**
     * @description: 取消排产
     * @param:
     * @return:
     * @author xiehuigang
     * @date: 2025/7/8 16:34
     */
    @Transactional(rollbackFor = Exception.class)
    @Override
    public void cancelSchedulePlanOrder(List<Long> ids) {
        updateBatchOrderStatus(ids, 0);
        LambdaQueryWrapper<ProductionPlanOrderDO> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.in(ProductionPlanOrderDO::getId, ids);
        List<ProductionPlanOrderDO> productionPlanOrders = productionPlanOrderMapper.selectList(queryWrapper);

        List<String> serialNoList = productionPlanOrders.stream()
                .map(ProductionPlanOrderDO::getSerialNo)
                .toList();


        LambdaQueryWrapper<ErpScheduleOrderDO> query = new LambdaQueryWrapper<>();
        query.in(ErpScheduleOrderDO::getPlanSerialNo, serialNoList);
        List<ErpScheduleOrderDO> erpScheduleOrderDOs = erpScheduleOrderMapper.selectList(query);
        List<Integer> scheduleOrderDOIds = erpScheduleOrderDOs.stream()
                .map(ErpScheduleOrderDO::getId)
                .toList();
        erpScheduleOrderMapper.deleteByIds(scheduleOrderDOIds);
    }

    /**
     * @description: 批量更新排产状态
     * @param:
     * @return:
     * @author xiehuigang
     * @date: 2025/7/2 16:01
     */
    @Override
    public void updateBatchOrderStatus(List<Long> idList, int status) {
        LambdaUpdateWrapper<ProductionPlanOrderDO> updateWrapper = new LambdaUpdateWrapper<>();
        updateWrapper.in(ProductionPlanOrderDO::getId, idList)
                .set(ProductionPlanOrderDO::getOrderStatus, status);
        productionPlanOrderMapper.update(null, updateWrapper);
    }

     /**
      * @description:   更新排产状态
      * @param:
      * @return:
      * @author xiehuigang
      * @date: 2025/11/24 16:22
      */
    @Override
    public void updateBatchScheduledOrderStatus() {
        // 获取当前日期
        LocalDate currentDate = LocalDate.now();
//        String dictVal = DictFrameworkUtils.parseDictDataValue(DictTypeConstants.ERP_PLAN_ORDER_MIN_SCHEDULE_PERIOD,"days");
//        LocalDate futureDate = today.plusDays(StringUtils.isBlank(dictVal)
//                ? ProductionPlanOrderDO.DEFAULT_PLAN_ORDER_MIN_SCHEDULE_PERIOD : Integer.parseInt(dictVal)); // 计算未来第?天的日期

        String dictVal = DictFrameworkUtils.parseDictDataValue(DictTypeConstants.ERP_PLAN_ORDER_SCHEDULE_MONTH,"months");
        // 获取三个月前的第一天
        LocalDate threeMonthsAgoFirstDay = currentDate
                .minusMonths(StringUtils.isBlank(dictVal)
               ? ProductionPlanOrderDO.ERP_PLAN_ORDER_SCHEDULE_MONTH : Integer.parseInt(dictVal))  // 减去3个月
                .with(TemporalAdjusters.firstDayOfMonth());  // 获取当月的第一天

        LambdaUpdateWrapper<ProductionPlanOrderDO> updateWrapper = new LambdaUpdateWrapper<>();
        updateWrapper.eq(ProductionPlanOrderDO::getScheduleState, ProductionPlanOrderDO.ProduceStatus.SCHEDULED)
                .lt(ProductionPlanOrderDO::getRequestedGoodDate, threeMonthsAgoFirstDay.toString())
                .set(ProductionPlanOrderDO::getScheduleState, ProductionPlanOrderDO.ProduceStatus.UN_SCHEDULE);
        productionPlanOrderMapper.update(null, updateWrapper);
    }

    /**
     * @description: 获取CRM生产计划单
     * @param:
     * @return:
     * @author xiehuigang
     * @date: 2025/7/18 16:35
     */
    @Override
    public List<CrmProductionPlanOrderRespVO> getCrmProductionPlan(String startdate) {
//        startdate = "2025-07-18";
        if (StringUtils.isEmpty(startdate)) {
            LocalDate yesterday = LocalDate.now().minusDays(1);
            startdate = yesterday.format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        }
        String token = stringRedisTemplate.opsForValue().get(RedisKeyConstantsErp.CRM_ACCESS_TOKEN);
        if (StringUtils.isEmpty(token)) {
            String redisKey = RedisKeyConstantsErp.CRM_ACCESS_TOKEN;
            JSONObject tokenOj = RpcApi.getCrmToken();
            token = tokenOj.getStr("access_token");
            stringRedisTemplate.opsForValue().set(redisKey, token, 12, TimeUnit.HOURS);
        }

        JSONArray planJSONArray = RpcApi.getProductionPlan(token, startdate);
        List<CrmProductionPlanOrderRespVO> crmProductionPlanOrderRespVOS = JSONUtil.toList(planJSONArray, CrmProductionPlanOrderRespVO.class);
        return crmProductionPlanOrderRespVOS;
    }

    /**
     * @description: 同步crm工单
     * @param:
     * @return:
     * @author xiehuigang
     * @date: 2025/7/21 10:42
     */
    @Override
    public boolean synCrmProductionPlanOrder(String startdate) {

        List<CrmProductionPlanOrderRespVO> crmProductionPlanOrderRespVOS = getCrmProductionPlan(startdate);
        if (CollectionUtil.isEmpty(crmProductionPlanOrderRespVOS)) {
            return false;
        }
        crmProductionPlanOrderRespVOS.forEach(this::insertOrUpdateProductionPlanOrder);
        return true;
    }

     /**
      * @description: 根据物料编码查询库存在制数量
      * @param:
      * @return:
      * @author xiehuigang
      * @date: 2025/11/19 20:25
      */
    @Override
    public List<MaterialOrderStockVO> listMaterialOrderStockByCodes(Set<String> materialCodes) {
        if (CollUtil.isEmpty(materialCodes)) {
            return Collections.emptyList();
        }

        // 1. 查询这些物料的生产订单在途数量（可能一个物料有多条订单，需要汇总）
        List<ProductionOrderStockDO> orderStockList = productionOrderStockService.selectListByMaterialCodes(null, materialCodes);

        // 2. 查询这些物料的实时库存（理论上一物料只有一条）
        List<RealTimeStockDO> realTimeStockList = realTimeStockService.selectListByMaterialCodes(materialCodes);


        // 3. 实时库存转 Map（key: 物料编码，value: 库存数量）
        Map<String, BigDecimal> stockMap = realTimeStockList.stream()
                .collect(Collectors.toMap(
                        RealTimeStockDO::getMaterialCode,
                        RealTimeStockDO::getInventoryQty,
                        BigDecimal::add // 防止极端情况重复
                ));

        // 4. 在途数量按物料汇总
        Map<String, BigDecimal> wipMap = orderStockList.stream()
                .collect(Collectors.toMap(
                        ProductionOrderStockDO::getMaterialCode,
                        ProductionOrderStockDO::getInventoryQty,
                        BigDecimal::add
                ));

        // 5. 构建结果（保证返回的顺序和入参 materialCodes 一致）
        return materialCodes.stream()
                .map(code -> {
                    MaterialOrderStockVO vo = new MaterialOrderStockVO();
                    vo.setMaterialCode(code);
                    vo.setWipQty(wipMap.getOrDefault(code, BigDecimal.ZERO));
                    vo.setStock(stockMap.getOrDefault(code, BigDecimal.ZERO));
                    return vo;
                })
                .collect(Collectors.toList());
    }

     /**
      * @description: 获得生产计划汇总分页
      * @param:
      * @return:
      * @author xiehuigang
      * @date: 2025/11/21 15:26
      */
    @Override
    public PageResult<ProductionPlanOrderRespVO> getProductionPlanOrderSummaryPage(ProductionPlanOrderPageReqVO pageReqVO) {
        buildOtherParams(pageReqVO);
        List<ProductionPlanOrderDO> planOrderDOList = productionPlanOrderMapper.selectListSummary(pageReqVO);
        long total = productionPlanOrderMapper.selectCountSummary(pageReqVO);
        PageResult<ProductionPlanOrderDO> result = new PageResult<>(planOrderDOList, total);
        PageResult<ProductionPlanOrderRespVO> respResult = BeanUtils.toBean(result, ProductionPlanOrderRespVO.class);
        return buildProductionPlanOrderRespVoOtherInfo(respResult, false);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public ProductionPlanOrderRespVO editShellType(Long id, Long produceLineId, String shellType){
        ProductionPlanOrderDO orderDO = productionPlanOrderMapper.selectById(id);
        if(orderDO == null){
            throw exception(PRODUCTION_PLAN_ORDER_NOT_EXISTS);
        }
        ProduceLineDO produceLineDO = produceLineMapper.selectById(produceLineId);
        ProduceLineShellTypeDO shellTypeDO = produceLineShellTypeMapper.selectFirstOne(ProduceLineShellTypeDO::getShellType, shellType);
        if(produceLineDO == null && shellTypeDO != null){
            produceLineDO = ProduceLineDO.builder()
                    .id(shellTypeDO.getProduceLineId())
                    .code(shellTypeDO.getProduceLineCode())
                    .shopFloorId(shellTypeDO.getWorkShopId())
                    .build();
        }
        if(produceLineDO != null) {
            productionPlanOrderMapper.updateById(ProductionPlanOrderDO.builder()
                    .id(id)
                    .workshopId(produceLineDO.getShopFloorId())
                    .produceLineId(produceLineDO.getId())
                    .build());
            if (shellTypeDO == null) {
                shellTypeDO = ProduceLineShellTypeDO.builder()
                        .shellType(shellType)
                        .workShopId(produceLineDO.getShopFloorId())
                        .produceLineId(produceLineDO.getId())
                        .produceLineCode(produceLineDO.getCode())
                        .build();
                produceLineShellTypeMapper.insert(shellTypeDO);
            } else {
                shellTypeDO.setWorkShopId(produceLineDO.getShopFloorId());
                shellTypeDO.setProduceLineId(produceLineId);
                shellTypeDO.setProduceLineCode(produceLineDO.getCode());
                shellTypeDO.setShellType(shellType);
                produceLineShellTypeMapper.updateById(shellTypeDO);
                produceLineShellTypeMapper.delete(new LambdaQueryWrapperX<ProduceLineShellTypeDO>()
                        .eq(ProduceLineShellTypeDO::getShellType, shellType)
                        .notIn(ProduceLineShellTypeDO::getId, shellTypeDO.getId()));
            }
        }
        if(StringUtils.isNotBlank(orderDO.getMaterialCode())){
            ErpProductDO erpProductDO = erpProductMapper.selectFirstOne(ErpProductDO::getMaterialCode, orderDO.getMaterialCode());
            if(erpProductDO != null){
                erpProductMapper.updateById(ErpProductDO.builder().id(erpProductDO.getId()).shellType(shellType).build());
            }else{
                erpProductMapper.insert(ErpProductDO.builder()
                        .materialCode(orderDO.getMaterialCode())
                        .shellType(shellType)
                        .build());
            }
            List<ProductionPlanOrderDO> list = productionPlanOrderMapper.selectList(new LambdaQueryWrapperX<ProductionPlanOrderDO>()
                    .eq(ProductionPlanOrderDO::getMaterialCode, orderDO.getMaterialCode())
                    .eq(ProductionPlanOrderDO::getOrderStatus, ProductionPlanOrderDO.OrderStatus.UN_SCHEDULE));
            if(CollectionUtil.isNotEmpty(list)){
                final Long workshopId = produceLineDO == null ? null : produceLineDO.getShopFloorId();
                final Long pdLineId = produceLineDO == null ? null : produceLineDO.getId();
                list.forEach(item -> {
                    productionPlanOrderMapper.updateById(ProductionPlanOrderDO.builder()
                            .id(item.getId())
                            .workshopId(workshopId)
                            .produceLineId(pdLineId)
                            .build());
                });
            }
        }
        ProductionPlanOrderRespVO respVO = BeanUtils.toBean(orderDO, ProductionPlanOrderRespVO.class);
        respVO.setWorkshopId(produceLineDO == null ? null : produceLineDO.getShopFloorId());
        respVO.setProduceLineId(produceLineDO == null ? null : produceLineDO.getId());
        respVO.setProduceLineCode(produceLineDO == null ? null : produceLineDO.getCode());
        respVO.setProduceLineName(produceLineDO == null ? null : produceLineDO.getName());
        return respVO;
    }
}