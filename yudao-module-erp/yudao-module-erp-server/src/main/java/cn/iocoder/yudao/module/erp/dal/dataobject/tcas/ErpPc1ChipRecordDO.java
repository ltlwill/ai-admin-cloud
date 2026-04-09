package cn.iocoder.yudao.module.erp.dal.dataobject.tcas;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;


@TableName("erp_pc1_chip_record")
@KeySequence("erp_pc1_chip_record_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ErpPc1ChipRecordDO {
    /**
     * ID
     */
    @TableId
    private Long id;
    /**
     * pc1芯片记录表
     */
    private Long chipFailRecordId;
    /**
     * 功率
     */
    private String power;

    /**
     * 排序
     */
  /*  @TableField(exist = false)
    private Long sortNo;*/

}
