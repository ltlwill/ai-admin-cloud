/**
 * @author TianLong Liu
 * @date 2025-08-06 09:02:20
 * @description
 */

package cn.iocoder.yudao.module.erp.controller.admin.product.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * @author TianLong Liu
 * @date 2025-08-06 09:02:20
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ErpMaterialDTO {

    @NotNull(message = "物料编码不能为空")
    private String materialCode; // 物料编码
    @NotNull(message = "物料名称不能为空")
    private String materialName; // 物料名称
    private String materialVersion; // 物料版本
//    @NotNull(message = "规格型号不能为空")
    private String specModel; // 规格型号
    private String dataStatus; // 数据状态
    private String disableStatus; // 禁用状态
    private String materialProps; // 物料属性
    private String unit; // 基本单位
    private String used; // 是否使用
    private String synced; // 是否已同步
    private String groupId; // 分组ID
    private String groupName; // 分组名称
    private String parentGroupId; // 父分组ID
    private String parentGroupName; // 父分组名称
    private BigDecimal minStock; // 最小库存
    private BigDecimal maxStock; // 最大库存
//    @NotNull(message = "安全库存不能为空")
    private BigDecimal safetyStock; // 安全库存
//    @NotNull(message = "芯片路数不能为空")
    private String chipChannels; // 芯片路数
//    @NotNull(message = "壳体类型不能为空")
    private String shellType; // 壳体类型
    private String workshop; // 生产车间
    private String chipType; // 芯片类型
    private String series; // 芯片系列
    private String productSeries; // 产品系列
    private String productLine; // 产线
}
