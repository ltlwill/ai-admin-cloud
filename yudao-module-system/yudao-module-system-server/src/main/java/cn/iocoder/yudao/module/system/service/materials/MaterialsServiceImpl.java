package cn.iocoder.yudao.module.system.service.materials;

import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import cn.iocoder.yudao.module.system.controller.admin.materials.vo.*;
import cn.iocoder.yudao.module.system.dal.dataobject.materials.MaterialsDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.system.dal.mysql.materials.MaterialsMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.system.enums.ErrorCodeConstants.*;

/**
 * 系统物料 Service 实现类
 *
 * @author 星汉管理员
 */
@Service
@Validated
public class MaterialsServiceImpl implements MaterialsService {

    @Resource
    private MaterialsMapper materialsMapper;

    @Override
    public Integer createMaterials(MaterialsSaveReqVO createReqVO) {
        // 插入
        MaterialsDO materials = BeanUtils.toBean(createReqVO, MaterialsDO.class);
        materialsMapper.insert(materials);
        // 返回
        return materials.getId();
    }

    @Override
    public void updateMaterials(MaterialsSaveReqVO updateReqVO) {
        // 校验存在
        validateMaterialsExists(updateReqVO.getId());
        // 更新
        MaterialsDO updateObj = BeanUtils.toBean(updateReqVO, MaterialsDO.class);
        materialsMapper.updateById(updateObj);
    }

    @Override
    public void deleteMaterials(Integer id) {
        // 校验存在
        validateMaterialsExists(id);
        // 删除
        materialsMapper.deleteById(id);
    }

    private void validateMaterialsExists(Integer id) {
        if (materialsMapper.selectById(id) == null) {
            throw exception(MATERIALS_NOT_EXISTS);
        }
    }

    @Override
    public MaterialsDO getMaterials(Integer id) {
        return materialsMapper.selectById(id);
    }

    @Override
    public PageResult<MaterialsDO> getMaterialsPage(MaterialsPageReqVO pageReqVO) {
        return materialsMapper.selectPage(pageReqVO);
    }

}