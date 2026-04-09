package cn.iocoder.yudao.module.erp.service.rmaliabilitydetermination;

import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import cn.iocoder.yudao.module.erp.controller.admin.rmaliabilitydetermination.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.rmaliabilitydetermination.RmaLiabilityDeterminationDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.erp.dal.mysql.rmaliabilitydetermination.RmaLiabilityDeterminationMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.erp.enums.ErrorCodeConstants.*;

/**
 * 责任判定 Service 实现类
 *
 * @author 星汉管理员
 */
@Service
@Validated
public class RmaLiabilityDeterminationServiceImpl implements RmaLiabilityDeterminationService {

    @Resource
    private RmaLiabilityDeterminationMapper rmaLiabilityDeterminationMapper;

    @Override
    public Integer createRmaLiabilityDetermination(RmaLiabilityDeterminationSaveReqVO createReqVO) {
        // 插入
        RmaLiabilityDeterminationDO rmaLiabilityDetermination = BeanUtils.toBean(createReqVO, RmaLiabilityDeterminationDO.class);
        rmaLiabilityDetermination.setDeleted(Boolean.FALSE);
        rmaLiabilityDeterminationMapper.insert(rmaLiabilityDetermination);
        // 返回
        return rmaLiabilityDetermination.getId();
    }

    @Override
    public void updateRmaLiabilityDetermination(RmaLiabilityDeterminationSaveReqVO updateReqVO) {
        // 更新
        RmaLiabilityDeterminationDO updateObj = BeanUtils.toBean(updateReqVO, RmaLiabilityDeterminationDO.class);
        rmaLiabilityDeterminationMapper.updateById(updateObj);
    }

    @Override
    public void deleteRmaLiabilityDetermination(Integer id) {
        // 删除
        rmaLiabilityDeterminationMapper.deleteById(id);
    }



    @Override
    public RmaLiabilityDeterminationDO getRmaLiabilityDetermination(Integer id) {
        return rmaLiabilityDeterminationMapper.selectById(id);
    }

    @Override
    public PageResult<RmaLiabilityDeterminationDO> getRmaLiabilityDeterminationPage(RmaLiabilityDeterminationPageReqVO pageReqVO) {
        return rmaLiabilityDeterminationMapper.selectPage(pageReqVO);
    }

    @Override
    public List<RmaLiabilityDeterminationDO> getRmaLiabilityDeterminationSimpleList(RmaLiabilityDeterminationPageReqVO pageReqVO){
        return rmaLiabilityDeterminationMapper.selectList(pageReqVO);
    }


    @Override
    public List<String> getExecptionList() {
        return rmaLiabilityDeterminationMapper.getExecptionList();
    }

    @Override
    public List<RmaLiabilityDeterminationDO> getLiabilityDeterminationList(String exceptionReason) {
        List<RmaLiabilityDeterminationDO> liabilityDeterminationList = rmaLiabilityDeterminationMapper.getLiabilityDeterminationList(exceptionReason);
        return liabilityDeterminationList;
    }
}