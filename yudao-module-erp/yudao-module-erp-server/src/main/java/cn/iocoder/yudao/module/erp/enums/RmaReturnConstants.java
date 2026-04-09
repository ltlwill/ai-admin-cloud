/**
 * @author TianLong Liu
 * @date 2026-01-21 14:12:06
 * @description
 */

package cn.iocoder.yudao.module.erp.enums;

/**
 * @author TianLong Liu
 * @date 2026-01-21 14:12:06
 */
public final class RmaReturnConstants {

    public static final String RMA_TOKEN_KEY_PREFIX = "rma:";

    public static class Verify{
        public static final int UN_APPLY = 0;      // 未申请
        public static final int UN_REVIEWED = 1;   // 未审核
        public static final int REVIEWED = 2;      // 审核通过
        public static final int REVIEW_FAILED = 3; // 审核失败
    }

    public static class AcceptStatus{
        public static final String ACCEPTED = "Y";      // 已接收
        public static final String NEW_ACCEPTED = "W";   // 新接收
        public static final String UN_ACCEPT = "N";      // 未接收
    }
}
