package cn.iocoder.yudao.module.erp.service.produceline;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import cn.iocoder.yudao.module.erp.controller.admin.produceline.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.produceline.ProduceLineDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.erp.dal.mysql.produceline.ProduceLineMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.erp.enums.ErrorCodeConstants.*;

/**
 * 产线管理 Service 实现类
 *
 * @author 星汉管理员
 */
@Service
@Validated
public class ProduceLineServiceImpl implements ProduceLineService {

    @Resource
    private ProduceLineMapper produceLineMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createProduceLine(ProduceLineSaveReqVO createReqVO) {
        // 插入
        ProduceLineDO produceLine = BeanUtils.toBean(createReqVO, ProduceLineDO.class);
        produceLineMapper.insert(produceLine);
        // 返回
        return produceLine.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateProduceLine(ProduceLineSaveReqVO updateReqVO) {
        // 校验存在
        validateProduceLineExists(updateReqVO.getId());
        // 更新
        ProduceLineDO updateObj = BeanUtils.toBean(updateReqVO, ProduceLineDO.class);
        produceLineMapper.updateById(updateObj);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateProduceLineStatus(Long id,  Integer status) {
        // 校验存在
        validateProduceLineExists(id);
        produceLineMapper.updateById(ProduceLineDO.builder().id(id).status(status).build());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteProduceLine(Long id) {
        // 校验存在
        validateProduceLineExists(id);
        // 删除
        produceLineMapper.deleteById(id);
    }

    private void validateProduceLineExists(Long id) {
        if (produceLineMapper.selectById(id) == null) {
            throw exception(BASE_PRODUCE_LINE_NOT_EXISTS);
        }
    }

    @Override
    public ProduceLineDO getProduceLine(Long id) {
        return produceLineMapper.selectById(id);
    }

    @Override
    public PageResult<ProduceLineDO> getProduceLinePage(ProduceLinePageReqVO pageReqVO) {
        return produceLineMapper.selectPage(pageReqVO);
    }

    @Override
    public List<ProduceLineDO> getProduceLineList(ProduceLineReqVO reqVO){
        return produceLineMapper.selectList(reqVO);
    }

    @Override
    public List<ProduceLineCapacityVO> getProduceLineCapacityList(Long shopFloorId,Long produceLineId,Integer productCircuitQty){
        return produceLineMapper.selectProduceLineCapacityList(shopFloorId, produceLineId, productCircuitQty);
    }

    @Override
    public ProduceLineCapacityVO getMinimalProduceLineCapacity(Long shopFloorId,Long produceLineId,Integer productCircuitQty){
        return produceLineMapper.selectMinimalProduceLineCapacity(shopFloorId, produceLineId, productCircuitQty);
    }

     /**
      * @description: 查询生产线
      * @param:
      * @return:
      * @author xiehuigang
      * @date: 2025/7/2 17:22
      */
    @Override
    public List<ProduceLineDO> qyProduceLineList() {
        List<ProduceLineDO> produceLineList = produceLineMapper.selectList(new LambdaQueryWrapper<ProduceLineDO>()
                .eq(ProduceLineDO::getStatus, 0)
                .eq(ProduceLineDO::getDeleted, 0));
        return produceLineList;
    }

}