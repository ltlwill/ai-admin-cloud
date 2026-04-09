package cn.iocoder.yudao.module.erp.controller.admin.product.vo.product;

import com.alibaba.excel.annotation.ExcelProperty;

public class ErpProductExcelParseVO {

    @ExcelProperty("物料名称")
    private String name;

    @ExcelProperty("规格")
    private String standard;

    @ExcelProperty("成品料号")
    private String materialCode;

    @ExcelProperty("芯片路数")
    private Integer chipChannels;

    @ExcelProperty("壳体")
    private String shellType;

    @ExcelProperty("车间")
    private String workshop;

    @ExcelProperty("芯片类型")
    private String chipType;

    @ExcelProperty("系列")
    private String series;

    @ExcelProperty("产品系列")
    private String productSeries;

    @ExcelProperty("物料名称")
    private String materialName;

    @ExcelProperty("规格")
    private String specModel;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getStandard() {
        return standard;
    }

    public void setStandard(String standard) {
        this.standard = standard;
    }

    public String getMaterialCode() {
        return materialCode;
    }

    public void setMaterialCode(String materialCode) {
        this.materialCode = materialCode;
    }

    public Integer getChipChannels() {
        return chipChannels;
    }

    public void setChipChannels(Integer chipChannels) {
        this.chipChannels = chipChannels;
    }

    public String getShellType() {
        return shellType;
    }

    public void setShellType(String shellType) {
        this.shellType = shellType;
    }

    public String getWorkshop() {
        return workshop;
    }

    public void setWorkshop(String workshop) {
        this.workshop = workshop;
    }

    public String getChipType() {
        return chipType;
    }

    public void setChipType(String chipType) {
        this.chipType = chipType;
    }

    public String getSeries() {
        return series;
    }

    public void setSeries(String series) {
        this.series = series;
    }

    public String getProductSeries() {
        return productSeries;
    }

    public void setProductSeries(String productSeries) {
        this.productSeries = productSeries;
    }

    public String getMaterialName() {
        return materialName;
    }

    public void setMaterialName(String materialName) {
        this.materialName = materialName;
    }

    public String getSpecModel() {
        return specModel;
    }

    public void setSpecModel(String specModel) {
        this.specModel = specModel;
    }
}