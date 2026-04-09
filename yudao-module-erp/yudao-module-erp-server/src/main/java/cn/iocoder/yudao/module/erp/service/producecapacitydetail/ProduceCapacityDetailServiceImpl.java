package cn.iocoder.yudao.module.erp.service.producecapacitydetail;

import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.*;
import cn.iocoder.yudao.module.erp.controller.admin.producecapacitydetail.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.producecapacitydetail.ProduceCapacityDetailDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.erp.dal.mysql.producecapacitydetail.ProduceCapacityDetailMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.erp.enums.ErrorCodeConstants.*;

/**
 * 生产产能明细 Service 实现类
 *
 * @author 星汉管理员
 */
@Service
@Validated
public class ProduceCapacityDetailServiceImpl implements ProduceCapacityDetailService {

    @Resource
    private ProduceCapacityDetailMapper produceCapacityDetailMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createProduceCapacityDetail(ProduceCapacityDetailSaveReqVO createReqVO) {
        // 插入
        ProduceCapacityDetailDO produceCapacityDetail = BeanUtils.toBean(createReqVO, ProduceCapacityDetailDO.class);
        produceCapacityDetailMapper.insert(produceCapacityDetail);
        // 返回
        return produceCapacityDetail.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateProduceCapacityDetail(ProduceCapacityDetailSaveReqVO updateReqVO) {
        // 校验存在
        validateProduceCapacityDetailExists(updateReqVO.getId());
        // 更新
        ProduceCapacityDetailDO updateObj = BeanUtils.toBean(updateReqVO, ProduceCapacityDetailDO.class);
        produceCapacityDetailMapper.updateById(updateObj);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public ProduceCapacityDetailDO updateProduceCapacity(Long workShopId, Long produceLineId, String fullDate, BigDecimal produceCapacity){
        validateUpdateProduceCapacityParams(workShopId,produceLineId,fullDate,produceCapacity);
        ProduceCapacityDetailDO detailDO = produceCapacityDetailMapper.selectOne(
                new LambdaQueryWrapperX<ProduceCapacityDetailDO>()
                        .eq(ProduceCapacityDetailDO::getWorkShopId,workShopId)
                        .eq(ProduceCapacityDetailDO::getProduceLineId,produceLineId)
                        .eq(ProduceCapacityDetailDO::getFullDate,fullDate));
        if(null == detailDO){
            String[] arr = fullDate.split("-");
            ProduceCapacityDetailDO newDetailDO = ProduceCapacityDetailDO.builder()
                    .workShopId(workShopId)
                    .produceLineId(produceLineId)
                    .year(arr[0])
                    .month(arr[1])
                    .day(arr[2])
                    .fullDate(fullDate)
                    .produceCapacity(produceCapacity)
                    .build();
            produceCapacityDetailMapper.insert(newDetailDO);
            return newDetailDO;
        }else{
            detailDO.setProduceCapacity(produceCapacity);
            produceCapacityDetailMapper.updateById(ProduceCapacityDetailDO.builder().id(detailDO.getId()).produceCapacity(produceCapacity).build());
            return detailDO;
        }
    }

    private void validateUpdateProduceCapacityParams(Long workShopId, Long produceLineId, String fullDate, BigDecimal produceCapacity){
        Objects.requireNonNull(workShopId,"车间不能为空");
        Objects.requireNonNull(produceLineId,"产线不能为空");
        Objects.requireNonNull(fullDate,"日期不能为空");
        Objects.requireNonNull(produceCapacity,"产能不能为空");
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteProduceCapacityDetail(Long id) {
        // 校验存在
        validateProduceCapacityDetailExists(id);
        // 删除
        produceCapacityDetailMapper.deleteById(id);
    }

    private void validateProduceCapacityDetailExists(Long id) {
        if (produceCapacityDetailMapper.selectById(id) == null) {
            throw exception(PRODUCE_CAPACITY_DETAIL_NOT_EXISTS);
        }
    }

    @Override
    public ProduceCapacityDetailDO getProduceCapacityDetail(Long id) {
        return produceCapacityDetailMapper.selectById(id);
    }

    @Override
    public PageResult<ProduceCapacityDetailDO> getProduceCapacityDetailPage(ProduceCapacityDetailPageReqVO pageReqVO) {
        return produceCapacityDetailMapper.selectPage(pageReqVO);
    }

    @Override
    public List<ProduceCapacityDetailDO> getProduceCapacityDetailSimpleList(ProduceCapacityDetailPageReqVO pageReqVO){
        return produceCapacityDetailMapper.selectList(pageReqVO);
    }

}