package cn.iocoder.yudao.module.erp.dal.dataobject.rmareturndetail;

import lombok.*;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * RMA客退明细 DO
 *
 * @author 星汉管理员
 */
@TableName("erp_rma_return_detail")
@KeySequence("erp_rma_return_detail_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RmaReturnDetailDO extends BaseDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 单据编号
     */
    private String billNo;
    /**
     * 销售员
     */
    private String salesStaff;
    /**
     * 客户
     */
    private String customer;
    /**
     * 仓位
     */
    private String storageLocation;
    /**
     * 规格型号
     */
    private String specModel;
    /**
     * SN
     */
    private String sn;
    /**
     * RMA号
     */
    private String rmaNo;
    /**
     * 外观现象
     */
    private String appearancePhenomenon;
    /**
     * 客户反馈失效现象
     */
    private String customerFeedbackFailure;
    /**
     * 失效类别
     */
    private String failureCategory;
    /**
     * 是否需要RMA分析报告
     */
    private String needRmaAnalysis;
    /**
     * 出货特殊要求
     */
    private String shippingSpecialRequirements;
    /**
     * 客退产品类型
     */
    private String returnedProductType;
    /**
     * 客退日期
     */
    private String returnDate;
    /**
     * 出库日期
     */
    private String shipmentDate;
    /**
     * 是否需要优先分析
     */
    private String needPriorityAnalysis;
    /**
     * 快递单号
     */
    private String trackingNumber;
    /**
     * 客户名称
     */
    private String customerName;
    /**
     * 产线
     */
    private String productionLine;
    /**
     * 是否已提交给工程
     */
    private String submittedToEngineering;
    /**
     * 工程接收日期
     */
    private String engineeringReceivedDate;
    /**
     * 平整度复测
     */
    private String flatnessRetestResult;
    /**
     * 绝缘测试
     */
    private String insulationTestResult;
    /**
     * 检漏
     */
    private String leakageTestResult;
    /**
     * 死芯片复测
     */
    private String deadChipRetestResult;
    /**
     * 目前位置
     */
    private String currentLocation;
    /**
     * 责任方
     */
    private String responsibleParty;
    /**
     * 失效类型
     */
    private String failureType;
    /**
     * 具体原因分析
     */
    private String specificCauseAnalysis;
    /**
     * 处理方法
     */
    private String handlingMethod;
    /**
     * 状态（0-启用，1-禁用）
     */
    private Integer status;
    /**
     * 备注
     */
    private String remark;

}