package cn.iocoder.yudao.module.erp.controller.admin.cloudstorage.vo;

import cn.iocoder.yudao.framework.common.pojo.SortablePageParam;
import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 网盘分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
//public class CloudStoragePageReqVO extends PageParam {
public class CloudStoragePageReqVO extends SortablePageParam {

    @Schema(description = "文件ID", example = "15392")
    private Long fileId;

    @Schema(description = "文件名", example = "张三")
    private String fileName;

    @Schema(description = "文件链接", example = "https://www.iocoder.cn")
    private String fileUrl;

    @Schema(description = "文件后缀")
    private String fileExt;

    @Schema(description = "文件大小(字节)")
    private Long fileSize;

    @Schema(description = "文件类型(0:文件夹,1:文件)", example = "2")
    private Integer fileType;

    @Schema(description = "父文件ID(0:顶层文件夹)", example = "11833")
    private Long parentId;

    @Schema(description = "父文件名称", example = "张三")
    private String parentName;

    @Schema(description = "创建人所属部门ID", example = "6453")
    private Long deptId;

    @Schema(description = "创建人所属部门名称", example = "赵六")
    private String deptName;

    @Schema(description = "文件夹全路径")
    private String folderFullPath;

    @Schema(description = "创建者名称", example = "张三")
    private String creatorName;

    @Schema(description = "更新者名称", example = "张三")
    private String updaterName;

    @Schema(description = "删除者ID", example = "11833")
    private String deletedBy;

    @Schema(description = "删除者名称", example = "张三")
    private String deletedName;

    @Schema(description = "删除时间", example = "2022-07-08 07:32:00")
    private String deletedTime;

    @Schema(description = "状态（0-启用，1-禁用）", example = "2")
    private Integer status;

    @Schema(description = "是否删除（0-未删除，1-已删除）", example = "2")
    private Integer deleted;

    @Schema(description = "备注", example = "你猜")
    private String remark;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    @Schema(description = "更新时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] updateTime;

    private Integer userType;

    private String[] includeExts;

    private String[] excludeExts;

    public static class UserType {
        public static final Integer SUPER_ADMIN = 0;
        public static final Integer DEPT_ADMIN = 1;
        public static final Integer REGULAR_USER = 2;
    }

}