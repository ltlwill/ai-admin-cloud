package cn.iocoder.yudao.module.erp.dal.dataobject.rmamaterialdetail;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDelDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * RMA退货申请明细 DO
 *
 * @author 星汉管理员
 */
@TableName("erp_rma_material_detail")
@KeySequence("erp_rma_material_detail_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
//public class RmaMaterialDetailDO extends BaseDO {
public class RmaMaterialDetailDO extends BaseDelDO {

    /**
     * id编号
     */
    @TableId
    private Integer id;
    /**
     * sn号
     */
    private String rcardNo;
    /**
     * crm的rma编号
     */
    private String crmRmaNo;

    /**
     * 客退问题描述
     */
    private String issueDescription;
    /**
     * 是否接受：Y已接收，N未收到
     */
    private String isAccept;
    /**
     * 接收意见
     */
    private String acceptOpinion;
    /**
     * 接收时间
     */
    private LocalDateTime acceptTime;
    /**
     * 异常原因
     */
    private String exceptionReason;
    /**
     * 责任判断标准
     */
    private String determinationStandards;
    /**
     * 平整度复测
     */
    private String flatnessRetest;
    /**
     * 绝缘测试
     */
    private Integer insulationTest;
    /**
     * 捡漏
     */
    private Integer detectMiss;
    /**
     * 判定结果
     */
    private String determinateResult;
    /**
     * 处理方式
     */
    private Integer handleType;

    /**
     * 品质状态
     */
    private String qualityStatus;
    /**
     * 主要的原因
     */
    private String mainReason;
    /**
     * 处理方法
     */
    private String handleMethod;
    /**
     * 处理时间
     */
    private LocalDateTime handleTime;
    /**
     * 生产状态
     */
    private String produceStatus;

    /**
     * 生产当前工序
     */
    private String produceStep;

    /**
     * 维修内容
     */
    private String produceRepair;

    /**
     * 仓库状态
     */
    private String warehouseStatus;
    /**
     * 完成时间
     */
    private LocalDateTime completeTime;


    /**
     * 产品SN号
     */
    private String productSn;

    /**
     * 失效工站
     */
    private String failedWorkstation;

    /**
     * 客户物料号
     */
    private String customerMaterialNo;

    /**
     * 客户物料描述
     */
    private String customerMaterialDesc;

    /**
     * 客户机器SN
     */
    private String customerMachineSn;

    /**
     * 问题检索
     */
    private String problemSearchKey;

    /**
     * 问题描述
     */
    private String problemDesc;

    /**
     * 是否过保(Y：过保修期，N：没过保修期)
     */
    private String isExpired;

    /**
     * 仓位类型(虚仓,实仓)
     */
    private String storageLocation;


}