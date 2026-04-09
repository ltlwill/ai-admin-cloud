package cn.iocoder.yudao.module.erp.dal.dataobject.laserpatentcategory;

import lombok.*;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 激光专利分类信息 DO
 *
 * @author 星汉管理员
 */
@TableName("erp_laser_patent_category")
@KeySequence("erp_laser_patent_category_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LaserPatentCategoryDO extends BaseDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 公告编号
     */
    private String noticeNo;
    /**
     * 标题
     */
    private String noticeTitle;
    /**
     * 申请日
     */
    private String applicationDate;
    /**
     * 公告日
     */
    private String noticeDate;
    /**
     * 预估到期日
     */
    private String estimatedMaturityDate;
    /**
     * 当前申请(专利权)人
     */
    private String patentee;
    /**
     * IPC分类号
     */
    private String ipcCategoryNo;
    /**
     * 发明人
     */
    private String inventor;
    /**
     * 摘要
     */
    private String summary;
    /**
     * 第一权利要求
     */
    private String firstClaim;
    /**
     * 申请号
     */
    private String applicationNo;
    /**
     * 标题(译)(简体中文)
     */
    private String noticeTitleZh;
    /**
     * 摘要(译)(简体中文)
     */
    private String summaryZh;
    /**
     * 授权日
     */
    private String authDate;
    /**
     * 法律状态/事件
     */
    private String legalStatus;
    /**
     * 分类
     */
    private String categoryName;
    /**
     * 激光器应用分类
     */
    private String laserApplyCategory;
    /**
     * 受理局
     */
    private String acceptingBureau;

    /**
     * 专利价值
     */
    private String patentValue;

    /**
     * 原始申请(专利权)人
     */
    private String originalPatentee;
    /**
     * 状态（0-启用，1-禁用）
     */
    private Integer status;
    /**
     * 备注
     */
    private String remark;

}