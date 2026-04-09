package cn.iocoder.yudao.module.erp.service.rmareturndetail;

import cn.hutool.core.collection.ListUtil;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.alibaba.excel.EasyExcel;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.io.IOException;
import java.util.*;
import cn.iocoder.yudao.module.erp.controller.admin.rmareturndetail.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.rmareturndetail.RmaReturnDetailDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.erp.dal.mysql.rmareturndetail.RmaReturnDetailMapper;
import org.springframework.web.multipart.MultipartFile;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.erp.enums.ErrorCodeConstants.*;

/**
 * RMA客退明细 Service 实现类
 *
 * @author 星汉管理员
 */
@Slf4j
@Service
@Validated
public class RmaReturnDetailServiceImpl implements RmaReturnDetailService {

    @Resource
    private RmaReturnDetailMapper rmaReturnDetailMapper;

    @Override
    public Long createRmaReturnDetail(RmaReturnDetailSaveReqVO createReqVO) {
        // 插入
        RmaReturnDetailDO rmaReturnDetail = BeanUtils.toBean(createReqVO, RmaReturnDetailDO.class);
        rmaReturnDetailMapper.insert(rmaReturnDetail);
        // 返回
        return rmaReturnDetail.getId();
    }

    @Override
    public void updateRmaReturnDetail(RmaReturnDetailSaveReqVO updateReqVO) {
        // 校验存在
        validateRmaReturnDetailExists(updateReqVO.getId());
        // 更新
        RmaReturnDetailDO updateObj = BeanUtils.toBean(updateReqVO, RmaReturnDetailDO.class);
        rmaReturnDetailMapper.updateById(updateObj);
    }

    @Override
    public void deleteRmaReturnDetail(Long id) {
        // 校验存在
        validateRmaReturnDetailExists(id);
        // 删除
        rmaReturnDetailMapper.deleteById(id);
    }

    private void validateRmaReturnDetailExists(Long id) {
        if (rmaReturnDetailMapper.selectById(id) == null) {
            throw exception(RMA_RETURN_DETAIL_NOT_EXISTS);
        }
    }

    @Override
    public RmaReturnDetailDO getRmaReturnDetail(Long id) {
        return rmaReturnDetailMapper.selectById(id);
    }

    @Override
    public PageResult<RmaReturnDetailDO> getRmaReturnDetailPage(RmaReturnDetailPageReqVO pageReqVO) {
        return rmaReturnDetailMapper.selectPage(pageReqVO);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void uploadFile(MultipartFile file,Integer mode) throws IOException{
        if(file == null || file.isEmpty()){
            throw new IOException("文件为空");
        }
        List<RmaReturnDetailExcelVO> details = EasyExcel.read(file.getInputStream())
                .head(RmaReturnDetailExcelVO.class)
                .headRowNumber(2)
                .sheet()
                .doReadSync();
        if(CollectionUtils.isEmpty(details)){
            return;
        }
        List<RmaReturnDetailDO> doList = BeanUtils.toBean(details, RmaReturnDetailDO.class);
        if(mode != null && mode == RmaReturnDetailExcelVO.ProcessMode.CHECK){
            rmaReturnDetailMapper.insertOrUpdate(doList,(sqlSession, detail) -> {
                Long count = rmaReturnDetailMapper.selectCount(new LambdaQueryWrapperX<RmaReturnDetailDO>()
                        .eq(RmaReturnDetailDO::getSn,detail.getSn())
                        .eq(RmaReturnDetailDO::getReturnDate,detail.getReturnDate()));
                return count == 0;
            },200);
        }else {
            ListUtil.split(doList, 200).forEach(spList -> rmaReturnDetailMapper.insertBatch(spList));
        }
    }


}