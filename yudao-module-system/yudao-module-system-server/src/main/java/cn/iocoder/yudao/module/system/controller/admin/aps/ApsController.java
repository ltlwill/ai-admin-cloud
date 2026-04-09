package cn.iocoder.yudao.module.system.controller.admin.aps;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.module.system.api.aps.dto.SchedulePlanDTO;
import cn.iocoder.yudao.module.system.controller.admin.aps.vo.ProductionVO;
import cn.iocoder.yudao.module.system.controller.admin.saleorder.vo.SaleOrderMaterialVO;
import cn.iocoder.yudao.module.system.service.aps.ProductionSchedulingService;
import cn.iocoder.yudao.module.system.service.saleorder.SaleOrderService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - 排产")
@RestController
@RequestMapping("/system/aps")
@Validated
public class ApsController {

    @Resource
    private ProductionSchedulingService productionSchedulingService;
//    @Resource
//    private SaleOrderMapper saleOrderMapper;
    @Resource
    SaleOrderService saleOrderService;

    @PostMapping("/schedulingPd")
    @Operation(summary = "生产排产")
    public CommonResult<List<ProductionVO>> schedulingPd(@RequestBody List<SchedulePlanDTO> schedules) {
        List<SchedulePlanDTO> schedulesTemps = new ArrayList<>();

        SchedulePlanDTO planTemp1 = SchedulePlanDTO.builder()
                .planCapacity(46)
                .chipCircuitCount(22)
                .deliveryDate("2025-06-15")
                .housing("23PQ")
                .materialNumber("D01AA1950").build();
        schedulesTemps.add(planTemp1);

        SchedulePlanDTO planTemp2 = SchedulePlanDTO.builder()
                .planCapacity(114)
                .chipCircuitCount(21)
                .deliveryDate("2025-06-15")
                .housing("23PQ")
                .materialNumber("D01AA1951").build();
        schedulesTemps.add(planTemp2);

//        SchedulePlanDTO planTemp3 = SchedulePlanDTO.builder()
//                .planCapacity(505)
//                .chipCircuitCount(23)
//                .deliveryDate("2025-05-20")
//                .housing("23PQ")
//                .materialNumber("D01AA1966").build();
//        schedulesTemps.add(planTemp3);



//        SchedulePlanDTO planTemp4 = SchedulePlanDTO.builder()
//                .planCapacity(144)
//                .chipCircuitCount(22)
//                .deliveryDate("2025-05-20")
//                .housing("23PQ-V7")
//                .materialNumber("D01AA1617-V2").build();
//        schedulesTemps.add(planTemp4);

        SchedulePlanDTO planTemp5 = SchedulePlanDTO.builder()
                .planCapacity(24)
                .chipCircuitCount(23)
                .deliveryDate("2025-06-15")
                .housing("23PZE-R3")
                .materialNumber("D01AA1235").build();
        schedulesTemps.add(planTemp5);


        SchedulePlanDTO planTemp6 = SchedulePlanDTO.builder()
                .planCapacity(100)
                .chipCircuitCount(14)
                .specification("915B280135")
                .deliveryDate("2025-05-31")
                .housing("14PZ-R3")
                .materialNumber("D01AA1296").build();
        schedulesTemps.add(planTemp6);

//        SchedulePlanDTO planTemp7 = SchedulePlanDTO.builder()
//                .planCapacity(2000)
//                .chipCircuitCount(2)
//                .specification("DPLM-V30-915-105")
//                .deliveryDate("2025-06-15")
//                .housing("3X-T ")
//                .materialNumber("D01AA176").build();
//        schedulesTemps.add(planTemp7);

        SchedulePlanDTO planTemp8 = SchedulePlanDTO.builder()
                .planCapacity(14)
                .chipCircuitCount(32)
                .specification("793240200")
                .deliveryDate("2025-06-18")
                .housing("32XP")
                .materialNumber("D01AA699").build();
        schedulesTemps.add(planTemp8);

//        SchedulePlanDTO planTemp9 = SchedulePlanDTO.builder()
//                .planCapacity(72)
//                .chipCircuitCount(22)
//                .specification("793180200")
//                .deliveryDate("2025-06-18")
//                .housing("22XNP")
//                .materialNumber("D01AA485").build();
//        schedulesTemps.add(planTemp9);


        SchedulePlanDTO planTemp10 = SchedulePlanDTO.builder()
                .planCapacity(50)
                .chipCircuitCount(11)
                .specification("915D300220")
                .deliveryDate("2025-06-10")
                .housing("12XS-R3")
                .materialNumber("D01AA1220").build();
        schedulesTemps.add(planTemp10);


//        SchedulePlanDTO planTemp11 = SchedulePlanDTO.builder()
//                .planCapacity(200)
//                .chipCircuitCount(4)
//                .specification("WS878030200S-T")
//                .deliveryDate("2025-06-25")
//                .housing("V4")
//                .materialNumber("D01AA457").build();
//        schedulesTemps.add(planTemp11);


//        SchedulePlanDTO planTemp12 = SchedulePlanDTO.builder()
//                .planCapacity(100)
//                .chipCircuitCount(3)
//                .specification("940030105-I")
//                .deliveryDate("2025-06-03")
//                .housing("3XC")
//                .materialNumber("D01AA1417").build();
//        schedulesTemps.add(planTemp12);


//        SchedulePlanDTO planTemp5 = SchedulePlanDTO.builder()
//                .planCapacity()
//                .chipCircuitCount()
//                .specification("")
//                .deliveryDate("")
//                .housing("")
//                .materialNumber("").build();
//        schedulesTemps.add(planTemp5);


        // 创建排产器
        //ArrayList<ProductionVO> productionVOS = (ArrayList<ProductionVO>) productionSchedulerService.generateSchedules(schedules);
//        List<SaleOrderDO> saleOrderDOs = saleOrderMapper.selectList(new LambdaQueryWrapper<>());

//        saleOrderDOs.forEach(saleOrderDO -> {
//            SchedulePlanDTO planTemp = SchedulePlanDTO.builder()
//                    .planCapacity(saleOrderDO.getPlanCapacity())
//                    .chipCircuitCount(saleOrderDO.getChipCircuitCount())
//                    .specification(saleOrderDO.getSpecification())
//                    .deliveryDate(saleOrderDO.getDeliveryDate())
//                    .housing(saleOrderDO.getHousing())
//                    .materialNumber(saleOrderDO.getMaterialNumber()).build();
//            schedulesTemps.add(planTemp);
//                });
        List<SaleOrderMaterialVO> saleOrderMaterialVOs = saleOrderService.qyuerySaleOrderMaterialList();

//        List<ProductionVO> productionVOs = productionSchedulingService.scheduleProduction(schedulesTemps);
        List<ProductionVO> productionVOs = productionSchedulingService.scheduleProduction2(saleOrderMaterialVOs);
        return success(productionVOs);
    }

}
