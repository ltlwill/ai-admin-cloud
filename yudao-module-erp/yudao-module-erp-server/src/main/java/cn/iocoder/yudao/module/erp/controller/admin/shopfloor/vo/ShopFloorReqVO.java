package cn.iocoder.yudao.module.erp.controller.admin.shopfloor.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - 车间管理分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ShopFloorReqVO extends PageParam {

    @Schema(description = "车间编号", example = "1001")
    private Long id;

    @Schema(description = "车间名称", example = "张三")
    private String name;

    @Schema(description = "状态（0-启用，1-禁用）", example = "2")
    private Integer status;


}