package cn.iocoder.yudao.module.erp.service.rmano;

import java.util.*;
import jakarta.validation.*;
import cn.iocoder.yudao.module.erp.controller.admin.rmano.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.rmano.RmaNoDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;

/**
 * RMA客退申请编号 Service 接口
 *
 * @author 星汉管理员
 */
public interface RmaNoService {

    /**
     * 创建RMA客退申请编号
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createRmaNo(@Valid RmaNoSaveReqVO createReqVO);

    /**
     * 更新RMA客退申请编号
     *
     * @param updateReqVO 更新信息
     */
    void updateRmaNo(@Valid RmaNoSaveReqVO updateReqVO);

    /**
     * 删除RMA客退申请编号
     *
     * @param id 编号
     */
    void deleteRmaNo(Integer id);

    /**
     * 获得RMA客退申请编号
     *
     * @param id 编号
     * @return RMA客退申请编号
     */
    RmaNoDO getRmaNo(Integer id);

    /**
     * 获得RMA客退申请编号分页
     *
     * @param pageReqVO 分页查询
     * @return RMA客退申请编号分页
     */
    PageResult<RmaNoDO> getRmaNoPage(RmaNoPageReqVO pageReqVO);

    /**
     *  生成RMA编号
     * @return
     */
    String generateRmaNo();

}