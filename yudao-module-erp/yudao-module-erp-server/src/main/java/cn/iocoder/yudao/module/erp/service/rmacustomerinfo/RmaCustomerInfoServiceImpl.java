package cn.iocoder.yudao.module.erp.service.rmacustomerinfo;

import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.erp.dal.mysql.rmaapplyreturn.RmaApplyReturnMapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import cn.iocoder.yudao.module.erp.controller.admin.rmacustomerinfo.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.rmacustomerinfo.RmaCustomerInfoDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.erp.dal.mysql.rmacustomerinfo.RmaCustomerInfoMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.erp.enums.ErrorCodeConstants.*;

/**
 * RMA客户信息 Service 实现类
 *
 * @author 星汉管理员
 */
@Service
@Validated
public class RmaCustomerInfoServiceImpl implements RmaCustomerInfoService {

    @Resource
    private RmaCustomerInfoMapper rmaCustomerInfoMapper;
    @Resource
    private RmaApplyReturnMapper rmaApplyReturnMapper;

    @Override
    public Long createRmaCustomerInfo(RmaCustomerInfoSaveReqVO createReqVO) {
        validateCustomerCodeExists(createReqVO.getCode(), null);
        // 插入
        RmaCustomerInfoDO rmaCustomerInfo = BeanUtils.toBean(createReqVO, RmaCustomerInfoDO.class);
        rmaCustomerInfoMapper.insert(rmaCustomerInfo);
        // 返回
        return rmaCustomerInfo.getId();
    }

    @Override
    public void updateRmaCustomerInfo(RmaCustomerInfoSaveReqVO updateReqVO) {
        // 校验存在
        validateRmaCustomerInfoExists(updateReqVO.getId());
        validateCustomerCodeExists(updateReqVO.getCode(), updateReqVO.getId());
        // 更新
        RmaCustomerInfoDO updateObj = BeanUtils.toBean(updateReqVO, RmaCustomerInfoDO.class);
        RmaCustomerInfoDO customer = rmaCustomerInfoMapper.selectById(updateObj.getId());
        if(!customer.getSalerId().equals(updateObj.getSalerId())){
            rmaApplyReturnMapper.batchUpdateRmaApplyReturnSaleInfo(updateReqVO);
        }
        rmaCustomerInfoMapper.updateById(updateObj);
    }

    private void validateCustomerCodeExists(String code, Long neId) {
        RmaCustomerInfoDO infoDO = rmaCustomerInfoMapper.selectFirstOne(neId == null
                ? new LambdaQueryWrapperX<RmaCustomerInfoDO>().eq(RmaCustomerInfoDO::getCode, code)
                : new LambdaQueryWrapperX<RmaCustomerInfoDO>().eq(RmaCustomerInfoDO::getCode, code).ne(RmaCustomerInfoDO::getId, neId));
        if (infoDO != null) {
            throw exception(RMA_CUSTOMER_CODE_INFO_IS_EXISTS);
        }
    }

    @Override
    public void updateRmaCustomerInfoStatus(Long id, Integer status){
        validateRmaCustomerInfoExists(id);
        rmaCustomerInfoMapper.updateById(new RmaCustomerInfoDO().setId(id).setStatus(status));
    }

    @Override
    public void deleteRmaCustomerInfo(Long id) {
        // 校验存在
        validateRmaCustomerInfoExists(id);
        // 删除
        rmaCustomerInfoMapper.deleteById(id);
    }

    private void validateRmaCustomerInfoExists(Long id) {
        if (rmaCustomerInfoMapper.selectById(id) == null) {
            throw exception(RMA_CUSTOMER_INFO_NOT_EXISTS);
        }
    }

    @Override
    public RmaCustomerInfoDO getRmaCustomerInfo(Long id) {
        return rmaCustomerInfoMapper.selectById(id);
    }

    @Override
    public PageResult<RmaCustomerInfoDO> getRmaCustomerInfoPage(RmaCustomerInfoPageReqVO pageReqVO) {
        return rmaCustomerInfoMapper.selectPage(pageReqVO);
    }

    @Override
    public List<RmaCustomerInfoDO> getRmaCustomerInfoSimpleList(RmaCustomerInfoPageReqVO pageReqVO){
        return rmaCustomerInfoMapper.selectList(pageReqVO);
    }

}