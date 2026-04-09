package cn.iocoder.yudao.module.erp.service.producelineprocedure;

import cn.hutool.core.collection.CollectionUtil;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import cn.iocoder.yudao.module.erp.controller.admin.producelineprocedure.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.producelineprocedure.ProduceLineProcedureDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.erp.dal.mysql.producelineprocedure.ProduceLineProcedureMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.erp.enums.ErrorCodeConstants.*;

/**
 * 产线工序关系 Service 实现类
 *
 * @author 星汉管理员
 */
@Service
@Validated
public class ProduceLineProcedureServiceImpl implements ProduceLineProcedureService {

    @Resource
    private ProduceLineProcedureMapper produceLineProcedureMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createProduceLineProcedure(ProduceLineProcedureSaveReqVO createReqVO) {
        // 插入
        ProduceLineProcedureDO produceLineProcedure = BeanUtils.toBean(createReqVO, ProduceLineProcedureDO.class);
        produceLineProcedureMapper.insert(produceLineProcedure);
        // 返回
        return produceLineProcedure.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Integer createProduceLineProcedureList(@Valid ProduceLineProcedureBatchSaveReqVO reqVO){
        List<ProduceLineProcedureSaveReqVO> createReqVOList = reqVO.getProduceLineProcedures();
        if (CollectionUtil.isEmpty(createReqVOList)) {
            throw exception(BASE_PRODUCE_LINE_PROCEDURE_DETAIL_IS_NULL);
        }
        produceLineProcedureMapper.deleteByShopFloorIdAndProduceLineId(reqVO.getShopFloorId(), reqVO.getProduceLineId());
        List<ProduceLineProcedureDO> produceLineProcedureList = BeanUtils.toBean(createReqVOList, ProduceLineProcedureDO.class);
        produceLineProcedureMapper.insertBatch(produceLineProcedureList);
        return produceLineProcedureList.size();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateProduceLineProcedure(ProduceLineProcedureSaveReqVO updateReqVO) {
        // 校验存在
        validateProduceLineProcedureExists(updateReqVO.getId());
        // 更新
        ProduceLineProcedureDO updateObj = BeanUtils.toBean(updateReqVO, ProduceLineProcedureDO.class);
        produceLineProcedureMapper.updateById(updateObj);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteProduceLineProcedure(Long id) {
        // 校验存在
        validateProduceLineProcedureExists(id);
        // 删除
        produceLineProcedureMapper.deleteById(id);
    }

    private void validateProduceLineProcedureExists(Long id) {
        if (produceLineProcedureMapper.selectById(id) == null) {
            throw exception(BASE_PRODUCE_LINE_PROCEDURE_NOT_EXISTS);
        }
    }

    @Override
    public ProduceLineProcedureDO getProduceLineProcedure(Long id) {
        return produceLineProcedureMapper.selectById(id);
    }

    @Override
    public PageResult<ProduceLineProcedureDO> getProduceLineProcedurePage(ProduceLineProcedurePageReqVO pageReqVO) {
        return produceLineProcedureMapper.selectPage(pageReqVO);
    }

    @Override
    public List<ProduceLineProcedureDO> getProduceLineProcedureList(ProduceLineProcedureReqVO reqVO){
        return produceLineProcedureMapper.selectList(reqVO);
    }

}