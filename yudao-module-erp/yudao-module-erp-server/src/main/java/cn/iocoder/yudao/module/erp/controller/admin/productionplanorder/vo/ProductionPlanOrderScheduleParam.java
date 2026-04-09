/**
 * @author TianLong Liu
 * @date 2025-12-02 09:28:52
 * @description
 */

package cn.iocoder.yudao.module.erp.controller.admin.productionplanorder.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author TianLong Liu
 * @date 2025-12-02 09:28:52
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductionPlanOrderScheduleParam {

    List<Integer> ids; // 计划单ID

    List<Integer> scheduleTypes; // 排产类型

    public static final class ScheduleType {
        public static final int BY_DELIVERY_TIME = 0;       // 按交付时间
        public static final int BY_PRODUCTION_CAPACITY = 1; // 按产能
        public static final int BY_MATERIAL_KITTED = 2;     // 按物料齐套
        public static final int BY_PERSONNEL = 3;           // 按人员
        public static final int REDUCE_INVENTORY_WIP = 4;           // 减库存和在制

    }
}
