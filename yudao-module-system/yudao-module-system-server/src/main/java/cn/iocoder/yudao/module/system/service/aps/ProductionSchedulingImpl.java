package cn.iocoder.yudao.module.system.service.aps;


import cn.iocoder.yudao.module.system.api.aps.dto.SchedulePlanDTO;
import cn.iocoder.yudao.module.system.controller.admin.aps.vo.ProductionVO;
import cn.iocoder.yudao.module.system.controller.admin.saleorder.vo.SaleOrderMaterialVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.time.LocalDate;
import java.util.*;

/**
 * @author xiehuigang
 * @description: TODO
 * @date 2025/5/23 11:35
 */
@Service
@Validated
@Slf4j
public  class ProductionSchedulingImpl implements ProductionSchedulingService {

    //最大产能
    private static final int MAX_DAILY_CAPACITY = 40000;
    private static final int DAILY_MAX_CAPACITY = 40000;
    private static final int DAYS_BEFORE_DELIVERY = 10;

     /**
      * @description:  计划排产
      * @param:
      * @return:
      * @author xiehuigang
      * @date: 2025/5/23 11:38
      */
    @Override
    public List<ProductionVO> scheduleProduction(List<SchedulePlanDTO> schedulePlanDTOs) {
        // 按成品料号分组
        Map<String, List<SchedulePlanDTO>> groupedByMaterialNumber = new HashMap<>();
        for (SchedulePlanDTO dto : schedulePlanDTOs) {
            groupedByMaterialNumber.computeIfAbsent(dto.getMaterialNumber(), k -> new ArrayList<>()).add(dto);
        }

        List<ProductionVO> productionVOs = new ArrayList<>();
//        LocalDate today = LocalDate.now();
//        LocalDate today = LocalDate.now();
        LocalDate today = LocalDate.of(2025, 5, 1);

        for (Map.Entry<String, List<SchedulePlanDTO>> entry : groupedByMaterialNumber.entrySet()) {
            String materialNumber = entry.getKey();
            List<SchedulePlanDTO> dtos = entry.getValue();

            ProductionVO.ProductionVOBuilder productionVOBuilder = ProductionVO.builder()
                    .materialNumber(materialNumber);

            // 合并相同成品料号的排产计划
            Map<LocalDate, Integer> productionMap = new TreeMap<>();
            int dailyCapacityUsed = 0;
            for (SchedulePlanDTO dto : dtos) {
                LocalDate deliveryDate = LocalDate.parse(dto.getDeliveryDate());
                LocalDate startDate = deliveryDate.minusDays(10);
                if (startDate.isBefore(today)) {
                    startDate = today;
                }

                int orderCapacity = dto.getPlanCapacity() * dto.getChipCircuitCount();
                LocalDate currentDate = startDate;
                while (orderCapacity > 0) {
                    int availableCapacity = DAILY_MAX_CAPACITY - dailyCapacityUsed;
                    if (availableCapacity > 0) {
                        int toProduce = Math.min(availableCapacity, orderCapacity);
                        productionMap.put(currentDate, productionMap.getOrDefault(currentDate, 0) + toProduce / dto.getChipCircuitCount());
                        orderCapacity -= toProduce;
                        dailyCapacityUsed += toProduce;
                    }
                    if (dailyCapacityUsed >= DAILY_MAX_CAPACITY || orderCapacity > 0) {
                        currentDate = currentDate.plusDays(1);
                        dailyCapacityUsed = 0;
                    }
                }
            }

            // 回填其他属性
            SchedulePlanDTO firstDto = dtos.get(0);
            productionVOBuilder
                    .chipCircuitCount(firstDto.getChipCircuitCount())
                    .housing(firstDto.getHousing())
                    .specification(firstDto.getSpecification())
                    .deliveryDate(firstDto.getDeliveryDate());

            // 划分当前月和下个月的生产数据
            Map<LocalDate, Integer> currentMonthProduction = new TreeMap<>();
            Map<LocalDate, Integer> nextMonthProduction = new TreeMap<>();
            for (Map.Entry<LocalDate, Integer> productionEntry : productionMap.entrySet()) {
                LocalDate date = productionEntry.getKey();
                if (date.getMonthValue() == today.getMonthValue()) {
                    currentMonthProduction.put(date, productionEntry.getValue());
                } else if (date.getMonthValue() == today.getMonthValue() + 1) {
                    nextMonthProduction.put(date, productionEntry.getValue());
                }
            }

            productionVOBuilder
                    .currentMonthProduction(currentMonthProduction)
                    .nextMonthProduction(nextMonthProduction);

            productionVOs.add(productionVOBuilder.build());
        }

        // 按排产日期排序（这里以第一个排产日期为准）
        productionVOs.sort(Comparator.comparing(p -> {
            Map<LocalDate, Integer> production = p.getCurrentMonthProduction();
            if (!production.isEmpty()) {
                return production.keySet().iterator().next();
            }
            production = p.getNextMonthProduction();
            if (!production.isEmpty()) {
                return production.keySet().iterator().next();
            }
            return LocalDate.MAX;
        }));

        return productionVOs;

    }

    @Override
    public List<ProductionVO> scheduleProduction2(List<SaleOrderMaterialVO> saleOrderMaterialVOs) {
        // 按物料编码分组
        Map<String, List<SaleOrderMaterialVO>> groupedOrders = new HashMap<>();
        for (SaleOrderMaterialVO order : saleOrderMaterialVOs) {
            groupedOrders.computeIfAbsent(order.getMaterialCode(), k -> new ArrayList<>()).add(order);
        }

        List<ProductionVO> productionVOs = new ArrayList<>();
//        LocalDate today = LocalDate.now();
        LocalDate today = LocalDate.of(2025, 5, 1);

        for (Map.Entry<String, List<SaleOrderMaterialVO>> entry : groupedOrders.entrySet()) {
            String materialCode = entry.getKey();
            List<SaleOrderMaterialVO> orders = entry.getValue();

            // 按交货日期排序
            orders.sort(Comparator.comparing(SaleOrderMaterialVO::getEstimatedDeliveryDate));

            ProductionVO productionVO = ProductionVO.builder()
                    .materialNumber(materialCode)
                    .build();

            Map<LocalDate, Integer> currentMonthProduction = new TreeMap<>();
            int remainingCapacity = DAILY_MAX_CAPACITY;

            for (SaleOrderMaterialVO order : orders) {
                LocalDate startDate = LocalDate.parse(order.getEstimatedDeliveryDate()).minusDays(DAYS_BEFORE_DELIVERY);
                if (startDate.isBefore(today)) {
                    startDate = today;
                }

                int totalCapacityRequired = order.getPlanQty() * order.getChipChannels();
                LocalDate currentDate = startDate;

                while (totalCapacityRequired > 0) {
                    if (remainingCapacity >= totalCapacityRequired) {
                        currentMonthProduction.put(currentDate, currentMonthProduction.getOrDefault(currentDate, 0) + order.getPlanQty());
                        remainingCapacity -= totalCapacityRequired;
                        totalCapacityRequired = 0;
                    } else {
                        int qtyToProduce = remainingCapacity / order.getChipChannels();
                        currentMonthProduction.put(currentDate, currentMonthProduction.getOrDefault(currentDate, 0) + qtyToProduce);
                        totalCapacityRequired -= qtyToProduce * order.getChipChannels();
                        remainingCapacity = 0;
                        currentDate = currentDate.plusDays(1);
                        remainingCapacity = DAILY_MAX_CAPACITY;
                    }
                }
            }

            productionVO.setCurrentMonthProduction(currentMonthProduction);

            // 回填其他属性
            SaleOrderMaterialVO firstOrder = orders.get(0);
            productionVO.setProductSeries(firstOrder.getProductSeries()); // 根据实际情况填充
            productionVO.setWorkshop(firstOrder.getWorkshop()); // 根据实际情况填充
            productionVO.setChipType(firstOrder.getChipType()); // 根据实际情况填充
            productionVO.setSpecification(firstOrder.getSpecification());
            productionVO.setSeries(firstOrder.getSeries()); // 根据实际情况填充
            productionVO.setCustomer(firstOrder.getCustomerName());
            productionVO.setHousing(firstOrder.getShellType());
            productionVO.setChipCircuitCount(firstOrder.getChipChannels());
            productionVO.setTotalChips(0); // 根据实际情况填充
            productionVO.setDeliveryDate(firstOrder.getEstimatedDeliveryDate().toString());
            productionVO.setPendingOrder(0); // 根据实际情况填充
            productionVO.setShippingTarget(0); // 根据实际情况填充
            productionVO.setShippedQuantity(0); // 根据实际情况填充
            productionVO.setInventory(0); // 根据实际情况填充
            productionVO.setWip(0); // 根据实际情况填充
            productionVO.setToBeFed(0); // 根据实际情况填充
            productionVO.setChipGrade(""); // 根据实际情况填充
            productionVO.setBottleneck(""); // 根据实际情况填充
            productionVO.setWorkOrderType(""); // 根据实际情况填充
            productionVO.setNextMonthProduction(new HashMap<>());

            productionVOs.add(productionVO);
        }

        // 按排产日期排序
        productionVOs.sort(Comparator.comparing(vo -> {
            Map<LocalDate, Integer> production = vo.getCurrentMonthProduction();
            if (production.isEmpty()) {
                return LocalDate.MAX;
            }
            return production.keySet().iterator().next();
        }));

        return productionVOs;
    }
}
