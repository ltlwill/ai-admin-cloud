package cn.iocoder.yudao.module.erp.service.rmaanalysisconfig;

import cn.iocoder.yudao.module.erp.dal.mysql.rmaapplyreturn.RmaApplyReturnMapper;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import cn.iocoder.yudao.module.erp.controller.admin.rmaanalysisconfig.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.rmaanalysisconfig.RmaAnalysisConfigDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.erp.dal.mysql.rmaanalysisconfig.RmaAnalysisConfigMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.erp.enums.ErrorCodeConstants.*;

/**
 * RMA产品分析配置 Service 实现类
 *
 * @author 星汉管理员
 */
@Service
@Validated
public class RmaAnalysisConfigServiceImpl implements RmaAnalysisConfigService {

    @Resource
    private RmaAnalysisConfigMapper rmaAnalysisConfigMapper;
    @Resource
    private RmaApplyReturnMapper rmaApplyReturnMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createRmaAnalysisConfig(RmaAnalysisConfigSaveReqVO createReqVO) {
        // 插入
        RmaAnalysisConfigDO rmaAnalysisConfig = BeanUtils.toBean(createReqVO, RmaAnalysisConfigDO.class);
        rmaAnalysisConfigMapper.insert(rmaAnalysisConfig);
        // 返回
        return rmaAnalysisConfig.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateRmaAnalysisConfig(RmaAnalysisConfigSaveReqVO updateReqVO) {
        // 校验存在
        validateRmaAnalysisConfigExists(updateReqVO.getId());
        // 更新
        RmaAnalysisConfigDO updateObj = BeanUtils.toBean(updateReqVO, RmaAnalysisConfigDO.class);
        RmaAnalysisConfigDO cfg = rmaAnalysisConfigMapper.selectById(updateObj.getId());
        if(!cfg.getTechLeaderId().equals(updateObj.getTechLeaderId())){
            rmaApplyReturnMapper.batchUpdateRmaApplyReturnTechInfo(updateReqVO);
        }
        rmaAnalysisConfigMapper.updateById(updateObj);
    }

    @Override
    public void deleteRmaAnalysisConfig(Long id) {
        // 校验存在
        validateRmaAnalysisConfigExists(id);
        // 删除
        rmaAnalysisConfigMapper.deleteById(id);
    }

    private void validateRmaAnalysisConfigExists(Long id) {
        if (rmaAnalysisConfigMapper.selectById(id) == null) {
            throw exception(RMA_ANALYSIS_CONFIG_NOT_EXISTS);
        }
    }

    @Override
    public RmaAnalysisConfigDO getRmaAnalysisConfig(Long id) {
        return rmaAnalysisConfigMapper.selectById(id);
    }

    @Override
    public PageResult<RmaAnalysisConfigDO> getRmaAnalysisConfigPage(RmaAnalysisConfigPageReqVO pageReqVO) {
        return rmaAnalysisConfigMapper.selectPage(pageReqVO);
    }

    @Override
    public List<RmaAnalysisConfigDO> getRmaAnalysisConfigSimpleList(RmaAnalysisConfigPageReqVO pageReqVO){
        return rmaAnalysisConfigMapper.selectList(pageReqVO);
    }

}