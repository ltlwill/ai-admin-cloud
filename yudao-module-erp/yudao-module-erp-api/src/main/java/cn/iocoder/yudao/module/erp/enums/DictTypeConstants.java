package cn.iocoder.yudao.module.erp.enums;

/**
 * ERP 字典类型的枚举类
 *
 * @author 芋道源码
 */
public interface DictTypeConstants {

    String AUDIT_STATUS = "erp_audit_status"; // 审核状态
    String STOCK_RECORD_BIZ_TYPE = "erp_stock_record_biz_type"; // 库存明细的业务类型
    String PRODUCE_ORDER_STATUS = "poduce_order_status"; // 订单状态
    String ERP_PRODUCTION_ORDER_PRIORITY = "erp_production_order_priority"; // ERP 生产计划单优先级
    String ERP_SALE_OPPORTUNITY_APPROVE_STATUS  = "erp_sale_opportunity_approve_status";
    String ERP_SALE_OPPORTUNITY_RD_STATUS = "erp_sale_opportunity_rd_status";
    String ERP_SALE_OPPORTUNITY_RD_SCOPE = "erp_sale_opportunity_rd_scope";
    String ERP_SALE_OPPORTUNITY_TERMINATION_STATUS = "erp_sale_opportunity_termination_status";
    String ERP_PROJECT_EVALUATION_STATUS = "erp_project_evaluation_status";
    String ERP_REQUISITION_ORDER_SCHEDULE_STATE = "erp_requisition_order_schedule_state"; // ERP 需求订单是否排产
    String ERP_PLAN_ORDER_MIN_SCHEDULE_PERIOD = "erp_plan_order_min_schedule_period"; // EPR生产订单排产最小周期
    String ERP_SALE_OPPORTUNITY_PLM_PROJECT_TYPE_RELATION = "erp_sale_opportunity_plm_project_type_relation"; // ERP 销售机会与PLM系统项目类型对照
    String ERP_PLAN_ORDER_SCHEDULE_MONTH = "erp_plan_order_schedule_month"; // EPR生产订单最前需排产月份
}
