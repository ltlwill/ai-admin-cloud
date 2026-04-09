package cn.iocoder.yudao.module.erp.service.schedule;

import cn.hutool.core.util.StrUtil;
import cn.iocoder.yudao.module.erp.controller.admin.productionplanorder.vo.ProductionPlanOrderPruductVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.ageingtime.AgeingTimeDO;
import cn.iocoder.yudao.module.erp.dal.dataobject.produceline.ProduceLineDO;
import cn.iocoder.yudao.module.erp.dal.dataobject.productionavailableproduct.ProductionAvailableProductDO;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.util.CollectionUtils;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;
import cn.iocoder.yudao.module.erp.controller.admin.schedule.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.schedule.ErpScheduleOrderDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.erp.dal.mysql.schedule.ErpScheduleOrderMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.erp.enums.ErrorCodeConstants.*;

/**
 * ERP排产计划 Service 实现类
 *
 * @author 星汉管理员
 */
@Service
@Validated
public class ErpScheduleOrderServiceImpl implements ErpScheduleOrderService {

    @Resource
    private ErpScheduleOrderMapper scheduleOrderMapper;


    private static final int DAILY_CAPACITY = 480;
    private static final long WORKSHOP_ID = 1004;
    private static final int DAYS_BEFORE_DELIVERY = 4;
    private static final long PRODUCELINE_ID = 1006;
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    @Override
    public Integer createScheduleOrder(ErpScheduleOrderSaveReqVO createReqVO) {
        // 插入
        ErpScheduleOrderDO scheduleOrder = BeanUtils.toBean(createReqVO, ErpScheduleOrderDO.class);
        scheduleOrderMapper.insert(scheduleOrder);

        // 返回
        return scheduleOrder.getId();
    }

    /**
     * 批量插入
     *
     * @param scheduleOrderDOs 排产计划列表
     * @return 是否成功
     */
    @Override
    public Boolean insertBatchScheduleOrder(List<ErpScheduleOrderDO> scheduleOrderDOs) {
        return scheduleOrderMapper.insertBatch(scheduleOrderDOs);
    }

    @Override
    public void updateScheduleOrder(ErpScheduleOrderSaveReqVO updateReqVO) {
        // 校验存在
        validateScheduleOrderExists(updateReqVO.getId());
        // 更新
        ErpScheduleOrderDO updateObj = BeanUtils.toBean(updateReqVO, ErpScheduleOrderDO.class);
        scheduleOrderMapper.updateById(updateObj);
    }

    @Override
    public void deleteScheduleOrder(Integer id) {
        // 校验存在
        validateScheduleOrderExists(id);
        // 删除
        scheduleOrderMapper.deleteById(id);
    }

    private void validateScheduleOrderExists(Integer id) {
        if (scheduleOrderMapper.selectById(id) == null) {
            throw exception(SCHEDULE_ORDER_NOT_EXISTS);
        }
    }

    @Override
    public ErpScheduleOrderDO getScheduleOrder(Integer id) {
        return scheduleOrderMapper.selectById(id);
    }

    @Override
    public PageResult<ErpScheduleOrderDO> getScheduleOrderPage(ErpScheduleOrderPageReqVO pageReqVO) {
        return scheduleOrderMapper.selectPage(pageReqVO);
    }

    @Override
    public List<ErpScheduleOrderDO> getScheduleOrderList(ErpScheduleOrderPageReqVO reqVO){
        return scheduleOrderMapper.selectScheduleOrderList(reqVO);
    }

    /**
     * 生产排产
     *
     * @return 排产结果
     */
    @Override
    public List<ErpScheduleOrderDO> doSchedulingPd(List<ProductionPlanOrderPruductVO> saleOrderMaterialVOs) {

        List<ErpScheduleOrderDO> erpScheduleOrderDOs = new ArrayList<>();

        // 按物料编码分组
        Map<String, List<ProductionPlanOrderPruductVO>> groupedByMaterialCode = new HashMap<>();
        for (ProductionPlanOrderPruductVO vo : saleOrderMaterialVOs) {
            groupedByMaterialCode.computeIfAbsent(vo.getMaterialCode(), k -> new ArrayList<>()).add(vo);
        }

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        // 遍历每个物料编码分组
        for (Map.Entry<String, List<ProductionPlanOrderPruductVO>> entry : groupedByMaterialCode.entrySet()) {
            String materialCode = entry.getKey();
            List<ProductionPlanOrderPruductVO> group = entry.getValue();

            // 按交货日期排序
            group.sort(Comparator.comparing(vo -> LocalDate.parse(vo.getEstimatedDeliveryDate(), formatter)));

            for (ProductionPlanOrderPruductVO vo : group) {
                int remainingQty = vo.getPlanQty();
                LocalDate deliveryDate = LocalDate.parse(vo.getEstimatedDeliveryDate(), formatter);
                LocalDate latestCompleteDate = deliveryDate.minusDays(DAYS_BEFORE_DELIVERY);

                LocalDate currentDate = latestCompleteDate;
                List<ErpScheduleOrderDO> tempScheduleOrders = new ArrayList<>();

                while (remainingQty > 0) {
                    int dailyProduction = Math.min(remainingQty, DAILY_CAPACITY);

                    ErpScheduleOrderDO scheduleOrder = ErpScheduleOrderDO.builder()
                            .workNo(vo.getOrderNo())
                            .orderType(1) // 假设为普通工单
                            .produceLineId(PRODUCELINE_ID)
                            .productionPlanNo(vo.getProductionPlanNo())
                            .materialCode(materialCode)
                            .materialName(vo.getMaterialName())
                            .specModel(vo.getSpecModel())
                            .workshopId(WORKSHOP_ID)
                            .scheduleQty(dailyProduction)
                            .startWorkDate(currentDate.minusDays(3).toString())
                            .completeWorkDate(currentDate.toString())
                            .estimatedDeliveryDate(vo.getEstimatedDeliveryDate())
                            .remark(vo.getSpecModel())
                            .build();

                    tempScheduleOrders.add(scheduleOrder);

                    remainingQty -= dailyProduction;
                    currentDate = currentDate.minusDays(1);
                }

                // 反转临时列表以确保开工日期从早到晚
                Collections.reverse(tempScheduleOrders);

                // 设置正确的开工和完工日期
                if (!tempScheduleOrders.isEmpty()) {
                    tempScheduleOrders.get(0).setStartWorkDate(tempScheduleOrders.get(0).getStartWorkDate());
                    tempScheduleOrders.get(tempScheduleOrders.size() - 1).setCompleteWorkDate(latestCompleteDate.toString());
                }

                erpScheduleOrderDOs.addAll(tempScheduleOrders);

                // 回填属性
                vo.setRemainingQty(0); // 假设排产后剩余待交付数量为 0
            }
        }
        // 按开工日期正序排序
        Collections.sort(erpScheduleOrderDOs, Comparator.comparing(ErpScheduleOrderDO::getStartWorkDate));

        return erpScheduleOrderDOs;
    }


    @Override
    public List<ErpScheduleOrderDO> doScheduling(List<ProduceLineDO> produceLineDOList, List<ProductionAvailableProductDO> productionAvailableProductDOList, List<ProductionPlanOrderPruductVO> saleOrderMaterialVOs,List<AgeingTimeDO> ageingTimeDOList) {
        List<ErpScheduleOrderDO> erpScheduleOrderDOs = new ArrayList<>();

        // 按物料编码分组销售订单
        Map<String, List<ProductionPlanOrderPruductVO>> materialGroup = new HashMap<>();
        for (ProductionPlanOrderPruductVO order : saleOrderMaterialVOs) {
            materialGroup.computeIfAbsent(order.getMaterialCode(), k -> new ArrayList<>()).add(order);
        }

        // 按产线 ID 分组可生产产品信息
        Map<Long, List<ProductionAvailableProductDO>> lineProductMap = new HashMap<>();
        for (ProductionAvailableProductDO availableProduct : productionAvailableProductDOList) {
            lineProductMap.computeIfAbsent(availableProduct.getProduceLineId(), k -> new ArrayList<>()).add(availableProduct);
        }

        // 找出可以生产特定壳体类型的产线和其他产线
        Set<Long> specificProduceLineIds = new HashSet<>();
        for (ProductionAvailableProductDO availableProduct : productionAvailableProductDOList) {
            specificProduceLineIds.add(availableProduct.getProduceLineId());
        }
        List<ProduceLineDO> specificProduceLines = new ArrayList<>();
        List<ProduceLineDO> otherProduceLines = new ArrayList<>();
        for (ProduceLineDO line : produceLineDOList) {
            if (specificProduceLineIds.contains(line.getId())) {
                specificProduceLines.add(line);
            } else {
                otherProduceLines.add(line);
            }
        }

        // 为每个物料编码组分配产线
        for (Map.Entry<String, List<ProductionPlanOrderPruductVO>> entry : materialGroup.entrySet()) {
            String materialCode = entry.getKey();
            List<ProductionPlanOrderPruductVO> orders = entry.getValue();
            ProductionPlanOrderPruductVO firstOrder = orders.get(0);
            String shellType = firstOrder.getShellType();

            ProduceLineDO suitableLine = null;
            // 先尝试在特定产线中找合适的产线
            for (ProduceLineDO line : specificProduceLines) {
                List<ProductionAvailableProductDO> availableProducts = lineProductMap.get(line.getId());
                if (canProduce(shellType, availableProducts)) {
                    suitableLine = line;
                    break;
                }
            }
            // 如果特定产线没有合适的，尝试其他产线
            if (suitableLine == null) {
                if (!otherProduceLines.isEmpty()) {
                    suitableLine = otherProduceLines.get(0);
                }
            }

            if (suitableLine != null) {
                scheduleOrders(orders, suitableLine, erpScheduleOrderDOs,ageingTimeDOList);
            }
        }
        return erpScheduleOrderDOs;
    }
    private boolean canProduce(String shellType, List<ProductionAvailableProductDO> availableProducts) {
        if (availableProducts == null) {
            return false;
        }
        for (ProductionAvailableProductDO availableProduct : availableProducts) {
            if (StrUtil.isNotEmpty(shellType) && shellType.startsWith(availableProduct.getModelName())) {
                return true;
            }
        }
        return false;
    }

    private void scheduleOrders(List<ProductionPlanOrderPruductVO> orders, ProduceLineDO produceLine,
                                List<ErpScheduleOrderDO> erpScheduleOrderDOs,List<AgeingTimeDO> ageingTimeDOList) {
        BigDecimal dailyCapacity = produceLine.getMinCapacityQty();
        BigDecimal productionCycle = produceLine.getProductionCycle();

        for (ProductionPlanOrderPruductVO order : orders) {
//            BigDecimal planQty = new BigDecimal(order.getPlanQty());
//            BigDecimal daysNeeded = planQty.divide(dailyCapacity, 0, BigDecimal.ROUND_UP);
            int remainingQty = order.getPlanQty();
            LocalDate estimatedDeliveryDate = LocalDate.parse(order.getEstimatedDeliveryDate(), DATE_FORMATTER);
            LocalDate completeWorkDate = estimatedDeliveryDate.minusDays(4);
            final LocalDate[] startWorkDate = {completeWorkDate.minusDays(productionCycle.longValue())};
            final LocalDate[] startWorkDateTem = {startWorkDate[0]};
            //老化时间
            ageingTimeDOList.forEach(t->{
                if(StrUtil.isNotEmpty(order.getStandard()) && order.getStandard().equals(t.getStandard())){
                    startWorkDateTem[0] = startWorkDateTem[0].minusDays(t.getAgeingTime().longValue());
            }});
            startWorkDate[0] = startWorkDateTem[0];
            while (remainingQty > 0) {
                int dailyProduction = Math.min(remainingQty, dailyCapacity.intValue());
            ErpScheduleOrderDO scheduleOrder = ErpScheduleOrderDO.builder()
                    .workNo(order.getOrderNo())
                    .productionPlanNo(order.getProductionPlanNo())
                    .orderType(1)
                    .materialCode(order.getMaterialCode())
                    .materialName(order.getMaterialName())
                    .specModel(order.getSpecModel())
                    .workshopId(produceLine.getShopFloorId())
                    .produceLineId(produceLine.getId())
                    .scheduleQty(dailyProduction)
                    .startWorkDate(startWorkDate[0].format(DATE_FORMATTER))
                    .completeWorkDate(completeWorkDate.format(DATE_FORMATTER))
                    .remark(order.getGeneralNotes())
                    .estimatedDeliveryDate(order.getEstimatedDeliveryDate())
                    .shellType(order.getShellType())
                    .planSerialNo(order.getSerialNo())
                    .build();

            erpScheduleOrderDOs.add(scheduleOrder);
            order.setOrderStatus(1); // 标记为已排产
                remainingQty -= dailyProduction;
                startWorkDate[0] = startWorkDate[0].minusDays(1);
                completeWorkDate = completeWorkDate.minusDays(1);
        }}
    }

     /**
      * @description: 再次排产
      * @param:
      * @return:
      * @author xiehuigang
      * @date: 2025/7/3 19:51
      */
     @Override
    @Transactional
    public List<ErpScheduleOrderDO>  reschedule( List<ErpScheduleOrderDO> newScheduleOrders) {


        // 查询数据库中现有的排产记录
        List<ErpScheduleOrderDO> existingScheduleOrders = scheduleOrderMapper.selectList(null);

        // 构建新排产计划的映射，方便查找
        Map<String, ErpScheduleOrderDO> newScheduleMap = new HashMap<>();
        for (ErpScheduleOrderDO newOrder : newScheduleOrders) {
            String key = newOrder.getPlanSerialNo();
            newScheduleMap.put(key, newOrder);
        }

        // 构建现有排产记录的映射，方便查找
        Map<String, ErpScheduleOrderDO> existingScheduleMap = new HashMap<>();
        for (ErpScheduleOrderDO existingOrder : existingScheduleOrders) {
            String key = existingOrder.getPlanSerialNo();
            existingScheduleMap.put(key, existingOrder);
        }

        // 处理需要更新的记录
        for (Map.Entry<String, ErpScheduleOrderDO> entry : newScheduleMap.entrySet()) {
            String key = entry.getKey();
            ErpScheduleOrderDO newOrder = entry.getValue();
            ErpScheduleOrderDO existingOrder = existingScheduleMap.get(key);

            if (existingOrder != null) {
                // 如果记录已存在，更新排产信息
                existingOrder.setWorkNo(newOrder.getWorkNo());
                existingOrder.setOrderType(newOrder.getOrderType());
                existingOrder.setWorkshopId(newOrder.getWorkshopId());
                existingOrder.setProduceLineId(newOrder.getProduceLineId());
                existingOrder.setScheduleQty(newOrder.getScheduleQty());
                existingOrder.setStartWorkDate(newOrder.getStartWorkDate());
                existingOrder.setCompleteWorkDate(newOrder.getCompleteWorkDate());
                existingOrder.setEstimatedDeliveryDate(newOrder.getEstimatedDeliveryDate());
                scheduleOrderMapper.updateById(existingOrder);
            } else {
                // 如果记录不存在，插入新记录
                scheduleOrderMapper.insert(newOrder);
            }
        }

        // 处理需要删除的记录
        for (Map.Entry<String, ErpScheduleOrderDO> entry : existingScheduleMap.entrySet()) {
            String key = entry.getKey();
            if (!newScheduleMap.containsKey(key)) {
                ErpScheduleOrderDO existingOrder = entry.getValue();
                scheduleOrderMapper.deleteById(existingOrder.getId());
            }
        }
        return newScheduleOrders;
    }

    public List<ErpScheduleOrderDO> selectByPlanNoList(List<String> planNos){
        if(CollectionUtils.isEmpty(planNos)){
            return null;
        }
        return scheduleOrderMapper.selectByPlanNoList(planNos);
    }

}