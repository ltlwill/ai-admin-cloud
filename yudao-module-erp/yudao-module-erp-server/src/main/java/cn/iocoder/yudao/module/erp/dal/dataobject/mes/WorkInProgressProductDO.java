package cn.iocoder.yudao.module.erp.dal.dataobject.mes;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.time.LocalDateTime;

@TableName("erp_mes_work_in_process_product")
@KeySequence("erp_mes_work_in_process_product_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@ToString(callSuper = true)
//@Builder
//@NoArgsConstructor
//@AllArgsConstructor
public class WorkInProgressProductDO extends WorkInProgressProductBaseDO{

    private String batchNo;
    private Integer status;
    private LocalDateTime createTime;
}
