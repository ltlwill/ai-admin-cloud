/**
 * @author TianLong Liu
 * @date 2025-09-18 15:08:58
 * @description
 */

package cn.iocoder.yudao.module.erp.controller.admin.saleopportunity.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

/**
 *
 * @author TianLong Liu
 * @date 2025-09-18 15:08:58
 */

@Schema(description = "抢单系统 - 大屏数据统计VO")
@Data
@ExcelIgnoreUnannotated
public class SaleOpportunityStatisticsDataVO {
    private String code;
    private String name;
    private String projectLevel;
    private String customSpecModel;
    private String shellName;
    private String showUserName;
    private LocalDateTime showTime;
    private String rdStatus;
    private String rdType;
}
