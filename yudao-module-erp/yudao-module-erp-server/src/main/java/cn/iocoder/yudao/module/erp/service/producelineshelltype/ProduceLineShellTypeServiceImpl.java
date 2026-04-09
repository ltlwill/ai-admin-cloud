package cn.iocoder.yudao.module.erp.service.producelineshelltype;

import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.erp.dal.dataobject.produceline.ProduceLineDO;
import cn.iocoder.yudao.module.erp.dal.mysql.produceline.ProduceLineMapper;
import com.alibaba.excel.EasyExcel;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.io.IOException;
import java.util.*;
import cn.iocoder.yudao.module.erp.controller.admin.producelineshelltype.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.producelineshelltype.ProduceLineShellTypeDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.erp.dal.mysql.producelineshelltype.ProduceLineShellTypeMapper;
import org.springframework.web.multipart.MultipartFile;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.erp.enums.ErrorCodeConstants.*;

/**
 * 产线壳体关系 Service 实现类
 *
 * @author 星汉管理员
 */
@Service
@Validated
public class ProduceLineShellTypeServiceImpl implements ProduceLineShellTypeService {

    @Resource
    private ProduceLineShellTypeMapper produceLineShellTypeMapper;

    @Resource
    private ProduceLineMapper produceLineMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createProduceLineShellType(ProduceLineShellTypeSaveReqVO createReqVO) {
        // 插入
        ProduceLineShellTypeDO produceLineShellType = BeanUtils.toBean(createReqVO, ProduceLineShellTypeDO.class);
        ProduceLineDO produceLine = produceLineMapper.selectById(createReqVO.getProduceLineId());
        if(produceLine != null){
            produceLineShellType.setProduceLineCode(produceLine.getCode());
        }
        produceLineShellTypeMapper.insert(produceLineShellType);
        // 返回
        return produceLineShellType.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateProduceLineShellType(ProduceLineShellTypeSaveReqVO updateReqVO) {
        // 校验存在
        validateProduceLineShellTypeExists(updateReqVO.getId());
        // 更新
        ProduceLineShellTypeDO updateObj = BeanUtils.toBean(updateReqVO, ProduceLineShellTypeDO.class);
        ProduceLineDO produceLine = produceLineMapper.selectById(updateReqVO.getProduceLineId());
        if(produceLine != null){
            updateObj.setProduceLineCode(produceLine.getCode());
        }
        produceLineShellTypeMapper.updateById(updateObj);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteProduceLineShellType(Long id) {
        // 校验存在
        validateProduceLineShellTypeExists(id);
        // 删除
        produceLineShellTypeMapper.deleteById(id);
    }

    private void validateProduceLineShellTypeExists(Long id) {
        if (produceLineShellTypeMapper.selectById(id) == null) {
            throw exception(PRODUCE_LINE_SHELL_TYPE_NOT_EXISTS);
        }
    }

    @Override
    public ProduceLineShellTypeDO getProduceLineShellType(Long id) {
        return produceLineShellTypeMapper.selectById(id);
    }

    @Override
    public PageResult<ProduceLineShellTypeDO> getProduceLineShellTypePage(ProduceLineShellTypePageReqVO pageReqVO) {
        return produceLineShellTypeMapper.selectPage(pageReqVO);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void uploadFile(MultipartFile file) throws Exception{
        if(file == null || file.isEmpty()){
            throw new IOException("文件为空");
        }
        List<ProduceLineShellTypeExcelParseVO> details = EasyExcel.read(file.getInputStream())
                .head(ProduceLineShellTypeExcelParseVO.class)
                .headRowNumber(1)
                .sheet()
                .doReadSync();
        if(CollectionUtils.isEmpty(details)){
            return;
        }
        List<ProduceLineShellTypeDO> doList = BeanUtils.toBean(details, ProduceLineShellTypeDO.class);
        doList.forEach(detail -> {
            ProduceLineDO produceLine = produceLineMapper.selectOne(ProduceLineDO::getCode, detail.getProduceLineCode());
            detail.setWorkShopId(produceLine == null ? null : produceLine.getShopFloorId());
            detail.setProduceLineId(produceLine == null ? null : produceLine.getId());
            detail.setProduceLineCode(produceLine == null ? null : produceLine.getCode());
        });
        doList.forEach(this::upsertProduceLineShellType);
    }

    private void upsertProduceLineShellType(ProduceLineShellTypeDO entity){
        if(entity == null){
            return;
        }
        List<ProduceLineShellTypeDO> list = produceLineShellTypeMapper.selectList(new LambdaQueryWrapperX<ProduceLineShellTypeDO>()
                .eq(ProduceLineShellTypeDO::getShellType,entity.getShellType()));
        if(CollectionUtils.isEmpty(list)){
            produceLineShellTypeMapper.insert(entity);
        }else if(list.size() > 1){
            list.forEach(item -> produceLineShellTypeMapper.deleteById(item.getId()));
            produceLineShellTypeMapper.insert(entity);
        }else{
            entity.setId(list.get(0).getId());
            produceLineShellTypeMapper.updateById(entity);
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void createOrUpdate(String shellType, Long produceLineId){
        Objects.requireNonNull(shellType,"壳体不能为空");
        Objects.requireNonNull(produceLineId,"产线不能为空");
        ProduceLineDO produceLineDO = produceLineMapper.selectOne(new LambdaQueryWrapper<ProduceLineDO>().eq(ProduceLineDO::getId, produceLineId));
        if(produceLineDO == null){
            throw new RuntimeException("产线不存在");
        }
//        if(shellType.contains("-")){
//            shellType = shellType.split("-")[0].trim();
//        }
        ProduceLineShellTypeDO shellTypeDO = produceLineShellTypeMapper.selectFirstOne(new LambdaQueryWrapper<ProduceLineShellTypeDO>()
                .eq(ProduceLineShellTypeDO::getShellType, shellType));
        if(shellTypeDO == null){
            produceLineShellTypeMapper.insert(ProduceLineShellTypeDO.builder()
                    .shellType(shellType)
                    .workShopId(produceLineDO.getShopFloorId())
                    .produceLineId(produceLineDO.getId())
                    .produceLineCode(produceLineDO.getCode())
                    .build());
        }else {
            produceLineShellTypeMapper.updateById(ProduceLineShellTypeDO.builder()
                    .id(shellTypeDO.getId())
                    .workShopId(produceLineDO.getShopFloorId())
                    .produceLineId(produceLineDO.getId())
                    .produceLineCode(produceLineDO.getCode())
                    .build());
            produceLineShellTypeMapper.delete(new LambdaQueryWrapper<ProduceLineShellTypeDO>()
                    .eq(ProduceLineShellTypeDO::getShellType, shellType)
                    .notIn(ProduceLineShellTypeDO::getId, shellTypeDO.getId()));
        }
    }

}