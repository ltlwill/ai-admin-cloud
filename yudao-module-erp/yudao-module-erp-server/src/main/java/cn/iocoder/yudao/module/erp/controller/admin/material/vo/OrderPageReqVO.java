package cn.iocoder.yudao.module.erp.controller.admin.material.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - ")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class OrderPageReqVO extends PageParam {

    @Schema(description = "ID", example = "1001")
    private Long id;
    @Schema(description = "名称", example = "张三")
    private String name;
    @Schema(description = "创建时间")
    private LocalDateTime createTime;
}