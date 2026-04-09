package cn.iocoder.yudao.module.edu.service.resourcecategory;

import cn.hutool.core.lang.tree.TreeNode;
import cn.hutool.core.lang.tree.TreeUtil;
import cn.iocoder.yudao.module.edu.util.TreeUtils;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import cn.iocoder.yudao.module.edu.controller.admin.resourcecategory.vo.*;
import cn.iocoder.yudao.module.edu.dal.dataobject.resourcecategory.ResourceCategoryDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.edu.dal.mysql.resourcecategory.ResourceCategoryMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.edu.enums.ErrorCodeConstants.*;

/**
 * EDU培训教育资源分类 Service 实现类
 *
 * @author 星汉管理员
 */
@Service
@Validated
public class ResourceCategoryServiceImpl implements ResourceCategoryService {

    @Resource
    private ResourceCategoryMapper resourceCategoryMapper;

    @Override
    public Long createResourceCategory(ResourceCategorySaveReqVO createReqVO) {
        // 插入
        ResourceCategoryDO resourceCategory = BeanUtils.toBean(createReqVO, ResourceCategoryDO.class);
        Integer maxWeight = resourceCategoryMapper.selectMaxWeightByParentId(resourceCategory.getParentId());
        resourceCategory.setWeight(maxWeight == null ? 0 : maxWeight + 1);
        resourceCategoryMapper.insert(resourceCategory);
        // 返回
        return resourceCategory.getId();
    }

    @Override
    public void updateResourceCategory(ResourceCategorySaveReqVO updateReqVO) {
        // 校验存在
        validateResourceCategoryExists(updateReqVO.getId());
        // 更新
        ResourceCategoryDO updateObj = BeanUtils.toBean(updateReqVO, ResourceCategoryDO.class);
        resourceCategoryMapper.updateById(updateObj);
    }

    @Override
    public void deleteResourceCategory(Long id) {
        // 校验存在
        validateResourceCategoryExists(id);
        // 删除
        resourceCategoryMapper.deleteById(id);
    }

    private void validateResourceCategoryExists(Long id) {
        if (resourceCategoryMapper.selectById(id) == null) {
            throw exception(RESOURCE_CATEGORY_NOT_EXISTS);
        }
    }

    @Override
    public ResourceCategoryDO getResourceCategory(Long id) {
        return resourceCategoryMapper.selectById(id);
    }

    @Override
    public PageResult<ResourceCategoryDO> getResourceCategoryPage(ResourceCategoryPageReqVO pageReqVO) {
        return resourceCategoryMapper.selectPage(pageReqVO);
    }

    @Override
    public List<ResourceCategoryDO> getSimpleResourceCategoryList(ResourceCategoryPageReqVO pageReqVO){
        return resourceCategoryMapper.selectList(pageReqVO);
    }

    @Override
    public List<TreeUtils.ResourceCategoryTreeNode> getResourceCategoryTreeData(Long parentId, Integer type){
        List<ResourceCategoryDO> doList = resourceCategoryMapper.selectList(ResourceCategoryPageReqVO
                .builder()
                .parentId(parentId)
                .type(type)
                .status(0)
                .build());
        return TreeUtils.buildResourceCategoryTree(doList);
    }

}