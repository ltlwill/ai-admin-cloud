package cn.iocoder.yudao.module.erp.service.prodvacationcalendardetail;

import cn.hutool.core.collection.ListUtil;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import jakarta.validation.Valid;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import cn.iocoder.yudao.module.erp.controller.admin.prodvacationcalendardetail.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.prodvacationcalendardetail.ProdVacationCalendarDetailDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.erp.dal.mysql.prodvacationcalendardetail.ProdVacationCalendarDetailMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.erp.enums.ErrorCodeConstants.*;

/**
 * 生产休假日历明细 Service 实现类
 *
 * @author 星汉管理员
 */
@Service
@Validated
public class ProdVacationCalendarDetailServiceImpl implements ProdVacationCalendarDetailService {

    @Resource
    private ProdVacationCalendarDetailMapper prodVacationCalendarDetailMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createProdVacationCalendarDetail(ProdVacationCalendarDetailSaveReqVO createReqVO) {
        // 插入
        ProdVacationCalendarDetailDO prodVacationCalendarDetail = BeanUtils.toBean(createReqVO, ProdVacationCalendarDetailDO.class);
        prodVacationCalendarDetailMapper.insert(prodVacationCalendarDetail);
        // 返回
        return prodVacationCalendarDetail.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateProdVacationCalendarDetail(ProdVacationCalendarDetailSaveReqVO updateReqVO) {
        // 校验存在
        validateProdVacationCalendarDetailExists(updateReqVO.getId());
        // 更新
        ProdVacationCalendarDetailDO updateObj = BeanUtils.toBean(updateReqVO, ProdVacationCalendarDetailDO.class);
        prodVacationCalendarDetailMapper.updateById(updateObj);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void createOrUpdateProdVacationCalendarDetail(@Valid ProdVacationCalendarDetailSaveReqVO updateReqVO){
        prodVacationCalendarDetailMapper.deleteByCalendarIdAndVacationDate(updateReqVO.getCalendarId(),updateReqVO.getVacationDate());
        ProdVacationCalendarDetailDO detailDO = BeanUtils.toBean(updateReqVO, ProdVacationCalendarDetailDO.class);
        prodVacationCalendarDetailMapper.insert(detailDO);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteProdVacationCalendarDetail(Long id) {
        // 校验存在
        validateProdVacationCalendarDetailExists(id);
        // 删除
        prodVacationCalendarDetailMapper.deleteById(id);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteProVacationCalendarDetail(ProdVacationCalendarDetailSaveReqVO reqVO){
        prodVacationCalendarDetailMapper.delete(new LambdaQueryWrapperX<ProdVacationCalendarDetailDO>()
                .eqIfPresent(ProdVacationCalendarDetailDO::getCalendarId,reqVO.getCalendarId())
                .eqIfPresent(ProdVacationCalendarDetailDO::getVacationDate,reqVO.getVacationDate()));
    }

    private void validateProdVacationCalendarDetailExists(Long id) {
        if (prodVacationCalendarDetailMapper.selectById(id) == null) {
            throw exception(PROD_VACATION_CALENDAR_DETAIL_NOT_EXISTS);
        }
    }

    @Override
    public ProdVacationCalendarDetailDO getProdVacationCalendarDetail(Long id) {
        return prodVacationCalendarDetailMapper.selectById(id);
    }

    @Override
    public PageResult<ProdVacationCalendarDetailDO> getProdVacationCalendarDetailPage(ProdVacationCalendarDetailPageReqVO pageReqVO) {
        return prodVacationCalendarDetailMapper.selectPage(pageReqVO);
    }

    @Override
    public List<ProdVacationCalendarDetailDO> getSimpleProdVacationCalendarDetailPage(ProdVacationCalendarDetailPageReqVO pageReqVO){
        return prodVacationCalendarDetailMapper.selectList(pageReqVO);
    }

    @Override
    public void batchSaveProdVacationCalendarDetailDO(List<ProdVacationCalendarDetailDO> doList){
        if(CollectionUtils.isEmpty(doList)) return;
        List<List<ProdVacationCalendarDetailDO>> splitList = ListUtil.split(doList,100);
        for(List<ProdVacationCalendarDetailDO> list : splitList){
            prodVacationCalendarDetailMapper.insertBatch(list);
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteByCalendarId(Long calendarId){
        prodVacationCalendarDetailMapper.delete(ProdVacationCalendarDetailDO::getCalendarId,calendarId);
    }
}