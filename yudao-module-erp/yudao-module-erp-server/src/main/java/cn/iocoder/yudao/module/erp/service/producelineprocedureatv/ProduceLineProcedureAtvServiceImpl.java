package cn.iocoder.yudao.module.erp.service.producelineprocedureatv;

import jakarta.validation.Valid;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.util.CollectionUtils;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import cn.iocoder.yudao.module.erp.controller.admin.producelineprocedureatv.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.producelineprocedureatv.ProduceLineProcedureAtvDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.erp.dal.mysql.producelineprocedureatv.ProduceLineProcedureAtvMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.erp.enums.ErrorCodeConstants.*;

/**
 * 产线工序ATV工序明细 Service 实现类
 *
 * @author 星汉管理员
 */
@Service
@Validated
public class ProduceLineProcedureAtvServiceImpl implements ProduceLineProcedureAtvService {

    @Resource
    private ProduceLineProcedureAtvMapper produceLineProcedureAtvMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createProduceLineProcedureAtv(ProduceLineProcedureAtvSaveReqVO createReqVO) {
        // 插入
        ProduceLineProcedureAtvDO produceLineProcedureAtv = BeanUtils.toBean(createReqVO, ProduceLineProcedureAtvDO.class);
        produceLineProcedureAtvMapper.insert(produceLineProcedureAtv);
        // 返回
        return produceLineProcedureAtv.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public int createProduceLineProcedureAtvList(@Valid ProduceLineProcedureAtvBatchSaveReqVO reqVO){
        if(CollectionUtils.isEmpty(reqVO.getAtvDetails())){
            throw exception(BASE_PRODUCE_LINE_PROCEDURE_ATV_NOT_EXISTS);
        }
        produceLineProcedureAtvMapper.deleteByParams(reqVO.getShopFloorId(), reqVO.getProduceLineId(),
                reqVO.getWorkingProcedureId());
        List<ProduceLineProcedureAtvDO> produceLineProcedureAtvList = BeanUtils.toBean(reqVO.getAtvDetails(),
                ProduceLineProcedureAtvDO.class);
        produceLineProcedureAtvMapper.insertBatch(produceLineProcedureAtvList);
        // 获取第一个id
        return produceLineProcedureAtvList.size();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public int createProduceLineProcedureAtvList(@Valid List<ProduceLineProcedureAtvSaveReqVO> list){
        if(CollectionUtils.isEmpty(list)) {
            throw exception(BASE_PRODUCE_LINE_PROCEDURE_ATV_NOT_EXISTS);
        }
        List<ProduceLineProcedureAtvDO> produceLineProcedureAtvList = BeanUtils.toBean(list, ProduceLineProcedureAtvDO.class);
        produceLineProcedureAtvMapper.insertBatch(produceLineProcedureAtvList);
        return produceLineProcedureAtvList.size();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateProduceLineProcedureAtv(ProduceLineProcedureAtvSaveReqVO updateReqVO) {
        // 校验存在
        validateProduceLineProcedureAtvExists(updateReqVO.getId());
        // 更新
        ProduceLineProcedureAtvDO updateObj = BeanUtils.toBean(updateReqVO, ProduceLineProcedureAtvDO.class);
        produceLineProcedureAtvMapper.updateById(updateObj);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteProduceLineProcedureAtv(Long id) {
        // 校验存在
        validateProduceLineProcedureAtvExists(id);
        // 删除
        produceLineProcedureAtvMapper.deleteById(id);
    }

    private void validateProduceLineProcedureAtvExists(Long id) {
        if (produceLineProcedureAtvMapper.selectById(id) == null) {
            throw exception(BASE_PRODUCE_LINE_PROCEDURE_ATV_NOT_EXISTS);
        }
    }

    @Override
    public ProduceLineProcedureAtvDO getProduceLineProcedureAtv(Long id) {
        return produceLineProcedureAtvMapper.selectById(id);
    }

    @Override
    public PageResult<ProduceLineProcedureAtvDO> getProduceLineProcedureAtvPage(ProduceLineProcedureAtvPageReqVO pageReqVO) {
        return produceLineProcedureAtvMapper.selectPage(pageReqVO);
    }

    @Override
    public List<ProduceLineProcedureAtvDO> getProduceLineProcedureAtvList(ProduceLineProcedureAtvReqVO reqVo){
        return produceLineProcedureAtvMapper.selectList(reqVo);
    }



}