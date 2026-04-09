package cn.iocoder.yudao.module.erp.dal.dataobject.employee;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 员工入职登记 DO
 *
 * @author 星汉管理员
 */
@TableName("erp_employee")
@KeySequence("erp_employee_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeDO extends BaseDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 员工编码
     */
    private String empNumber;
    /**
     * 姓名
     */
    private String name;
    /**
     * 变动原因
     */
    private String variationReason;
    /**
     * 入职职位
     */
    private String position;
    /**
     * 入职职层
     */
    private String jobLevel;
    /**
     * 入职职等
     */
    private String jobGrade;
    /**
     * 所属行政组织
     */
    private String adminOrg;
    /**
     * 入职公司
     */
    private String company;
    /**
     * 用工关系状态
     */
    private String empType;
    /**
     * 身份证号码
     */
    private String idCardNo;
    /**
     * 护照号码
     */
    private String passportNo;
    /**
     * 入职日期
     */
    private String bizDate;
    /**
     * 试用期（月）
     */
    private String probation;
    /**
     * 预计转正日期
     */
    private String planFormalDate;
    /**
     * 参加工作日期
     */
    private String jobStartDate;
    /**
     * 国际区号
     */
    private String globalRoaming;
    /**
     * 手机号码
     */
    private String nCell;
    /**
     * 电子邮件
     */
    private String email;
    /**
     * 性别
     */
    private String gender;
    /**
     * 出生日期
     */
    private String birthday;
    /**
     * 民族
     */
    private String myFolk;
    /**
     * 籍贯
     */
    private String nativePlace;
    /**
     * 身份证有效期开始
     */
    private String idCardStartDate;
    /**
     * 身份证有效期结束
     */
    private String idCardEndDate;
    /**
     * 身份证地址
     */
    private String idCardAddress;
    /**
     * 身份证签发机关
     */
    private String idCardIssued;
    /**
     * 备注
     */
    private String description;
    /**
     * 计薪标准
     */
    private String jxbz;
    /**
     * 员工类型
     */
    private String lx;
    /**
     * 员工类别
     */
    private String lb;
    /**
     * 休息制
     */
    private String xxz;
    /**
     * 社保
     */
    private String sb;
    /**
     * 派遣公司
     */
    private String pqgs;
    /**
     * 紧急联系人
     */
    private String emergencyContact;
    /**
     * 紧急联系人电话
     */
    private String emergencyContactPhone;
    /**
     * 银行卡名称
     */
    private String bankCardName;
    /**
     * 银行卡卡号
     */
    private String bankCardNo;
    /**
     * 员工性质(正式工、临时工)
     */
    private String employeeNature;
    /**
     * 提交时间
     */
    private String submitTime;
    /**
     * 状态（0-启用，1-禁用）
     */
    private Integer status;
    /**
     * 备注
     */
    private String remark;

}