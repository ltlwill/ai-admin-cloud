package cn.iocoder.yudao.module.erp.service.outsourcingmateriallist;

import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import cn.iocoder.yudao.module.erp.controller.admin.outsourcingmateriallist.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.outsourcingmateriallist.OutsourcingMaterialListDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.erp.dal.mysql.outsourcingmateriallist.OutsourcingMaterialListMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.erp.enums.ErrorCodeConstants.*;

/**
 * 委外用料清单 Service 实现类
 *
 * @author 星汉管理员
 */
@Service
@Validated
public class OutsourcingMaterialListServiceImpl implements OutsourcingMaterialListService {

    @Resource
    private OutsourcingMaterialListMapper outsourcingMaterialListMapper;

    @Override
    public Integer createOutsourcingMaterialList(OutsourcingMaterialListSaveReqVO createReqVO) {
        // 插入
        OutsourcingMaterialListDO outsourcingMaterialList = BeanUtils.toBean(createReqVO, OutsourcingMaterialListDO.class);
        outsourcingMaterialListMapper.insert(outsourcingMaterialList);
        // 返回
        return outsourcingMaterialList.getId();
    }

    @Override
    public void updateOutsourcingMaterialList(OutsourcingMaterialListSaveReqVO updateReqVO) {
        // 校验存在
        validateOutsourcingMaterialListExists(updateReqVO.getId());
        // 更新
        OutsourcingMaterialListDO updateObj = BeanUtils.toBean(updateReqVO, OutsourcingMaterialListDO.class);
        outsourcingMaterialListMapper.updateById(updateObj);
    }

    @Override
    public void deleteOutsourcingMaterialList(Integer id) {
        // 校验存在
        validateOutsourcingMaterialListExists(id);
        // 删除
        outsourcingMaterialListMapper.deleteById(id);
    }

    private void validateOutsourcingMaterialListExists(Integer id) {
        if (outsourcingMaterialListMapper.selectById(id) == null) {
            throw exception(OUTSOURCING_MATERIAL_LIST_NOT_EXISTS);
        }
    }

    @Override
    public OutsourcingMaterialListDO getOutsourcingMaterialList(Integer id) {
        return outsourcingMaterialListMapper.selectById(id);
    }

    @Override
    public PageResult<OutsourcingMaterialListDO> getOutsourcingMaterialListPage(OutsourcingMaterialListPageReqVO pageReqVO) {
        return outsourcingMaterialListMapper.selectPage(pageReqVO);
    }

}