package cn.iocoder.yudao.module.erp.controller.admin.employee.vo;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 员工入职登记 Response VO")
@Data
@ExcelIgnoreUnannotated
public class EmployeeRespVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "10104")
//    @ExcelProperty("主键")
    private Long id;

    @Schema(description = "员工编码")
    @ExcelProperty("员工编码")
    private String empNumber;

    @Schema(description = "姓名.简体中文", example = "赵六")
    @ExcelProperty("姓名.简体中文")
    private String name;

    @Schema(description = "变动原因", example = "不好")
    @ExcelProperty("变动原因")
    private String variationReason;

    @Schema(description = "入职职位")
    @ExcelProperty("入职职位")
    private String position;

    @Schema(description = "入职职层")
    @ExcelProperty("入职职层")
    private String jobLevel;

    @Schema(description = "入职职等")
    @ExcelProperty("入职职等")
    private String jobGrade;

    @Schema(description = "所属行政组织")
    @ExcelProperty("所属行政组织")
    private String adminOrg;

    @Schema(description = "入职公司")
    @ExcelProperty("入职公司")
    private String company;

    @Schema(description = "用工关系状态", example = "2")
    @ExcelProperty("用工关系状态")
    private String empType;

    @Schema(description = "身份证号码")
    @ExcelProperty("身份证号码")
    private String idCardNo;

    @Schema(description = "护照号码")
    @ExcelProperty("护照号码")
    private String passportNo;

    @Schema(description = "入职日期")
    @ExcelProperty("入职日期")
    private String bizDate;

    @Schema(description = "试用期（月）")
    @ExcelProperty("试用期（月）")
    private String probation;

    @Schema(description = "预计转正日期")
    @ExcelProperty("预计转正日期")
    private String planFormalDate;

    @Schema(description = "参加工作日期")
    @ExcelProperty("参加工作日期")
    private String jobStartDate;

    @Schema(description = "国际区号")
    @ExcelProperty("国际区号")
    private String globalRoaming;

    @Schema(description = "手机号码")
    @ExcelProperty("手机号码")
    @JsonProperty("nCell")
    private String nCell;

    @Schema(description = "电子邮件")
    @ExcelProperty("电子邮件")
    private String email;

    @Schema(description = "性别")
    @ExcelProperty("性别")
    private String gender;

    @Schema(description = "出生日期")
    @ExcelProperty("出生日期")
    private String birthday;

    @Schema(description = "民族")
    @ExcelProperty("民族")
    private String myFolk;

    @Schema(description = "籍贯")
    @ExcelProperty("籍贯")
    private String nativePlace;

    @Schema(description = "身份证有效期开始")
    @ExcelProperty("身份证有效期开始")
    private String idCardStartDate;

    @Schema(description = "身份证有效期结束")
    @ExcelProperty("身份证有效期结束")
    private String idCardEndDate;

    @Schema(description = "身份证地址")
    @ExcelProperty("身份证地址")
    private String idCardAddress;

    @Schema(description = "身份证签发机关")
    @ExcelProperty("身份证签发机关")
    private String idCardIssued;

    @Schema(description = "备注", example = "随便")
    @ExcelProperty("备注")
    private String description;

    @Schema(description = "计薪标准")
    @ExcelProperty("计薪标准")
    private String jxbz;

    @Schema(description = "员工类型")
    @ExcelProperty("员工类型")
    private String lx;

    @Schema(description = "员工类别")
    @ExcelProperty("员工类别")
    private String lb;

    @Schema(description = "休息制")
    @ExcelProperty("休息制")
    private String xxz;

    @Schema(description = "社保")
    @ExcelProperty("社保")
    private String sb;

    @Schema(description = "派遣公司")
    @ExcelProperty("派遣公司")
    private String pqgs;

    @Schema(description = "紧急联系人")
    @ExcelProperty("紧急联系人")
    private String emergencyContact;

    @Schema(description = "紧急联系人电话")
    @ExcelProperty("紧急联系人电话")
    private String emergencyContactPhone;

    @Schema(description = "银行卡名称")
    @ExcelProperty("银行卡名称")
    private String bankCardName;

    @Schema(description = "银行卡卡号")
    @ExcelProperty("银行卡卡号")
    private String bankCardNo;

    @Schema(description = "员工性质(正式工、临时工)")
    @ExcelProperty("员工性质(正式工、临时工)")
    private String employeeNature;

    @Schema(description = "提交时间")
    @ExcelProperty("提交时间")
    private String submitTime;

    @Schema(description = "状态（0-启用，1-禁用）", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
//    @ExcelProperty("状态（0-启用，1-禁用）")
    private Integer status;

    @Schema(description = "备注", example = "你说的对")
//    @ExcelProperty("备注")
    private String remark;

    @Schema(description = "创建时间")
//    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}