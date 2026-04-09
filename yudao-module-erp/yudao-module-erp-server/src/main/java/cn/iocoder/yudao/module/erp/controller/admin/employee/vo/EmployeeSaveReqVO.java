package cn.iocoder.yudao.module.erp.controller.admin.employee.vo;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import jakarta.validation.constraints.*;

@Schema(description = "管理后台 - 员工入职登记新增/修改 Request VO")
@Data
public class EmployeeSaveReqVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "10104")
    private Long id;

    @Schema(description = "员工编码")
    private String empNumber;

    @Schema(description = "姓名", example = "赵六")
    @NotBlank(message = "姓名不能为空")
    private String name;

    @Schema(description = "变动原因", example = "不好")
    private String variationReason;

    @Schema(description = "入职职位")
    private String position;

    @Schema(description = "入职职层")
    private String jobLevel;

    @Schema(description = "入职职等")
    private String jobGrade;

    @Schema(description = "所属行政组织")
    private String adminOrg;

    @Schema(description = "入职公司")
    private String company;

    @Schema(description = "用工关系状态", example = "2")
    private String empType;

    @Schema(description = "身份证号码")
    @NotBlank(message = "身份证号码不能为空")
    private String idCardNo;

    @Schema(description = "护照号码")
    private String passportNo;

    @Schema(description = "入职日期")
    private String bizDate;

    @Schema(description = "试用期（月）")
    private String probation;

    @Schema(description = "预计转正日期")
    private String planFormalDate;

    @Schema(description = "参加工作日期")
    private String jobStartDate;

    @Schema(description = "国际区号")
    private String globalRoaming;

    @Schema(description = "手机号码")
    @NotBlank(message = "手机号码不能为空")
    @JsonProperty("nCell")
    private String nCell;

    @Schema(description = "电子邮件")
    private String email;

    @Schema(description = "性别")
    @NotBlank(message = "性别不能为空")
    private String gender;

    @Schema(description = "出生日期")
    private String birthday;

    @Schema(description = "民族")
    private String myFolk;

    @Schema(description = "籍贯")
    private String nativePlace;

    @Schema(description = "身份证有效期开始")
    private String idCardStartDate;

    @Schema(description = "身份证有效期结束")
    private String idCardEndDate;

    @Schema(description = "身份证地址")
    private String idCardAddress;

    @Schema(description = "身份证签发机关")
    private String idCardIssued;

    @Schema(description = "备注", example = "随便")
    private String description;

    @Schema(description = "计薪标准")
    private String jxbz;

    @Schema(description = "员工类型")
    private String lx;

    @Schema(description = "员工类别")
    private String lb;

    @Schema(description = "休息制")
    private String xxz;

    @Schema(description = "社保")
    private String sb;

    @Schema(description = "派遣公司")
    private String pqgs;

    @Schema(description = "紧急联系人")
    private String emergencyContact;

    @Schema(description = "紧急联系人电话")
    private String emergencyContactPhone;

    @Schema(description = "银行卡名称")
    private String bankCardName;

    @Schema(description = "银行卡卡号")
    private String bankCardNo;

    @Schema(description = "员工性质(正式工、临时工)")
    private String employeeNature;

    @Schema(description = "提交时间")
    private String submitTime;

//    @Schema(description = "状态（0-启用，1-禁用）", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
//    @NotNull(message = "状态（0-启用，1-禁用）不能为空")
    private Integer status;

    @Schema(description = "备注", example = "你说的对")
    private String remark;

}