package cn.iocoder.yudao.module.erp.controller.admin.mbtitestrecord.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - MBTI测试记录 Response VO Excel导出")
@Data
@ExcelIgnoreUnannotated
public class MbtiTestRecordExcelRespVO {

    @Schema(description = "用户姓名", requiredMode = Schema.RequiredMode.REQUIRED, example = "赵六")
    @ExcelProperty("姓名")
    private String userName;

    @Schema(description = "手机号", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("手机号")
    private String userPhone;

    @Schema(description = "性格类型")
    @ExcelProperty("性格类型")
    private String personalityType;

    @Schema(description = "性格描述")
    @ExcelProperty("性格描述")
    private String personalityDesc;

    @Schema(description = "性格优点")
    @ExcelProperty("性格优点")
    private String personalityStrengths;

    @Schema(description = "性格缺点")
    @ExcelProperty("性格缺点")
    private String personalityWeaknesses;

    @Schema(description = "推荐职业")
    @ExcelProperty("推荐职业")
    private String personalityCareers;

    @Schema(description = "代表人物")
    @ExcelProperty("代表人物")
    private String personalityCelebrities;

    @Schema(description = "答题耗时(秒)", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("答题耗时")
    private String durationSecondsFmt;

    @Schema(description = "提交时间")
    @ExcelProperty("提交时间")
    private LocalDateTime createTime;

}