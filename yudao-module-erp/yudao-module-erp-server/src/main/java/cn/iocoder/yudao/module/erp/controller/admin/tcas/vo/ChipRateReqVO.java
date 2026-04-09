package cn.iocoder.yudao.module.erp.controller.admin.tcas.vo;


import cn.iocoder.yudao.framework.common.pojo.SortablePageParam;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - PC1与PC3芯片不良率 request VO,时间")
@Data
@Builder
@ToString(callSuper = true)
public class ChipRateReqVO extends SortablePageParam {
    /**
     * 开始日期
     */
    //@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @Schema(description = "开始日期")
    private String startTime;
    /**
     * 结束日期
     */
    //@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @Schema(description = "结束日期")
    private String endTime;
    /**
     * 产品型号
     */
    @Schema(description = "产品型号")
    private String productCode;
    /**
     * 产品型号
     */
    @Schema(description = "工单单号")
    private String orderNo;
    /**
     * 序列号集合
     */
    @Schema(description = "序列号集合")
    private List<String> rcardNoList;


    @Schema(description = "当前页码")
    private Integer pageNo;

    @Schema(description = "当前页面展示条数")
    private Integer pageSize;


    @Schema(description = "偏移量")
    private Integer offset;



    @Schema(description = "创建时间", example = "[2022-07-01 00:00:00, 2022-07-01 23:59:59]")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime[] createTime;





}
