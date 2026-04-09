package cn.iocoder.yudao.module.erp.service.productionplanorderschedule;

import cn.hutool.core.collection.CollectionUtil;
import cn.iocoder.yudao.module.erp.controller.admin.product.vo.product.ErpProductRespVO;
import cn.iocoder.yudao.module.erp.controller.admin.productionplanorder.vo.ProductionPlanOrderRespVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.produceline.ProduceLineDO;
import cn.iocoder.yudao.module.erp.dal.dataobject.product.ErpProductDO;
import cn.iocoder.yudao.module.erp.dal.dataobject.productionplanorder.ProductionPlanOrderDO;
import cn.iocoder.yudao.module.erp.dal.dataobject.shopfloor.ShopFloorDO;
import cn.iocoder.yudao.module.erp.dal.mysql.produceline.ProduceLineMapper;
import cn.iocoder.yudao.module.erp.dal.mysql.product.ErpProductMapper;
import cn.iocoder.yudao.module.erp.dal.mysql.productionplanorder.ProductionPlanOrderMapper;
import cn.iocoder.yudao.module.erp.dal.mysql.shopfloor.ShopFloorMapper;
import cn.iocoder.yudao.module.erp.dal.mysql.workingprocedure.WorkingProcedureMapper;
import com.alibaba.nacos.common.utils.StringUtils;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.util.CollectionUtils;
import org.springframework.validation.annotation.Validated;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

import cn.iocoder.yudao.module.erp.controller.admin.productionplanorderschedule.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.productionplanorderschedule.ProductionPlanOrderScheduleDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.erp.dal.mysql.productionplanorderschedule.ProductionPlanOrderScheduleMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.erp.enums.ErrorCodeConstants.*;

/**
 * 生产计划单排产 Service 实现类
 *
 * @author 星汉管理员
 */
@Service
@Validated
public class ProductionPlanOrderScheduleServiceImpl implements ProductionPlanOrderScheduleService {

    @Resource
    private ProductionPlanOrderScheduleMapper productionPlanOrderScheduleMapper;

    @Resource
    private WorkingProcedureMapper workingProcedureMapper;

    @Resource
    private ErpProductMapper erpProductMapper;

    @Resource
    private ProductionPlanOrderMapper productionPlanOrderMapper;

    @Resource
    private ProduceLineMapper produceLineMapper;

    @Resource
    private ShopFloorMapper shopFloorMapper;


    @Override
    public Long createProductionPlanOrderSchedule(ProductionPlanOrderScheduleSaveReqVO createReqVO) {
        // 插入
        ProductionPlanOrderScheduleDO productionPlanOrderSchedule = BeanUtils.toBean(createReqVO, ProductionPlanOrderScheduleDO.class);
        productionPlanOrderScheduleMapper.insert(productionPlanOrderSchedule);
        // 返回
        return productionPlanOrderSchedule.getId();
    }

    /**
     * 批量插入
     * @param scheduleDO
     * @return
     */
    @Override
    public Boolean insertBatchProductionPlanOrderSchedule(List<ProductionPlanOrderScheduleDO> scheduleDO) {
        return productionPlanOrderScheduleMapper.insertBatch(scheduleDO);
    }

    @Override
    public void updateProductionPlanOrderSchedule(ProductionPlanOrderScheduleSaveReqVO updateReqVO) {
        // 校验存在
        validateProductionPlanOrderScheduleExists(updateReqVO.getId());
        // 更新
        ProductionPlanOrderScheduleDO updateObj = BeanUtils.toBean(updateReqVO, ProductionPlanOrderScheduleDO.class);
        productionPlanOrderScheduleMapper.updateById(updateObj);
    }

    @Override
    public void deleteProductionPlanOrderSchedule(Long id) {
        // 校验存在
        validateProductionPlanOrderScheduleExists(id);
        // 删除
        productionPlanOrderScheduleMapper.deleteById(id);
    }

    private void validateProductionPlanOrderScheduleExists(Long id) {
        if (productionPlanOrderScheduleMapper.selectById(id) == null) {
            throw exception(PRODUCTION_PLAN_ORDER_SCHEDULE_NOT_EXISTS);
        }
    }

    @Override
    public ProductionPlanOrderScheduleDO getProductionPlanOrderSchedule(Long id) {
        return productionPlanOrderScheduleMapper.selectById(id);
    }

    @Override
    public PageResult<ProductionPlanOrderScheduleDO> getProductionPlanOrderSchedulePage(ProductionPlanOrderSchedulePageReqVO pageReqVO) {
        return productionPlanOrderScheduleMapper.selectPage(pageReqVO);
    }

    @Override
    public PageResult<ProductionPlanOrderScheduleRespVO> getProductionPlanOrderSchedulePageByCustom(ProductionPlanOrderSchedulePageReqVO pageReqVO){
        PageResult<ProductionPlanOrderScheduleDO> result = productionPlanOrderScheduleMapper.selectPage(pageReqVO);
        PageResult<ProductionPlanOrderScheduleRespVO> respResult = BeanUtils.toBean(result, ProductionPlanOrderScheduleRespVO.class);
        if (CollectionUtil.isEmpty(respResult.getList())) {
            return respResult;
        }
        List<ProductionPlanOrderScheduleRespVO> voList = respResult.getList();
        Set<String> orderNos = voList.stream()
                .filter(d -> StringUtils.isNotBlank(d.getOrderNo()))
                .map(ProductionPlanOrderScheduleRespVO::getOrderNo)
                .collect(Collectors.toSet());
        List<ProductionPlanOrderDO> planOrderDOList = productionPlanOrderMapper.selectList(new LambdaQueryWrapper<ProductionPlanOrderDO>()
                .in(ProductionPlanOrderDO::getOrderNo, orderNos));
        Map<String,ProductionPlanOrderDO> planOrderDOMap = Optional.ofNullable(planOrderDOList)
                .orElse(Collections.emptyList())
                .stream()
                .collect(Collectors.toMap(ProductionPlanOrderDO::getOrderNo, Function.identity(), (o1, o2) -> o2));
        List<String> materialCodes = voList.stream()
                .filter(d -> StringUtils.isNotBlank(d.getMaterialCode()))
                .map(ProductionPlanOrderScheduleRespVO::getMaterialCode)
                .distinct()
                .collect(Collectors.toList());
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
        List<Long> produceLineIds = voList.stream()
                .filter(d -> d.getProduceLineId() != null)
                .map(ProductionPlanOrderScheduleRespVO::getProduceLineId)
                .collect(Collectors.toList());
        List<ProduceLineDO> produceLineDOList = CollectionUtils.isEmpty(produceLineIds) ? null : produceLineMapper.selectList(new LambdaQueryWrapper<ProduceLineDO>().in(ProduceLineDO::getId, produceLineIds));
        Map<Long, ProduceLineDO> produceLineMap = Optional.ofNullable(produceLineDOList)
                .orElse(Collections.emptyList())
                .stream()
                .collect(Collectors.toMap(ProduceLineDO::getId, Function.identity(), (o1, o2) -> o2));
        List<Long> workShopIds = voList.stream()
                .filter(d -> d.getWorkshopId() != null)
                .map(ProductionPlanOrderScheduleRespVO::getWorkshopId)
                .collect(Collectors.toList());
        List<ShopFloorDO> shopFloorDOList = CollectionUtils.isEmpty(workShopIds) ? null : shopFloorMapper.selectList(new LambdaQueryWrapper<ShopFloorDO>().in(ShopFloorDO::getId, workShopIds));
        Map<Long, ShopFloorDO> workShopMap = Optional.ofNullable(shopFloorDOList)
                .orElse(Collections.emptyList())
                .stream()
                .collect(Collectors.toMap(ShopFloorDO::getId, Function.identity(), (o1, o2) -> o2));
        voList.forEach(d -> {
            ProductionPlanOrderDO planOrderDO = planOrderDOMap.get(d.getOrderNo());
            if(planOrderDO != null){
                d.setProductLine(planOrderDO.getProductLine());
            }
            ErpProductDO productDO = productDOMap.get(d.getMaterialCode());
            if(productDO != null){
                d.setErpProduct(BeanUtils.toBean(productDO, ErpProductRespVO.class));
            }
            String wipQty = wipMap.get(d.getMaterialCode());
            d.setWipQty(StringUtils.isBlank(wipQty) ? null : Integer.valueOf(wipQty));
            ProduceLineDO produceLineDO = produceLineMap.get(d.getProduceLineId());
            if(produceLineDO != null){
                d.setProduceLineCode(produceLineDO.getCode());
                d.setProduceLineName(produceLineDO.getName());
            }
            ShopFloorDO shopFloorDO = workShopMap.get(d.getWorkshopId());
            if(shopFloorDO != null){
                d.setWorkshopName(shopFloorDO.getName());
            }
        });
        return respResult;
    }

     /**
      * @description: 删除排产订单
      * @param:
      * @return:
      * @author xiehuigang
      * @date: 2025/10/10 16:38
      */
    @Override
    public void deletePlanOrderSchedule() {
        LambdaQueryWrapper<ProductionPlanOrderScheduleDO> queryWrapper = new LambdaQueryWrapper<ProductionPlanOrderScheduleDO>()
                .eq(ProductionPlanOrderScheduleDO::getSealedStatus, 0);
        productionPlanOrderScheduleMapper.delete(queryWrapper);
    }

    /**
      * @description: 封存计划单排产
      * @param:
      * @return:
      * @author xiehuigang
      * @date: 2025/10/10 16:38
      */
    @Override
    public int updateProducePlanOrderSchedule() {
        LocalDate tomorrow = LocalDate.now().plusDays(1);
        LambdaUpdateWrapper<ProductionPlanOrderScheduleDO> updateWrapper = new LambdaUpdateWrapper<>();
        updateWrapper.eq(ProductionPlanOrderScheduleDO::getSealedStatus, 0)
                .eq(ProductionPlanOrderScheduleDO::getOnlineTime, tomorrow)
                .set(ProductionPlanOrderScheduleDO::getSealedStatus, 1);
       int count = productionPlanOrderScheduleMapper.update(null, updateWrapper);
       return count;
    }

     /**
      * @description:  排产订单汇总
      * @param:
      * @return:
      * @author xiehuigang
      * @date: 2025/10/20 15:16
      */
    @Override
    public List<ProductionPlanOrderScheduleDailyRespVO> dailySummary(ProductionPlanOrderScheduleDailyReqVO reqVO) {

        List<ProductionPlanOrderScheduleDailyRespVO> list = productionPlanOrderScheduleMapper.dailySummary(reqVO);
        return list;
    }

}