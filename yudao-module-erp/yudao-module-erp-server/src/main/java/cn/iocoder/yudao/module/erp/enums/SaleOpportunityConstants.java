/**
 * @author TianLong Liu
 * @date 2025-08-26 14:22:16
 * @description
 */

package cn.iocoder.yudao.module.erp.enums;

/**
 * @author TianLong Liu
 * @date 2025-08-26 14:22:16
 */
public final class SaleOpportunityConstants {

    /**
     * 附件类型
     */
    public final class AttachmentType{
        public static final int BASIC = 0; // 基本信息附件
        public static final int RD_FEEDBACK = 1; // 研发反馈附件
        public static final int RD_OPTICAL = 2; // 光学研发附件
        public static final int RD_MECHANICAL = 3; // 机械研发附件
        public static final int RD_NPI_MECHANICAL = 4; // NPI研发附件
    }

    /**
     * 项目状态
     */
    public final class Status{
        public static final int UN_PUBLISH = 0; // 未发布
        public static final int PUBLISHED = 1;  // 已发布
        public static final int ACCEPTED = 2;  // 已接单
        public static final int CANCELED = 3;  // 已取消
        public static final int FINISHED = 4;  // 已完成
    }

    /**
     * 研发角色
     */
    public final class RdRole{
        public static final int RD_ADMIN = 0; // 研发管理员
        public static final int RD_OPTICAL = 1; // 光学研发
        public static final int RD_MECHANICAL = 2; // 机械研发
    }

    /**
     * 研发阶段
     */
    public final class RdStage{
        public static final int DP0 = 0; // dp0
        public static final int DP1 = 1; // dp1
        public static final int DP2 = 2; // dp2
        public static final int DP3 = 3; // dp3
        public static final int DP4 = 4; // dp4
    }

    /**
     * 研发类型
     */
    public final class RdType{
        public static final int OPTICAL = 0;    // 光学研发
        public static final int MECHANICAL = 1; // 机械研发
    }

    /**
     * 研发状态
     */
    public final class RdStatus{
        public static final int UN_START = 0;         // 未开始
        public static final int IN_DEVELOPMENT = 1;   // 研发中
        public static final int COMPLETED = 2;        // 已完成
    }

    /**
     * 审批状态
     */
    public final class ApproveStatus{
        public static final int UN_APPROVED = 0;         // 未审批
        public static final int APPROVED = 1;            // 审批通过
        public static final int NOT_APPROVED = 2;        // 审批不通过
    }

    /**
     * 研发范围
     */
    public final class RdScope{
        public static final int ALL = 0;             // 光学 + 机械
        public static final int OPTICAL_ONLY = 1;    // 仅光学
        public static final int MECHANICAL_ONLY = 2; // 仅机械
    }

    /**
     * 终止状态
     */
    public final class TerminationStatus{
        public static final int UN_TERMINATED = 0;         // 未终止
        public static final int TERMINATED = 1;            // 已终止
    }

    /**
     * 同步状态
     */
    public final class SyncStatus{
        public static final int UN_SYNC = 0;          // 未同步
        public static final int SUCCESS = 1;          // 同步成功
        public static final int FAIL = 2;             // 同步失败
    }

    /**
     * 同步类型
     */
    public final class SyncType{
        public static final int CREATE = 0;           // 新增
        public static final int UPDATE = 1;           // 修改
        public static final int DELETE = 2;           // 删除
    }

    public static final class PlmSyncInterface{
        public static final String CREATE_OR_UPDATE = "/api/Project/ProjectInsert";    // 新增/修改接口
        public static final String DELETE = "/api/Project/ProjectDelete";    // 删除接口
    }
}
