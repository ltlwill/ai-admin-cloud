package cn.iocoder.yudao.module.erp.dal.dataobject.tcas;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

@TableName("test_master")
@KeySequence("test_master_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ErpMasterDO extends BaseDO {
    /**
     * 序列号
     */
    private String rcardNo;
    /**
     * 测试日期
     */
    private String testData;
    /**
     * 产品型号
     */
    private String productCode;
    /**
     * 测试工位
     */
    private String station;
    /**
     * 测试状态
     */
    private String state;
    /**
     * SPEC_ID
     */
    private String specId;
    /**
     * 测试表
     */
    private String resultTableId;
    /**
     * CLASS
     */
    private String chipClass;
    /**
     * Row_Flag
     */
    private Integer rowFlag;
    /**
     * 过站标志，0-未同步，-1-失败，1-成功, 2-已完工，3-未投料, 4-无工艺路线
     */
    private Integer moveFlag;
    /**
     * 版本
     */
    private String appVersion;
    /**
     * 自动测试NA标志，0-手动测试，1-自动测试
     */
    private Integer autoNaFlag;
    /**
     * 工单单号
     */
    @TableField(exist = false)
    private String orderNo;

}
