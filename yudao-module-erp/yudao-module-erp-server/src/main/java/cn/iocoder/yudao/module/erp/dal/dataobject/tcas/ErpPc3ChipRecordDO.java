package cn.iocoder.yudao.module.erp.dal.dataobject.tcas;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;


@TableName("erp_pc3_chip_record")
@KeySequence("erp_pc3_chip_record_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ErpPc3ChipRecordDO {
    /**
     * ID
     */
    @TableId
    private Long id;
    /**
     * 芯片失败记录表id
     */
    private Long chipFailRecordId;
    /**
     * 功率
     */
    private String power;
    /**
     * 波长
     */
    private String wavelength;
    /**
     * 波长漂移
     */
    private String wavelengthDrift;
    /**
     * 电压
     */
    private String voltage;
    /**
     * 壳体温度
     */
    private String houseTemperature;
    /**
     * BOOT温度
     */
    private String bootTemperature;

    /**
     * 排序
     */
  /*  @TableField(exist = false)
    private Long sortNo;*/


}
