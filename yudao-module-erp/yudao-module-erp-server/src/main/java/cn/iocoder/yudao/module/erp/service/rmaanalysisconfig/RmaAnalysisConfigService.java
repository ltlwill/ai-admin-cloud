package cn.iocoder.yudao.module.erp.service.rmaanalysisconfig;

import java.util.*;
import jakarta.validation.*;
import cn.iocoder.yudao.module.erp.controller.admin.rmaanalysisconfig.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.rmaanalysisconfig.RmaAnalysisConfigDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;

/**
 * RMA产品分析配置 Service 接口
 *
 * @author 星汉管理员
 */
public interface RmaAnalysisConfigService {

    /**
     * 创建RMA产品分析配置
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createRmaAnalysisConfig(@Valid RmaAnalysisConfigSaveReqVO createReqVO);

    /**
     * 更新RMA产品分析配置
     *
     * @param updateReqVO 更新信息
     */
    void updateRmaAnalysisConfig(@Valid RmaAnalysisConfigSaveReqVO updateReqVO);

    /**
     * 删除RMA产品分析配置
     *
     * @param id 编号
     */
    void deleteRmaAnalysisConfig(Long id);

    /**
     * 获得RMA产品分析配置
     *
     * @param id 编号
     * @return RMA产品分析配置
     */
    RmaAnalysisConfigDO getRmaAnalysisConfig(Long id);

    /**
     * 获得RMA产品分析配置分页
     *
     * @param pageReqVO 分页查询
     * @return RMA产品分析配置分页
     */
    PageResult<RmaAnalysisConfigDO> getRmaAnalysisConfigPage(RmaAnalysisConfigPageReqVO pageReqVO);

    /**
     * 获得RMA产品分析配置列表, 用于 Excel 导出
     * @param pageReqVO
     * @return
     */
    List<RmaAnalysisConfigDO> getRmaAnalysisConfigSimpleList(RmaAnalysisConfigPageReqVO pageReqVO);

}