package cn.iocoder.yudao.module.erp.dal.dataobject.tcas;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;


@TableName("erp_chip_fail_record")
@Data
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ErpChipFailRecordDO {
    /**
     * 用户ID
     */
    @TableId
    private Long id;
    /**
     * 产品型号
     */
    private String productCode;
    /**
     * 工单单号
     */
    private String orderNo;
    /**
     * 工作时间
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime workTime;
    /**
     * 器件数
     */
    private Long pc1DeviceCount;
    /**
     * 器件数
     */
    private Long pc3DeviceCount;

    /**
     * 单个器件内芯片数
     */
    private Long chipsPerDeviceNum;
    /**
     * pc1芯片死亡个数
     */
    private Long pc1ChipFailNum;
    /**
     * pc3芯片死亡个数
     */
    private Long pc3ChipFailNum;
    /**
     * pc1芯片死亡率
     */
    @TableField(exist = false)
    private String pc1ChipFailRate;
    /**
     * pc3芯片死亡率
     */
    @TableField(exist = false)
    private String pc3ChipFailRate;

    /**
     * pc1与pc3芯片死亡率之和
     */
    @TableField(exist = false)
    private String pc1AndPc3ChipFailRate;


}
