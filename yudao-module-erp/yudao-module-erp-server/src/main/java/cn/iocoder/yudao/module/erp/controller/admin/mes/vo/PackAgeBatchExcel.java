package cn.iocoder.yudao.module.erp.controller.admin.mes.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.ToString;

import java.util.Date;


//@Data
public class PackAgeBatchExcel {

    @ExcelProperty(value = "序列号", index = 0)
    @ColumnWidth(15)
    private String serialNo;

    @ExcelProperty(value = "工单号", index = 1)
    @ColumnWidth(15)
    private String orderNo;

    @ExcelProperty(value = "入库批次号", index = 2)
    @ColumnWidth(15)
    private String batchNo;

    @ExcelProperty(value = "规格型号", index = 3)
    @ColumnWidth(15)
    private String materialModel;

    @ExcelProperty(value = "产品编码", index = 4)
    @ColumnWidth(15)
    private String productCode;

    @ExcelProperty(value = "入库位置", index = 5)
    @ColumnWidth(15)
    private String station;

    @ExcelProperty(value = "客户代码", index = 6)
    @ColumnWidth(15)
    private String customerCode;

    public String getSerialNo() {
        return serialNo;
    }

    public void setSerialNo(String serialNo) {
        this.serialNo = serialNo;
    }

    public String getOrderNo() {
        return orderNo;
    }

    public void setOrderNo(String orderNo) {
        this.orderNo = orderNo;
    }

    public String getBatchNo() {
        return batchNo;
    }

    public void setBatchNo(String batchNo) {
        this.batchNo = batchNo;
    }

    public String getMaterialModel() {
        return materialModel;
    }

    public void setMaterialModel(String materialModel) {
        this.materialModel = materialModel;
    }

    public String getProductCode() {
        return productCode;
    }

    public void setProductCode(String productCode) {
        this.productCode = productCode;
    }

    public String getStation() {
        return station;
    }

    public void setStation(String station) {
        this.station = station;
    }

    public String getCustomerCode() {
        return customerCode;
    }

    public void setCustomerCode(String customerCode) {
        this.customerCode = customerCode;
    }
}
