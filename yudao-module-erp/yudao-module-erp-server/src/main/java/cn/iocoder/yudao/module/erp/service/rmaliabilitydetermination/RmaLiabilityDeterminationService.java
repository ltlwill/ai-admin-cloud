package cn.iocoder.yudao.module.erp.service.rmaliabilitydetermination;

import java.util.*;
import jakarta.validation.*;
import cn.iocoder.yudao.module.erp.controller.admin.rmaliabilitydetermination.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.rmaliabilitydetermination.RmaLiabilityDeterminationDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;

/**
 * 责任判定 Service 接口
 *
 * @author 星汉管理员
 */
public interface RmaLiabilityDeterminationService {

    /**
     * 创建责任判定
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createRmaLiabilityDetermination(@Valid RmaLiabilityDeterminationSaveReqVO createReqVO);

    /**
     * 更新责任判定
     *
     * @param updateReqVO 更新信息
     */
    void updateRmaLiabilityDetermination(@Valid RmaLiabilityDeterminationSaveReqVO updateReqVO);

    /**
     * 删除责任判定
     *
     * @param id 编号
     */
    void deleteRmaLiabilityDetermination(Integer id);

    /**
     * 获得责任判定
     *
     * @param id 编号
     * @return 责任判定
     */
    RmaLiabilityDeterminationDO getRmaLiabilityDetermination(Integer id);

    /**
     * 获得责任判定分页
     *
     * @param pageReqVO 分页查询
     * @return 责任判定分页
     */
    PageResult<RmaLiabilityDeterminationDO> getRmaLiabilityDeterminationPage(RmaLiabilityDeterminationPageReqVO pageReqVO);

    /**
     * 获取满足条件的数据
     * @param pageReqVO
     * @return
     */
    List<RmaLiabilityDeterminationDO> getRmaLiabilityDeterminationSimpleList(RmaLiabilityDeterminationPageReqVO pageReqVO);

    List<String> getExecptionList();

    List<RmaLiabilityDeterminationDO> getLiabilityDeterminationList(String exceptionReason);

}