package cn.iocoder.yudao.module.edu.enums;

import cn.iocoder.yudao.framework.common.exception.ErrorCode;

/**
 * EDU 错误码枚举类
 * <p>
 * edu 系统，使用 1-040-000-000 段
 */
public interface ErrorCodeConstants {

    // ========== EDU 供应商（1-040-100-000） ==========
    ErrorCode SUPPLIER_NOT_EXISTS = new ErrorCode(1-040-100-000, "供应商不存在");
    ErrorCode SUPPLIER_NOT_ENABLE = new ErrorCode(1-040-100-001, "供应商({})未启用");

    // ========== EDU **** 1-040-200-000==========
    ErrorCode VISITOR_RECORDS_NOT_EXISTS = new ErrorCode(1-040-200-000, "未知");
    ErrorCode RESOURCE_CATEGORY_NOT_EXISTS = new ErrorCode(1-040-200-001, "资源不存在");
    ErrorCode COURSEWARE_NOT_EXISTS = new ErrorCode(1-040-200-002, "课件不存在");
    ErrorCode FILE_IS_NULL = new ErrorCode(1-040-200-003, "课件文件为空");
    ErrorCode COURSE_NOT_EXISTS = new ErrorCode(1-040-200-004, "课程不存在");
    ErrorCode COURSE_COURSEWARE_NOT_EXISTS = new ErrorCode(1-040-200-005, "课程与课件关系不存在");
    ErrorCode COVER_IMAGE_NOT_EXISTS = new ErrorCode(1-040-200-006, "封面图不存在");
    ErrorCode COVER_IMAGE_NOT_ALLOW_NULL = new ErrorCode(1-040-200-007, "请选择封面图再发布课程");
    ErrorCode COURSEWARE_NOT_ALLOW_NULL = new ErrorCode(1-040-201-000, "请添加课件再发布课程");
    ErrorCode USER_NOT_EXISTS = new ErrorCode(1-040-201-001, "用户不存在");
}
