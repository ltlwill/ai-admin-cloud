package cn.iocoder.yudao.module.erp.controller.admin.laserpatentcategory.vo;

import com.alibaba.excel.annotation.ExcelProperty;

public class LaserPatentCategoryExcelVO {

    @ExcelProperty(value = {"公告编号","公开(公告)号"})
    private String noticeNo;

    @ExcelProperty("标题")
    private String noticeTitle;

    @ExcelProperty("申请日")
    private String applicationDate;

    @ExcelProperty(value = {"公告日","公开(公告)日"})
    private String noticeDate;

    @ExcelProperty("预估到期日")
    private String estimatedMaturityDate;

    @ExcelProperty("当前申请(专利权)人")
    private String patentee;

    @ExcelProperty("IPC分类号")
    private String ipcCategoryNo;

    @ExcelProperty("发明人")
    private String inventor;

    @ExcelProperty("摘要")
    private String summary;

    @ExcelProperty("第一权利要求")
    private String firstClaim;

    @ExcelProperty("申请号")
    private String applicationNo;

    @ExcelProperty("标题(译)(简体中文)")
    private String noticeTitleZh;

    @ExcelProperty("摘要(译)(简体中文)")
    private String summaryZh;

    @ExcelProperty("授权日")
    private String authDate;

    @ExcelProperty("法律状态/事件")
    private String legalStatus;

    @ExcelProperty("分类")
    private String categoryName;

    @ExcelProperty("激光器应用分类")
    private String laserApplyCategory;

    @ExcelProperty("受理局")
    private String acceptingBureau;

    @ExcelProperty("专利价值")
    private String patentValue;

    @ExcelProperty("原始申请(专利权)人")
    private String originalPatentee;

//    @ExcelProperty("状态（0-启用，1-禁用）")
//    private Integer status;
//
//    @ExcelProperty("备注")
//    private String remark;
//
//    @ExcelProperty("创建时间")
//    private LocalDateTime createTime;

    public LaserPatentCategoryExcelVO(){}

    public String getNoticeNo() {
        return noticeNo;
    }

    public void setNoticeNo(String noticeNo) {
        this.noticeNo = noticeNo;
    }

    public String getNoticeTitle() {
        return noticeTitle;
    }

    public void setNoticeTitle(String noticeTitle) {
        this.noticeTitle = noticeTitle;
    }

    public String getApplicationDate() {
        return applicationDate;
    }

    public void setApplicationDate(String applicationDate) {
        this.applicationDate = applicationDate;
    }

    public String getNoticeDate() {
        return noticeDate;
    }

    public void setNoticeDate(String noticeDate) {
        this.noticeDate = noticeDate;
    }

    public String getEstimatedMaturityDate() {
        return estimatedMaturityDate;
    }

    public void setEstimatedMaturityDate(String estimatedMaturityDate) {
        this.estimatedMaturityDate = estimatedMaturityDate;
    }

    public String getPatentee() {
        return patentee;
    }

    public void setPatentee(String patentee) {
        this.patentee = patentee;
    }

    public String getIpcCategoryNo() {
        return ipcCategoryNo;
    }

    public void setIpcCategoryNo(String ipcCategoryNo) {
        this.ipcCategoryNo = ipcCategoryNo;
    }

    public String getInventor() {
        return inventor;
    }

    public void setInventor(String inventor) {
        this.inventor = inventor;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public String getFirstClaim() {
        return firstClaim;
    }

    public void setFirstClaim(String firstClaim) {
        this.firstClaim = firstClaim;
    }

    public String getApplicationNo() {
        return applicationNo;
    }

    public void setApplicationNo(String applicationNo) {
        this.applicationNo = applicationNo;
    }

    public String getNoticeTitleZh() {
        return noticeTitleZh;
    }

    public void setNoticeTitleZh(String noticeTitleZh) {
        this.noticeTitleZh = noticeTitleZh;
    }

    public String getSummaryZh() {
        return summaryZh;
    }

    public void setSummaryZh(String summaryZh) {
        this.summaryZh = summaryZh;
    }

    public String getAuthDate() {
        return authDate;
    }

    public void setAuthDate(String authDate) {
        this.authDate = authDate;
    }

    public String getLegalStatus() {
        return legalStatus;
    }

    public void setLegalStatus(String legalStatus) {
        this.legalStatus = legalStatus;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    public String getLaserApplyCategory() {
        return laserApplyCategory;
    }

    public void setLaserApplyCategory(String laserApplyCategory) {
        this.laserApplyCategory = laserApplyCategory;
    }

    public String getAcceptingBureau() {
        return acceptingBureau;
    }

    public void setAcceptingBureau(String acceptingBureau) {
        this.acceptingBureau = acceptingBureau;
    }

    public String getPatentValue() {
        return patentValue;
    }

    public void setPatentValue(String patentValue) {
        this.patentValue = patentValue;
    }

    public String getOriginalPatentee() {
        return originalPatentee;
    }

    public void setOriginalPatentee(String originalPatentee) {
        this.originalPatentee = originalPatentee;
    }
}