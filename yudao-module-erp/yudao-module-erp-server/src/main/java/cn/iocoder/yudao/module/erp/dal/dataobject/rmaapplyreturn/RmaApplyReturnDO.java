package cn.iocoder.yudao.module.erp.dal.dataobject.rmaapplyreturn;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;
import com.baomidou.mybatisplus.annotation.*;

import java.time.LocalDateTime;

/**
 * RMA客退申请 DO
 *
 * @author 星汉管理员
 */
@TableName("erp_rma_apply_return")
@KeySequence("erp_rma_apply_return_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RmaApplyReturnDO extends BaseDO {

    /**
     * 主键
     */
    @TableId
    private Integer id;
    /**
     * crm的rma编号(唯一)
     */
    private String crmRmaNo;
    /**
     * 客户名称
     */
    private String customerName;
    /**
     * 客户编码
     */
    private String customerCode;
    /**
     * 销售员
     */
    private String salesPerson;
    /**
     * po编号
     */
    private String poCode;
    /**
     * 规格型号
     */
    private String specificationModel;
    /**
     * 规格名称
     */
    private String specificationName;
    /**
     * 退货数量
     */
    private Integer returnCount;
    /**
     * 产品料号
     */
    private String materialCode;
    /**
     * 产品类型
     */
    private String materialType;
    /**
     * 申请时间
     */
    private LocalDateTime applyTime;
    /**
     * 退货时间
     */
    private String returnTime;
    /**
     * 快递单号
     */
    private String trackNumber;
    /**
     * item
     */
    private String item;
    /**
     * 客退类型
     */
    private String customerReturnType;
    /**
     * 仓位类型
     */
    private String storageLocation;
    /**
     * 处理方法
     */
    private String handleMethod;
    /**
     * 是否过保：Y：过保修期，N：没过保修期
     */
    private String isExpired;
    /**
     * 是否需要分析报告: Y:需要，N：不需要
     */
    private String isAnalysisReport;
    /**
     * 客户反馈失效现象
     */
    private String failureDescription;
    /**
     * 创建用户
     */
    private String createUser;
    /**
     * 更新用户
     */
    private String updateUser;
    /**
     * 0:待申请,1:未审核，2：审核通过，3：审核失败
     */
    private Integer verify;
    /**
     * 审核员ID
     */
    private Integer verifyPeopleId;
    /**
     * 审核人员
     */
    private String verifyPeople;
    /**
     * 审核时间
     */
    private LocalDateTime verifyTime;
    /**
     * 审核意见
     */
    private String verifyComment;
    /**
     * 结单人员
     */
    private String closePeople;
    /**
     * 原因分析
     */
    private String reasonAnalysis;
    /**
     * 纠正措施
     */
    private String correctiveAction;
    /**
     * 工单状态
     */
    private Integer orderStatus;


    /**
     * 客户配置ID
     */
    private Long customerCfgId;
    /**
     * 销售负责人ID
     */
    private String salesLeaderId;
    /**
     * 销售负责人名称
     */
    private String salesLeaderName;
    /**
     * 分析配置ID
     */
    private Long analysisCfgId;
    /**
     * 技术负责人ID
     */
    private String techLeaderId;
    /**
     * 技术负责人名称
     */
    private String techLeaderName;


    /**
     * 状态（0-启用，1-禁用）
     */
    private Integer status;
    /**
     * 备注
     */
    private String remark;

}