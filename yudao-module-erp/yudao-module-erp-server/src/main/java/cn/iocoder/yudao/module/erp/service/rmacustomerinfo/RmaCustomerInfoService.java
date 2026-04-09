package cn.iocoder.yudao.module.erp.service.rmacustomerinfo;

import java.util.*;
import jakarta.validation.*;
import cn.iocoder.yudao.module.erp.controller.admin.rmacustomerinfo.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.rmacustomerinfo.RmaCustomerInfoDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;

/**
 * RMA客户信息 Service 接口
 *
 * @author 星汉管理员
 */
public interface RmaCustomerInfoService {

    /**
     * 创建RMA客户信息
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createRmaCustomerInfo(@Valid RmaCustomerInfoSaveReqVO createReqVO);

    /**
     * 更新RMA客户信息
     *
     * @param updateReqVO 更新信息
     */
    void updateRmaCustomerInfo(@Valid RmaCustomerInfoSaveReqVO updateReqVO);

    /**
     * 更新RMA客户信息
     *
     * @param id 编号
     * @param status 状态
     */
    void updateRmaCustomerInfoStatus(Long id, Integer status);

    /**
     * 删除RMA客户信息
     *
     * @param id 编号
     */
    void deleteRmaCustomerInfo(Long id);

    /**
     * 获得RMA客户信息
     *
     * @param id 编号
     * @return RMA客户信息
     */
    RmaCustomerInfoDO getRmaCustomerInfo(Long id);

    /**
     * 获得RMA客户信息分页
     *
     * @param pageReqVO 分页查询
     * @return RMA客户信息分页
     */
    PageResult<RmaCustomerInfoDO> getRmaCustomerInfoPage(RmaCustomerInfoPageReqVO pageReqVO);

    /**
     * 获得RMA客户信息列表, 用于 SELECT 框
     *
     * @param pageReqVO 分页查询
     * @return RMA客户信息列表
     */
    List<RmaCustomerInfoDO> getRmaCustomerInfoSimpleList(RmaCustomerInfoPageReqVO pageReqVO);

}