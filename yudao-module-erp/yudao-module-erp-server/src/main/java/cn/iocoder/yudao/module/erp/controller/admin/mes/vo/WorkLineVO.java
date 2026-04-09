package cn.iocoder.yudao.module.erp.controller.admin.mes.vo;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class WorkLineVO {
    private Integer id;
    private String desc;
    private String code;

    private Integer workCenterId;
}

