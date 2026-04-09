package cn.iocoder.yudao.module.erp.controller.admin.jindie.vo;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;


@Data
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MaterialLibraryRespVO extends BaseDO {

    @Schema(description = "物料ID")
    private Long materialId;

    @Schema(description = "物料编码")
    @ExcelProperty("物料编码")
    private String materialCode;

    @Schema(description = "物料编码")
    @ExcelProperty("物料编码")
    private String materialName;

    @Schema(description = "壳体")
    @ExcelProperty("壳体")
    private String shellType;

    @Schema(description = "规格型号")
    @ExcelProperty("规格型号")
    private String specModel;

    @Schema(description = "芯片数")
    @ExcelProperty("芯片数")
    private String chipChannels;
}
