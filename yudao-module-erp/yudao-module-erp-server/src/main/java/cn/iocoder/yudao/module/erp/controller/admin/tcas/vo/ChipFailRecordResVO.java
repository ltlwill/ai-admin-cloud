package cn.iocoder.yudao.module.erp.controller.admin.tcas.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;


@Schema(description = "管理后台 - 芯片死亡率")
@Data
@ExcelIgnoreUnannotated
public class ChipFailRecordResVO {


    @Schema(description = "编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @ExcelProperty("编号")
    private Long id;
    /**
     * 产品型号
     */
    @Schema(description = "产品型号", requiredMode = Schema.RequiredMode.REQUIRED, example = "976D600220-L-23PQ-50-C21")
    @ExcelProperty("产品型号")
    private String productCode;
    /**
     * 工单单号
     */
    @Schema(description = "工单单号", requiredMode = Schema.RequiredMode.REQUIRED, example = "WORK041509-001")
    @ExcelProperty("工单单号")
    private String orderNo;
    /**
     * 器件数
     */
    @Schema(description = "器件数", requiredMode = Schema.RequiredMode.REQUIRED, example = "100")
    @ExcelProperty("器件数")
    private Integer deviceCount;
    /**
     * 单个器件内芯片数
     */
    @Schema(description = "单个器件内芯片数", requiredMode = Schema.RequiredMode.REQUIRED, example = "100")
    @ExcelProperty("单个器件内芯片数")
    private Integer chipsPerDeviceNum;
    /**
     * pc1芯片死亡个数
     */
    @Schema(description = "pc1芯片死亡个数", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @ExcelProperty("pc1芯片死亡个数")
    private Integer pc1ChipFailNum;
    /**
     * pc3芯片死亡个数
     */
    @Schema(description = "pc3芯片死亡个数", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @ExcelProperty("pc3芯片死亡个数")
    private Integer pc3ChipFailNum;
    /**
     * pc1芯片死亡率
     */
    @Schema(description = "pc1芯片死亡率", requiredMode = Schema.RequiredMode.REQUIRED, example = "0.1%")
    @ExcelProperty("pc1芯片死亡率")
    private String pc1ChipFailRate;
    /**
     * pc3芯片死亡率
     */

    @Schema(description = "pc3芯片死亡率", requiredMode = Schema.RequiredMode.REQUIRED, example = "0.1%")
    @ExcelProperty("pc3芯片死亡率")
    private String pc3ChipFailRate;

    /**
     * pc1与pc3芯片死亡率之和
     */
    @Schema(description = "pc1与pc3芯片死亡率之和", requiredMode = Schema.RequiredMode.REQUIRED, example = "0.1%")
    @ExcelProperty("pc1与pc3芯片死亡率之和")
    private String pc1AndPc3ChipFailRate;


}
