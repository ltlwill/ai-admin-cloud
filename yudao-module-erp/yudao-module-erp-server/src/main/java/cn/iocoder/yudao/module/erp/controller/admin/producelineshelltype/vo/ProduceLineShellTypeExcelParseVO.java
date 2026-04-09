package cn.iocoder.yudao.module.erp.controller.admin.producelineshelltype.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "管理后台 - 产线壳体关系Excel导入 Request VO")
public class ProduceLineShellTypeExcelParseVO {

    @ExcelProperty("壳体")
    private String shellType;

    private Long workShopId;

    private Long produceLineId;

    @ExcelProperty("产线编码")
    private String produceLineCode;

    private Integer status;

    private String remark;

    public String getShellType() {
        return shellType;
    }

    public void setShellType(String shellType) {
        this.shellType = shellType;
    }

    public Long getWorkShopId() {
        return workShopId;
    }

    public void setWorkShopId(Long workShopId) {
        this.workShopId = workShopId;
    }

    public Long getProduceLineId() {
        return produceLineId;
    }

    public void setProduceLineId(Long produceLineId) {
        this.produceLineId = produceLineId;
    }

    public String getProduceLineCode() {
        return produceLineCode;
    }

    public void setProduceLineCode(String produceLineCode) {
        this.produceLineCode = produceLineCode;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }
}