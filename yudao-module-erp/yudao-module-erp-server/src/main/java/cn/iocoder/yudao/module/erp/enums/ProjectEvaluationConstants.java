/**
 * @author TianLong Liu
 * @date 2025-11-18 10:02:49
 * @description
 */

package cn.iocoder.yudao.module.erp.enums;

/**
 * @author TianLong Liu
 * @date 2025-11-18 10:02:49
 */
public final class ProjectEvaluationConstants {
//    附件类型(0-CRM基本信息附件,1-CRM研发反馈附件,2-高级研发附件,3-设计附件,4-α样品附件,5-销售附件)

    /**
     * 附件类型
     */
    public final class AttachmentType{
        public static final int CRM_BASIC = 0; // CRM基本信息附件
        public static final int CRM_RD_FEEDBACK = 1; // CRM研发反馈附件
        public static final int SENIOR_RD = 2; // 高级研发附件
        public static final int INITIATION = 3; // 立项附件
        public static final int DESIGN_RD = 4; // 设计附件
        public static final int SAMPLE = 5; // α样品附件
        public static final int SALE = 6; // 销售附件(客户小订单)
        public static final int RD_OPT = 7; // 光学研发附件
        public static final int RD_MECH = 8; // 机械研发附件
    }

    public final class Stage{
        public static final String DP1A_DP0B = "DP1A-DP0B";
        public static final String DP1B_DP1A = "DP1B-DP1A";
        public static final String DP2A_DP1B = "DP2A-DP1B";
    }

    public final class RdTptStage{
        public static final String T1_T2 = "T1-T2";
        public static final String T2_T3 = "T2-T3";
        public static final String T3_T4 = "T3-T4";
        public static final String T4_T5 = "T4-T5";
        public static final String T5_T6 = "T5-T6";
        public static final String T6_T7 = "T6-T7";
    }

    public final class RdTptType{
        public static final int NORMAL = 0;      // 正常
        public static final int DELAY = 1;       // 延期
        public static final int DELAY_LONG = 2;  // 超长延期
    }
}
