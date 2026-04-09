/**
 * @author TianLong Liu
 * @date 2025-08-05 11:59:36
 * @description
 */

package cn.iocoder.yudao.module.erp.controller.admin.sale.dto.order;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.math.BigDecimal;

/**
 * @author TianLong Liu
 * @date 2025-08-05 11:59:36
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ErpSaleOrderDTO {

    @Schema(description = "单据编号", example = "1111")
    @NotNull(message = "单据编号不能为空")
    private String no;

    @Schema(description = "下单时间", example = "2025/10/01")
    @NotNull(message = "下单时间不能为空")
    private String orderTime;

    @Schema(description = "单据状态：0-创建 1-审核中 2-已审核", example = "1")
    private Integer approvalStatus;

    @Schema(description = "客户编码", example = "1111")
    private String customerCode;

    @Schema(description = "客户名称", example = "张三")
    private String customerName;

    @Schema(description = "销售员", example = "王五")
    private String saleUserName;

    @Schema(description = "业务终止状态：0-业务终止 1-正常", example = "1")
    private Integer status;

    @Schema(description = "规格型号", example = "擦擦擦")
    private String specModel;

    @Schema(description = "关闭状态(0-已关闭,1-正常)", example = "1")
    private Integer closeStatus;

    @Schema(description = "物料编码", example = "1111")
    @NotNull(message = "物料编码不能为空")
    private String materialCode;

    @Schema(description = "物料名称", example = "10W 915nm 105um 光纤耦合输出")
    @NotNull(message = "物料名称不能为空")
    private String materialName;

    @Schema(description = "销售数量", example = "200")
    private BigDecimal totalCount;

    @Schema(description = "合计产品价格，单位：元", example = "200")
    private BigDecimal totalProductPrice;

    @Schema(description = "合计税额，单位：元", example = "200")
    private BigDecimal totalTaxPrice;

    @Schema(description = "摘要", example = "飒飒飒")
    private String summary;

    @Schema(description = "剩余未出数量", example = "200")
    private BigDecimal remainingQty;

    @Schema(description = "累计出库数量", example = "200")
    private BigDecimal outCount;

    @Schema(description = "累计退货数量", example = "200")
    private BigDecimal returnCount;

    @Schema(description = "金蝶创建人", example = "啊啊")
    private String kingCreator;

    @Schema(description = "销售合同编号", example = "xxc1212")
    private String saleContractNo;

    @Schema(description = "产品线", example = "蓝光")
    private String productLine;

    @Schema(description = "销售单位（如：Pcs、个）", example = "Pcs")
    private String unit;

    @Schema(description = "客户物料编码", example = "XX221212")
    private String customerMaterialCode;

    @Schema(description = "客户物料名称", example = "测试")
    private String customerMaterialName;

    @Schema(description = "即时库存", example = "111")
    private BigDecimal realTimeStock;

    @Schema(description = "单价", example = "999")
    private BigDecimal unitPrice;

    @Schema(description = "要货日期", example = "2025/10/01")
    private String requestedDeliveryDate;

    @Schema(description = "计划交货日期", example = "2025/10/07")
    private String planDeliveryDate;

    @Schema(description = "要货数量", example = "999")
    private BigDecimal requestedDeliveryQty;

    @Schema(description = "录入ID", example = "1")
    private String entryid;

    @Schema(description = "要货日期", example = "2025-11-11")
    private String requestedGoodDate;
}
