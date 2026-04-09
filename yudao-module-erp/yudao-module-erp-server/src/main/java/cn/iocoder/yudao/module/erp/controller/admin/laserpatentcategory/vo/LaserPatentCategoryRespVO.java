package cn.iocoder.yudao.module.erp.controller.admin.laserpatentcategory.vo;

import cn.iocoder.yudao.module.erp.controller.admin.laserpatentfiles.vo.LaserPatentFilesRespVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 激光专利分类信息 Response VO")
@Data
@ExcelIgnoreUnannotated
public class LaserPatentCategoryRespVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "27298")
    @ExcelProperty("主键")
    private Long id;

    @Schema(description = "公告编号")
    @ExcelProperty("公告编号")
    private String noticeNo;

    @Schema(description = "标题")
    @ExcelProperty("标题")
    private String noticeTitle;

    @Schema(description = "申请日")
    @ExcelProperty("申请日")
    private String applicationDate;

    @Schema(description = "公告日")
    @ExcelProperty("公告日")
    private String noticeDate;

    @Schema(description = "预估到期日")
    @ExcelProperty("预估到期日")
    private String estimatedMaturityDate;

    @Schema(description = "当前申请(专利权)人")
    @ExcelProperty("当前申请(专利权)人")
    private String patentee;

    @Schema(description = "IPC分类号")
    @ExcelProperty("IPC分类号")
    private String ipcCategoryNo;

    @Schema(description = "发明人")
    @ExcelProperty("发明人")
    private String inventor;

    @Schema(description = "摘要")
    @ExcelProperty("摘要")
    private String summary;

    @Schema(description = "第一权利要求")
    @ExcelProperty("第一权利要求")
    private String firstClaim;

    @Schema(description = "申请号")
    @ExcelProperty("申请号")
    private String applicationNo;

    @Schema(description = "标题(译)(简体中文)")
    @ExcelProperty("标题(译)(简体中文)")
    private String noticeTitleZh;

    @Schema(description = "摘要(译)(简体中文)")
    @ExcelProperty("摘要(译)(简体中文)")
    private String summaryZh;

    @Schema(description = "授权日")
    @ExcelProperty("授权日")
    private String authDate;

    @Schema(description = "法律状态/事件", example = "2")
    @ExcelProperty("法律状态/事件")
    private String legalStatus;

    @Schema(description = "分类", example = "王五")
    @ExcelProperty("分类")
    private String categoryName;

    @Schema(description = "激光器应用分类")
    @ExcelProperty("激光器应用分类")
    private String laserApplyCategory;

    @Schema(description = "受理局")
    @ExcelProperty("受理局")
    private String acceptingBureau;

    @Schema(description = "专利价值")
    @ExcelProperty("专利价值")
    private String patentValue;

    @Schema(description = "原始申请(专利权)人")
    @ExcelProperty("原始申请(专利权)人")
    private String originalPatentee;

    @Schema(description = "状态（0-启用，1-禁用）", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @ExcelProperty("状态（0-启用，1-禁用）")
    private Integer status;

    @Schema(description = "备注", example = "你猜")
    @ExcelProperty("备注")
    private String remark;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @Schema(description = "文件数据")
    private List<LaserPatentFilesRespVO> files;

}