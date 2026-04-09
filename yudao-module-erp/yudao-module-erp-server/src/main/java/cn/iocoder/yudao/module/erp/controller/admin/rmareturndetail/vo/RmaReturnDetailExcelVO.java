package cn.iocoder.yudao.module.erp.controller.admin.rmareturndetail.vo;

import com.alibaba.excel.annotation.ExcelProperty;

//@Data
//@NoArgsConstructor
//@AllArgsConstructor
public class RmaReturnDetailExcelVO {

    @ExcelProperty("单据编号")
    private String billNo;

    @ExcelProperty("销售员")
    private String salesStaff;

    @ExcelProperty("客户")
    private String customer;

    @ExcelProperty("仓位")
    private String storageLocation;

    @ExcelProperty("规格型号")
    private String specModel;

    @ExcelProperty("SN")
    private String sn;

    @ExcelProperty("RMA号")
    private String rmaNo;

    @ExcelProperty("外观现象")
    private String appearancePhenomenon;

    @ExcelProperty("客户反馈失效现象")
    private String customerFeedbackFailure;

    @ExcelProperty("失效类别")
    private String failureCategory;

    @ExcelProperty("是否需要RMA分析报告")
    private String needRmaAnalysis;

    @ExcelProperty("出货特殊要求")
    private String shippingSpecialRequirements;

    @ExcelProperty("客退产品类型")
    private String returnedProductType;

    @ExcelProperty("客退日期")
    private String returnDate;

    @ExcelProperty("出库日期")
    private String shipmentDate;

    @ExcelProperty("是否需要优先分析")
    private String needPriorityAnalysis;

    @ExcelProperty("快递单号")
    private String trackingNumber;

    @ExcelProperty("客户名称")
    private String customerName;

    @ExcelProperty("产线")
    private String productionLine;

    @ExcelProperty("是否已提交给工程")
    private String submittedToEngineering;

    @ExcelProperty("工程接收日期")
    private String engineeringReceivedDate;

    @ExcelProperty("平整度复测")
    private String flatnessRetestResult;

    @ExcelProperty("绝缘测试")
    private String insulationTestResult;

    @ExcelProperty("检漏")
    private String leakageTestResult;

    @ExcelProperty("死芯片复测")
    private String deadChipRetestResult;

    @ExcelProperty("目前位置")
    private String currentLocation;

    @ExcelProperty("责任方")
    private String responsibleParty;

    @ExcelProperty("失效类型")
    private String failureType;

    @ExcelProperty("具体原因分析")
    private String specificCauseAnalysis;

    @ExcelProperty("处理方法")
    private String handlingMethod;

    public static class ProcessMode{
        public static final int CHECK = 1;
        public static final int NOT_CHECK = 2;
    }

    public RmaReturnDetailExcelVO(){}

    public String getBillNo() {
        return billNo;
    }

    public void setBillNo(String billNo) {
        this.billNo = billNo;
    }

    public String getSalesStaff() {
        return salesStaff;
    }

    public void setSalesStaff(String salesStaff) {
        this.salesStaff = salesStaff;
    }

    public String getCustomer() {
        return customer;
    }

    public void setCustomer(String customer) {
        this.customer = customer;
    }

    public String getStorageLocation() {
        return storageLocation;
    }

    public void setStorageLocation(String storageLocation) {
        this.storageLocation = storageLocation;
    }

    public String getSpecModel() {
        return specModel;
    }

    public void setSpecModel(String specModel) {
        this.specModel = specModel;
    }

    public String getSn() {
        return sn;
    }

    public void setSn(String sn) {
        this.sn = sn;
    }

    public String getRmaNo() {
        return rmaNo;
    }

    public void setRmaNo(String rmaNo) {
        this.rmaNo = rmaNo;
    }

    public String getAppearancePhenomenon() {
        return appearancePhenomenon;
    }

    public void setAppearancePhenomenon(String appearancePhenomenon) {
        this.appearancePhenomenon = appearancePhenomenon;
    }

    public String getCustomerFeedbackFailure() {
        return customerFeedbackFailure;
    }

    public void setCustomerFeedbackFailure(String customerFeedbackFailure) {
        this.customerFeedbackFailure = customerFeedbackFailure;
    }

    public String getFailureCategory() {
        return failureCategory;
    }

    public void setFailureCategory(String failureCategory) {
        this.failureCategory = failureCategory;
    }

    public String getNeedRmaAnalysis() {
        return needRmaAnalysis;
    }

    public void setNeedRmaAnalysis(String needRmaAnalysis) {
        this.needRmaAnalysis = needRmaAnalysis;
    }

    public String getShippingSpecialRequirements() {
        return shippingSpecialRequirements;
    }

    public void setShippingSpecialRequirements(String shippingSpecialRequirements) {
        this.shippingSpecialRequirements = shippingSpecialRequirements;
    }

    public String getReturnedProductType() {
        return returnedProductType;
    }

    public void setReturnedProductType(String returnedProductType) {
        this.returnedProductType = returnedProductType;
    }

    public String getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(String returnDate) {
        this.returnDate = returnDate;
    }

    public String getShipmentDate() {
        return shipmentDate;
    }

    public void setShipmentDate(String shipmentDate) {
        this.shipmentDate = shipmentDate;
    }

    public String getNeedPriorityAnalysis() {
        return needPriorityAnalysis;
    }

    public void setNeedPriorityAnalysis(String needPriorityAnalysis) {
        this.needPriorityAnalysis = needPriorityAnalysis;
    }

    public String getTrackingNumber() {
        return trackingNumber;
    }

    public void setTrackingNumber(String trackingNumber) {
        this.trackingNumber = trackingNumber;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getProductionLine() {
        return productionLine;
    }

    public void setProductionLine(String productionLine) {
        this.productionLine = productionLine;
    }

    public String getSubmittedToEngineering() {
        return submittedToEngineering;
    }

    public void setSubmittedToEngineering(String submittedToEngineering) {
        this.submittedToEngineering = submittedToEngineering;
    }

    public String getEngineeringReceivedDate() {
        return engineeringReceivedDate;
    }

    public void setEngineeringReceivedDate(String engineeringReceivedDate) {
        this.engineeringReceivedDate = engineeringReceivedDate;
    }

    public String getFlatnessRetestResult() {
        return flatnessRetestResult;
    }

    public void setFlatnessRetestResult(String flatnessRetestResult) {
        this.flatnessRetestResult = flatnessRetestResult;
    }

    public String getInsulationTestResult() {
        return insulationTestResult;
    }

    public void setInsulationTestResult(String insulationTestResult) {
        this.insulationTestResult = insulationTestResult;
    }

    public String getLeakageTestResult() {
        return leakageTestResult;
    }

    public void setLeakageTestResult(String leakageTestResult) {
        this.leakageTestResult = leakageTestResult;
    }

    public String getDeadChipRetestResult() {
        return deadChipRetestResult;
    }

    public void setDeadChipRetestResult(String deadChipRetestResult) {
        this.deadChipRetestResult = deadChipRetestResult;
    }

    public String getCurrentLocation() {
        return currentLocation;
    }

    public void setCurrentLocation(String currentLocation) {
        this.currentLocation = currentLocation;
    }

    public String getResponsibleParty() {
        return responsibleParty;
    }

    public void setResponsibleParty(String responsibleParty) {
        this.responsibleParty = responsibleParty;
    }

    public String getFailureType() {
        return failureType;
    }

    public void setFailureType(String failureType) {
        this.failureType = failureType;
    }

    public String getSpecificCauseAnalysis() {
        return specificCauseAnalysis;
    }

    public void setSpecificCauseAnalysis(String specificCauseAnalysis) {
        this.specificCauseAnalysis = specificCauseAnalysis;
    }

    public String getHandlingMethod() {
        return handlingMethod;
    }

    public void setHandlingMethod(String handlingMethod) {
        this.handlingMethod = handlingMethod;
    }
}