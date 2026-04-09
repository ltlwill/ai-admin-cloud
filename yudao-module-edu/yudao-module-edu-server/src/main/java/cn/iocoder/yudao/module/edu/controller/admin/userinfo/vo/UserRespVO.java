package cn.iocoder.yudao.module.edu.controller.admin.userinfo.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 用户 Response VO")
@Data
@ExcelIgnoreUnannotated
public class UserRespVO {

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED, example = "32759")
    @ExcelProperty("创建时间")
    private Integer id;

    @Schema(description = "用户名字", example = "李四")
    @ExcelProperty("用户名字")
    private String username;

    @Schema(description = "性别")
    @ExcelProperty("性别")
    private String sex;

    @Schema(description = "年龄")
    @ExcelProperty("年龄")
    private Integer age;

    @Schema(description = "地址")
    @ExcelProperty("地址")
    private String address;

    @Schema(description = "手机号码")
    @ExcelProperty("手机号码")
    private Long phone;

    @Schema(description = "0-离线 1-在线", example = "2")
    @ExcelProperty("0-离线 1-在线")
    private Integer status;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}