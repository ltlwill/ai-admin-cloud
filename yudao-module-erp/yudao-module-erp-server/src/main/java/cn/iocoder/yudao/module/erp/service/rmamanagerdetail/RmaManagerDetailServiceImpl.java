package cn.iocoder.yudao.module.erp.service.rmamanagerdetail;

import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import cn.iocoder.yudao.module.erp.controller.admin.rmamanagerdetail.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.rmamanagerdetail.RmaManagerDetailDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.erp.dal.mysql.rmamanagerdetail.RmaManagerDetailMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.erp.enums.ErrorCodeConstants.*;

/**
 * RMA退货管理明细 Service 实现类
 *
 * @author 星汉管理员
 */
@Service
@Validated
public class RmaManagerDetailServiceImpl implements RmaManagerDetailService {

    @Resource
    private RmaManagerDetailMapper rmaManagerDetailMapper;

    @Override
    public Integer createRmaManagerDetail(RmaManagerDetailSaveReqVO createReqVO) {
        // 插入
        RmaManagerDetailDO rmaManagerDetail = BeanUtils.toBean(createReqVO, RmaManagerDetailDO.class);
        rmaManagerDetailMapper.insert(rmaManagerDetail);
        // 返回
        return rmaManagerDetail.getId();
    }

    @Override
    public void updateRmaManagerDetail(RmaManagerDetailSaveReqVO updateReqVO) {
        RmaManagerDetailDO rmaManagerDetailDO = rmaManagerDetailMapper.selectById(updateReqVO.getId());
        if(rmaManagerDetailDO != null){
            // 更新
            RmaManagerDetailDO updateObj = BeanUtils.toBean(updateReqVO, RmaManagerDetailDO.class);
            rmaManagerDetailMapper.updateById(updateObj);
        }
    }

    @Override
    public void deleteRmaManagerDetail(Integer id) {
        // 校验存在
        RmaManagerDetailDO rmaManagerDetailDO = rmaManagerDetailMapper.selectById(id);
        if(rmaManagerDetailDO != null){
            // 删除
            rmaManagerDetailMapper.deleteById(id);
        }

    }



    @Override
    public RmaManagerDetailDO getRmaManagerDetail(Integer id) {
        return rmaManagerDetailMapper.selectById(id);
    }

    @Override
    public PageResult<RmaManagerDetailDO> getRmaManagerDetailPage(RmaManagerDetailPageReqVO pageReqVO) {
        return rmaManagerDetailMapper.selectPage(pageReqVO);
    }

}