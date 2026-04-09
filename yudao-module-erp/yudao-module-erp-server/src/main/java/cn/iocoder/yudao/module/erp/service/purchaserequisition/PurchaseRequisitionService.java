package cn.iocoder.yudao.module.erp.service.purchaserequisition;

import java.util.*;
import jakarta.validation.*;
import cn.iocoder.yudao.module.erp.controller.admin.purchaserequisition.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.purchaserequisition.PurchaseRequisitionDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;

/**
 * 采购申请单 Service 接口
 *
 * @author 星汉管理员
 */
public interface PurchaseRequisitionService {

    /**
     * 创建采购申请单
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createPurchaseRequisition(@Valid PurchaseRequisitionSaveReqVO createReqVO);

    /**
     * 更新采购申请单
     *
     * @param updateReqVO 更新信息
     */
    void updatePurchaseRequisition(@Valid PurchaseRequisitionSaveReqVO updateReqVO);

    /**
     * 删除采购申请单
     *
     * @param id 编号
     */
    void deletePurchaseRequisition(Integer id);

    /**
     * 获得采购申请单
     *
     * @param id 编号
     * @return 采购申请单
     */
    PurchaseRequisitionDO getPurchaseRequisition(Integer id);

    /**
     * 获得采购申请单分页
     *
     * @param pageReqVO 分页查询
     * @return 采购申请单分页
     */
    PageResult<PurchaseRequisitionDO> getPurchaseRequisitionPage(PurchaseRequisitionPageReqVO pageReqVO);

}