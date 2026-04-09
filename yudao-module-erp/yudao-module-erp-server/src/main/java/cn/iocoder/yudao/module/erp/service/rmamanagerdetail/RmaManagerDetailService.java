package cn.iocoder.yudao.module.erp.service.rmamanagerdetail;

import java.util.*;
import jakarta.validation.*;
import cn.iocoder.yudao.module.erp.controller.admin.rmamanagerdetail.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.rmamanagerdetail.RmaManagerDetailDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;

/**
 * RMA退货管理明细 Service 接口
 *
 * @author 星汉管理员
 */
public interface RmaManagerDetailService {

    /**
     * 创建RMA退货管理明细
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createRmaManagerDetail(@Valid RmaManagerDetailSaveReqVO createReqVO);

    /**
     * 更新RMA退货管理明细
     *
     * @param updateReqVO 更新信息
     */
    void updateRmaManagerDetail(@Valid RmaManagerDetailSaveReqVO updateReqVO);

    /**
     * 删除RMA退货管理明细
     *
     * @param id 编号
     */
    void deleteRmaManagerDetail(Integer id);

    /**
     * 获得RMA退货管理明细
     *
     * @param id 编号
     * @return RMA退货管理明细
     */
    RmaManagerDetailDO getRmaManagerDetail(Integer id);

    /**
     * 获得RMA退货管理明细分页
     *
     * @param pageReqVO 分页查询
     * @return RMA退货管理明细分页
     */
    PageResult<RmaManagerDetailDO> getRmaManagerDetailPage(RmaManagerDetailPageReqVO pageReqVO);

}